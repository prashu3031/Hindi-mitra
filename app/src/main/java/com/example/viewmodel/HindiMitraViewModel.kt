package com.example.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.HindiTtsManager
import com.example.audio.PronunciationRecorder
import com.example.audio.RecorderState
import com.example.audio.TtsState
import com.example.data.db.AchievementEntity
import com.example.data.db.ConversationEntity
import com.example.data.db.HindiMitraDatabase
import com.example.data.db.LessonEntity
import com.example.data.db.QuizQuestionEntity
import com.example.data.db.StoryEntity
import com.example.data.db.UserProgressEntity
import com.example.data.db.VocabItemEntity
import com.example.data.model.AccentPalette
import com.example.data.model.AppThemeMode
import com.example.data.model.ExplanationLanguage
import com.example.data.model.FontSizeScale
import com.example.data.model.UserPreferences
import com.example.data.prefs.UserPreferencesRepository
import com.example.data.repository.HindiMitraRepository
import com.example.notifications.DailyReminderScheduler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HindiMitraViewModel(application: Application) : AndroidViewModel(application) {

    private val database = HindiMitraDatabase.getInstance(application)
    private val repository = HindiMitraRepository(database.hindiMitraDao())
    private val prefsRepository = UserPreferencesRepository(application)

    val ttsManager = HindiTtsManager(application)
    val recorder = PronunciationRecorder(application)

    val ttsState: StateFlow<TtsState> = ttsManager.state
    val recorderState: StateFlow<RecorderState> = recorder.state

    val preferences: StateFlow<UserPreferences> = prefsRepository.preferencesFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, UserPreferences())

    val publishedLessons: StateFlow<List<LessonEntity>> = repository.publishedLessons
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allLessons: StateFlow<List<LessonEntity>> = repository.allLessons
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allVocab: StateFlow<List<VocabItemEntity>> = repository.allVocab
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteVocab: StateFlow<List<VocabItemEntity>> = repository.favoriteVocab
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allQuizzes: StateFlow<List<QuizQuestionEntity>> = repository.allQuizzes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allConversations: StateFlow<List<ConversationEntity>> = repository.allConversations
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allStories: StateFlow<List<StoryEntity>> = repository.allStories
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val userProgress: StateFlow<UserProgressEntity> = repository.userProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
        .let { flow ->
            val fallback = MutableStateFlow(UserProgressEntity())
            viewModelScope.launch {
                flow.collect { entity ->
                    if (entity != null) fallback.value = entity
                }
            }
            fallback.asStateFlow()
        }

    val achievements: StateFlow<List<AchievementEntity>> = repository.achievements
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            val savedPrefs = prefsRepository.preferencesFlow.first()
            ttsManager.setSpeechRate(savedPrefs.speechRate)
            if (savedPrefs.selectedVoiceName.isNotEmpty()) {
                ttsManager.selectVoice(savedPrefs.selectedVoiceName)
            }
        }
    }

    fun consumeToast() {
        _toastMessage.value = null
    }

    fun showToast(msg: String) {
        _toastMessage.value = msg
    }

    fun todayKey(): String = repository.todayKey()

    // --- Onboarding & Preferences ---
    fun completeOnboarding(language: ExplanationLanguage) {
        viewModelScope.launch { prefsRepository.completeOnboarding(language) }
    }

    fun setExplanationLanguage(language: ExplanationLanguage) {
        viewModelScope.launch { prefsRepository.setExplanationLanguage(language) }
    }

    fun setThemeMode(mode: AppThemeMode) {
        viewModelScope.launch { prefsRepository.setThemeMode(mode) }
    }

    fun setAccentPalette(palette: AccentPalette) {
        viewModelScope.launch { prefsRepository.setAccentPalette(palette) }
    }

    fun setFontSizeScale(scale: FontSizeScale) {
        viewModelScope.launch { prefsRepository.setFontSizeScale(scale) }
    }

    fun setSpeechRate(rate: Float) {
        ttsManager.setSpeechRate(rate)
        viewModelScope.launch { prefsRepository.setSpeechRate(rate) }
    }

    fun selectVoice(voiceName: String) {
        ttsManager.selectVoice(voiceName)
        viewModelScope.launch { prefsRepository.setSelectedVoiceName(voiceName) }
    }

    fun setDailyReminder(enabled: Boolean, hour: Int, minute: Int) {
        viewModelScope.launch {
            prefsRepository.setDailyReminder(enabled, hour, minute)
            val app = getApplication<Application>()
            if (enabled) {
                DailyReminderScheduler.scheduleDailyReminder(app, hour, minute)
                _toastMessage.value = "Daily Hindi reminder set for %02d:%02d".format(hour, minute)
            } else {
                DailyReminderScheduler.cancelDailyReminder(app)
                _toastMessage.value = "Daily reminder turned off"
            }
        }
    }

    fun setHighContrastMode(enabled: Boolean) {
        viewModelScope.launch { prefsRepository.setHighContrastMode(enabled) }
    }

    fun setShowTransliteration(show: Boolean) {
        viewModelScope.launch { prefsRepository.setShowTransliteration(show) }
    }

    // --- Learning Actions ---
    fun markLessonStudied(lessonId: Long) {
        viewModelScope.launch { repository.markLessonStudied(lessonId) }
    }

    fun toggleLessonCompleted(lessonId: Long, completed: Boolean) {
        viewModelScope.launch {
            repository.toggleLessonCompleted(lessonId, completed)
            if (completed) {
                _toastMessage.value = "Lesson completed! शाबाश! (Well done!)"
            }
        }
    }

    fun toggleVocabFavorite(id: Long, favorite: Boolean) {
        viewModelScope.launch { repository.toggleVocabFavorite(id, favorite) }
    }

    fun toggleVocabLearned(id: Long, learned: Boolean) {
        viewModelScope.launch { repository.toggleVocabLearned(id, learned) }
    }

    fun markConversationPracticed(id: Long) {
        viewModelScope.launch { repository.markConversationPracticed(id) }
    }

    fun markStoryRead(id: Long) {
        viewModelScope.launch { repository.markStoryRead(id) }
    }

    fun recordQuizOutcome(isCorrect: Boolean, topicLabel: String, isDailyChallenge: Boolean = false) {
        viewModelScope.launch {
            repository.recordQuizOutcome(isCorrect, topicLabel, isDailyChallenge)
        }
    }

    fun resetLearningProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
            _toastMessage.value = "Learning progress has been reset."
        }
    }

    // --- Teacher Mode ---
    fun saveTeacherLesson(lesson: LessonEntity) {
        viewModelScope.launch {
            repository.saveLesson(lesson.copy(isTeacherCreated = true))
            _toastMessage.value = "Lesson saved!"
        }
    }

    fun deleteTeacherLesson(lessonId: Long) {
        viewModelScope.launch {
            repository.deleteLesson(lessonId)
            _toastMessage.value = "Lesson deleted."
        }
    }

    fun saveTeacherVocab(item: VocabItemEntity) {
        viewModelScope.launch {
            repository.saveVocab(item.copy(isTeacherCreated = true))
            _toastMessage.value = "Vocabulary word saved!"
        }
    }

    fun deleteTeacherVocab(id: Long) {
        viewModelScope.launch {
            repository.deleteVocab(id)
            _toastMessage.value = "Vocabulary word deleted."
        }
    }

    fun saveTeacherQuiz(quiz: QuizQuestionEntity) {
        viewModelScope.launch {
            repository.saveQuiz(quiz.copy(isTeacherCreated = true))
            _toastMessage.value = "Quiz question saved!"
        }
    }

    fun deleteTeacherQuiz(id: Long) {
        viewModelScope.launch {
            repository.deleteQuiz(id)
            _toastMessage.value = "Quiz question deleted."
        }
    }

    fun exportContentToUri(uri: Uri, asCsv: Boolean) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val content = if (asCsv) repository.exportVocabCsv() else repository.exportTeacherJson()
                    getApplication<Application>().contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(content.toByteArray(Charsets.UTF_8))
                    }
                    if (asCsv) "Exported vocabulary CSV successfully!" else "Exported full curriculum JSON successfully!"
                }.getOrElse { "Export failed: ${it.localizedMessage}" }
            }
            _toastMessage.value = result
        }
    }

    fun importContentFromUri(uri: Uri, asCsv: Boolean) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val text = getApplication<Application>().contentResolver.openInputStream(uri)
                        ?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
                        ?: return@runCatching "Could not read selected file."
                    if (asCsv) repository.importVocabCsv(text) else repository.importTeacherJson(text)
                }.getOrElse { "Import failed: ${it.localizedMessage}" }
            }
            _toastMessage.value = result
        }
    }

    override fun onCleared() {
        super.onCleared()
        ttsManager.shutdown()
        recorder.release()
    }
}
