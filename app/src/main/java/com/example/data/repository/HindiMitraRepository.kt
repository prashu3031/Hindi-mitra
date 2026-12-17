package com.example.data.repository

import com.example.data.db.AchievementEntity
import com.example.data.db.ConversationEntity
import com.example.data.db.HindiMitraDao
import com.example.data.db.LessonEntity
import com.example.data.db.QuizQuestionEntity
import com.example.data.db.StoryEntity
import com.example.data.db.UserProgressEntity
import com.example.data.db.VocabItemEntity
import com.example.data.seed.ConversationsAndStoriesSeed
import com.example.data.seed.CurriculumSeedLevels1To3
import com.example.data.seed.CurriculumSeedLevels4To6
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class HindiMitraRepository(private val dao: HindiMitraDao) {

    val publishedLessons: Flow<List<LessonEntity>> = dao.observePublishedLessons()
    val allLessons: Flow<List<LessonEntity>> = dao.observeAllLessons()
    val allVocab: Flow<List<VocabItemEntity>> = dao.observeAllVocab()
    val favoriteVocab: Flow<List<VocabItemEntity>> = dao.observeFavoriteVocab()
    val allQuizzes: Flow<List<QuizQuestionEntity>> = dao.observeAllQuizzes()
    val allConversations: Flow<List<ConversationEntity>> = dao.observeAllConversations()
    val allStories: Flow<List<StoryEntity>> = dao.observeAllStories()
    val userProgress: Flow<UserProgressEntity?> = dao.observeUserProgress()
    val achievements: Flow<List<AchievementEntity>> = dao.observeAchievements()

    fun observeLesson(lessonId: Long): Flow<LessonEntity?> = dao.observeLessonById(lessonId)
    fun observeVocabForLesson(lessonId: Long): Flow<List<VocabItemEntity>> = dao.observeVocabByLesson(lessonId)
    fun observeQuizzesForLesson(lessonId: Long): Flow<List<QuizQuestionEntity>> = dao.observeQuizzesByLesson(lessonId)
    fun searchVocab(query: String): Flow<List<VocabItemEntity>> = dao.searchVocab(query)

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        if (dao.getLessonCount() > 0) {
            updateDailyStreakIfNeeded()
            return@withContext
        }

        val allBundles = CurriculumSeedLevels1To3.buildBundles() + CurriculumSeedLevels4To6.buildBundles()
        val firstLessonIdByLevel = mutableMapOf<Int, Long>()

        allBundles.forEach { bundle ->
            val insertedLessonId = dao.insertLesson(bundle.lesson)
            if (!firstLessonIdByLevel.containsKey(bundle.lesson.levelNumber)) {
                firstLessonIdByLevel[bundle.lesson.levelNumber] = insertedLessonId
            }
            val linkedVocab = bundle.vocab.map { it.copy(lessonId = insertedLessonId) }
            dao.insertVocabList(linkedVocab)
        }

        dao.insertQuizzes(CurriculumSeedLevels4To6.buildQuizQuestions(firstLessonIdByLevel))
        dao.insertConversations(ConversationsAndStoriesSeed.buildConversations())
        dao.insertStories(ConversationsAndStoriesSeed.buildStories())
        dao.upsertAchievements(CurriculumSeedLevels4To6.buildInitialAchievements())
        dao.upsertUserProgress(
            UserProgressEntity(
                id = 1,
                streakDays = 1,
                lastActiveDate = todayKey(),
                totalMinutesSpent = 5
            )
        )
    }

    private suspend fun updateDailyStreakIfNeeded() {
        val current = dao.getUserProgressOnce() ?: UserProgressEntity(id = 1, streakDays = 1, lastActiveDate = todayKey())
        val today = todayKey()
        if (current.lastActiveDate == today) return
        val yesterday = yesterdayKey()
        val newStreak = if (current.lastActiveDate == yesterday) current.streakDays + 1 else 1
        dao.upsertUserProgress(current.copy(streakDays = newStreak, lastActiveDate = today))
    }

    suspend fun markLessonStudied(lessonId: Long) = withContext(Dispatchers.IO) {
        dao.markLessonStudied(lessonId, System.currentTimeMillis())
        addStudyMinutes(2)
    }

    suspend fun toggleLessonCompleted(lessonId: Long, completed: Boolean) = withContext(Dispatchers.IO) {
        dao.markLessonCompleted(lessonId, completed, System.currentTimeMillis())
        if (completed) addStudyMinutes(5)
        recomputeAchievements()
    }

    suspend fun toggleVocabFavorite(id: Long, isFavorite: Boolean) = withContext(Dispatchers.IO) {
        dao.setVocabFavorite(id, isFavorite)
    }

    suspend fun toggleVocabLearned(id: Long, isLearned: Boolean) = withContext(Dispatchers.IO) {
        dao.setVocabLearned(id, isLearned)
        if (isLearned) addStudyMinutes(1)
        recomputeAchievements()
    }

    suspend fun markConversationPracticed(id: Long) = withContext(Dispatchers.IO) {
        dao.markConversationPracticed(id)
        addStudyMinutes(3)
        recomputeAchievements()
    }

    suspend fun markStoryRead(id: Long) = withContext(Dispatchers.IO) {
        dao.markStoryRead(id)
        addStudyMinutes(4)
        recomputeAchievements()
    }

    suspend fun recordQuizOutcome(
        isCorrect: Boolean,
        topicLabel: String,
        isDailyChallenge: Boolean = false
    ) = withContext(Dispatchers.IO) {
        val current = dao.getUserProgressOnce() ?: UserProgressEntity(id = 1, streakDays = 1, lastActiveDate = todayKey())
        val weakSet = current.weakTopicsPipe
            .split("|")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .toMutableSet()
        if (!isCorrect && topicLabel.isNotBlank()) {
            weakSet.add(topicLabel)
        } else if (isCorrect && topicLabel.isNotBlank()) {
            weakSet.remove(topicLabel)
        }
        dao.upsertUserProgress(
            current.copy(
                totalQuizAttempts = current.totalQuizAttempts + 1,
                totalQuizCorrect = current.totalQuizCorrect + if (isCorrect) 1 else 0,
                totalMinutesSpent = current.totalMinutesSpent + 1,
                weakTopicsPipe = weakSet.take(6).joinToString("|"),
                dailyChallengeCompletedDate = if (isDailyChallenge) todayKey() else current.dailyChallengeCompletedDate
            )
        )
        recomputeAchievements()
    }

    private suspend fun addStudyMinutes(minutes: Int) {
        val current = dao.getUserProgressOnce() ?: UserProgressEntity(id = 1, streakDays = 1, lastActiveDate = todayKey())
        dao.upsertUserProgress(
            current.copy(
                totalMinutesSpent = current.totalMinutesSpent + minutes,
                lastActiveDate = todayKey()
            )
        )
    }

    private suspend fun recomputeAchievements() {
        val lessons = dao.observeAllLessons().first()
        val vocab = dao.getAllVocabOnce()
        val conversations = dao.observeAllConversations().first()
        val stories = dao.observeAllStories().first()
        val progress = dao.getUserProgressOnce() ?: UserProgressEntity()
        val currentAchievements = dao.getAchievementsOnce()

        val learnedWords = vocab.count { it.isLearned }
        val level1Done = lessons.count { it.levelNumber == 1 && it.isCompleted }
        val totalLessonsDone = lessons.count { it.isCompleted }
        val practicedConvs = conversations.count { it.isPracticed }
        val readStories = stories.count { it.isRead }
        val correctQuizzes = progress.totalQuizCorrect

        val now = System.currentTimeMillis()
        val updated = currentAchievements.map { ach ->
            val count = when (ach.id) {
                "first_word" -> learnedWords
                "alphabet_master" -> level1Done
                "words_25" -> learnedWords
                "words_100" -> learnedWords
                "grammar_explorer" -> correctQuizzes
                "conversation_starter" -> practicedConvs
                "story_reader" -> readStories
                "hindi_champion" -> totalLessonsDone
                else -> ach.currentCount
            }
            val unlocked = ach.isUnlocked || count >= ach.targetCount
            ach.copy(
                currentCount = count.coerceAtMost(ach.targetCount),
                isUnlocked = unlocked,
                unlockedAt = if (unlocked && ach.unlockedAt == 0L) now else ach.unlockedAt
            )
        }
        dao.upsertAchievements(updated)
    }

    // --- Teacher Mode CRUD ---
    suspend fun saveLesson(lesson: LessonEntity): Long = withContext(Dispatchers.IO) {
        if (lesson.id == 0L) dao.insertLesson(lesson) else {
            dao.updateLesson(lesson)
            lesson.id
        }
    }

    suspend fun deleteLesson(lessonId: Long) = withContext(Dispatchers.IO) {
        dao.deleteVocabByLesson(lessonId)
        dao.deleteLessonById(lessonId)
    }

    suspend fun saveVocab(item: VocabItemEntity): Long = withContext(Dispatchers.IO) {
        if (item.id == 0L) dao.insertVocab(item) else {
            dao.updateVocab(item)
            item.id
        }
    }

    suspend fun deleteVocab(id: Long) = withContext(Dispatchers.IO) {
        dao.deleteVocabById(id)
    }

    suspend fun saveQuiz(quiz: QuizQuestionEntity): Long = withContext(Dispatchers.IO) {
        if (quiz.id == 0L) dao.insertQuiz(quiz) else {
            dao.updateQuiz(quiz)
            quiz.id
        }
    }

    suspend fun deleteQuiz(id: Long) = withContext(Dispatchers.IO) {
        dao.deleteQuizById(id)
    }

    suspend fun exportTeacherJson(): String = withContext(Dispatchers.IO) {
        TeacherContentSerializer.exportToJson(
            lessons = dao.observeAllLessons().first(),
            vocab = dao.getAllVocabOnce(),
            quizzes = dao.getAllQuizzesOnce()
        )
    }

    suspend fun exportVocabCsv(): String = withContext(Dispatchers.IO) {
        TeacherContentSerializer.exportVocabToCsv(dao.getAllVocabOnce())
    }

    suspend fun importTeacherJson(json: String): String = withContext(Dispatchers.IO) {
        val bundle = TeacherContentSerializer.importFromJson(json)
        val insertedLessonIds = bundle.lessons.map { dao.insertLesson(it) }
        val fallbackLessonId = insertedLessonIds.firstOrNull() ?: dao.observeAllLessons().first().firstOrNull()?.id ?: 1L
        val vocabFixed = bundle.vocab.map { v ->
            val targetLesson = if (dao.getLessonById(v.lessonId) != null) v.lessonId else fallbackLessonId
            v.copy(lessonId = targetLesson)
        }
        dao.insertVocabList(vocabFixed)
        val quizzesFixed = bundle.quizzes.map { q ->
            val targetLesson = if (dao.getLessonById(q.lessonId) != null) q.lessonId else fallbackLessonId
            q.copy(lessonId = targetLesson)
        }
        dao.insertQuizzes(quizzesFixed)
        "Imported ${bundle.lessons.size} lessons, ${vocabFixed.size} words, ${quizzesFixed.size} quizzes"
    }

    suspend fun importVocabCsv(csv: String): String = withContext(Dispatchers.IO) {
        val defaultLesson = dao.observeAllLessons().first().firstOrNull()?.id ?: 1L
        val items = TeacherContentSerializer.importVocabFromCsv(csv, defaultLesson)
        dao.insertVocabList(items)
        "Imported ${items.size} vocabulary words from CSV"
    }

    suspend fun resetAllProgress() = withContext(Dispatchers.IO) {
        dao.resetLessonProgress()
        dao.resetVocabLearned()
        dao.resetConversations()
        dao.resetStories()
        dao.upsertUserProgress(
            UserProgressEntity(
                id = 1,
                streakDays = 1,
                lastActiveDate = todayKey(),
                totalMinutesSpent = 0,
                totalQuizAttempts = 0,
                totalQuizCorrect = 0,
                dailyChallengeCompletedDate = "",
                weakTopicsPipe = ""
            )
        )
        dao.upsertAchievements(CurriculumSeedLevels4To6.buildInitialAchievements())
    }

    fun todayKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun yesterdayKey(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }
}
