package com.example.audio

import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Locale

data class TtsVoiceOption(
    val name: String,
    val displayLabel: String,
    val isOffline: Boolean
)

data class TtsState(
    val isReady: Boolean = false,
    val isHindiAvailable: Boolean = true,
    val availableHindiVoices: List<TtsVoiceOption> = emptyList(),
    val selectedVoiceName: String = "",
    val isSpeaking: Boolean = false,
    val isPaused: Boolean = false,
    val currentUtteranceId: String = "",
    val currentQueueIndex: Int = -1,
    val totalQueueSize: Int = 0,
    val speechRate: Float = 1.0f,
    val isRepeatEnabled: Boolean = false,
    val lastSpokenText: String = "",
    val statusMessage: String = ""
)

class HindiTtsManager(private val context: Context) {

    private val hindiLocale = Locale("hi", "IN")
    private var tts: TextToSpeech? = null
    private var customMediaPlayer: MediaPlayer? = null

    private var activeQueue: List<Pair<String, String>> = emptyList() // Pair(id, hindiText)
    private var pausedIndex: Int = -1

    private val _state = MutableStateFlow(TtsState())
    val state: StateFlow<TtsState> = _state.asStateFlow()

    init {
        initEngine()
    }

    private fun initEngine() {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                configureHindiLocale()
            } else {
                _state.update {
                    it.copy(
                        isReady = false,
                        isHindiAvailable = false,
                        statusMessage = "Text-to-Speech engine could not initialize on this device."
                    )
                }
            }
        }
    }

    fun refreshHindiVoiceStatus() {
        configureHindiLocale()
    }

    private fun configureHindiLocale() {
        val engine = tts ?: return
        val availability = engine.setLanguage(hindiLocale)
        val hindiAvailable = availability != TextToSpeech.LANG_MISSING_DATA &&
            availability != TextToSpeech.LANG_NOT_SUPPORTED

        val voices: List<Voice> = runCatching {
            engine.voices?.filter { v ->
                v.locale.language.equals("hi", ignoreCase = true)
            }?.sortedBy { it.isNetworkConnectionRequired } ?: emptyList()
        }.getOrDefault(emptyList())

        val options = voices.mapIndexed { idx, voice ->
            val modeLabel = if (voice.isNetworkConnectionRequired) "Online" else "Offline"
            TtsVoiceOption(
                name = voice.name,
                displayLabel = "Hindi Voice ${idx + 1} ($modeLabel)",
                isOffline = !voice.isNetworkConnectionRequired
            )
        }

        val currentVoiceName = _state.value.selectedVoiceName
        if (currentVoiceName.isNotEmpty()) {
            voices.firstOrNull { it.name == currentVoiceName }?.let { engine.voice = it }
        } else {
            voices.firstOrNull { !it.isNetworkConnectionRequired }?.let { engine.voice = it }
        }

        engine.setSpeechRate(_state.value.speechRate)
        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                val id = utteranceId ?: ""
                val queueIdx = activeQueue.indexOfFirst { it.first == id }
                _state.update {
                    it.copy(
                        isSpeaking = true,
                        isPaused = false,
                        currentUtteranceId = id,
                        currentQueueIndex = if (queueIdx >= 0) queueIdx else it.currentQueueIndex
                    )
                }
            }

            override fun onDone(utteranceId: String?) {
                val id = utteranceId ?: ""
                val st = _state.value
                if (activeQueue.isNotEmpty()) {
                    val idx = activeQueue.indexOfFirst { it.first == id }
                    val nextIdx = idx + 1
                    if (nextIdx in activeQueue.indices) {
                        speakQueueItemAt(nextIdx)
                        return
                    } else if (st.isRepeatEnabled && activeQueue.isNotEmpty()) {
                        speakQueueItemAt(0)
                        return
                    }
                } else if (st.isRepeatEnabled && st.lastSpokenText.isNotEmpty() && !st.isPaused) {
                    speakInternal(st.lastSpokenText, id)
                    return
                }
                _state.update {
                    it.copy(
                        isSpeaking = false,
                        isPaused = false,
                        currentUtteranceId = "",
                        currentQueueIndex = -1,
                        totalQueueSize = 0
                    )
                }
                activeQueue = emptyList()
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                _state.update {
                    it.copy(
                        isSpeaking = false,
                        isPaused = false,
                        currentUtteranceId = "",
                        statusMessage = "Unable to play Hindi audio. Check Hindi voice in Settings."
                    )
                }
            }
        })

        _state.update {
            it.copy(
                isReady = true,
                isHindiAvailable = hindiAvailable || options.isNotEmpty(),
                availableHindiVoices = options,
                selectedVoiceName = engine.voice?.name ?: currentVoiceName,
                statusMessage = if (hindiAvailable || options.isNotEmpty()) "" else "Hindi (hi-IN) voice pack is not installed yet."
            )
        }
    }

    fun speak(text: String, utteranceId: String = "single_${System.currentTimeMillis()}", audioUri: String = "") {
        stopCustomPlayer()
        activeQueue = emptyList()
        pausedIndex = -1

        if (audioUri.isNotBlank()) {
            val played = tryPlayAudioUri(audioUri, utteranceId)
            if (played) return
        }

        val cleaned = sanitizeForHindiSpeech(text)
        if (cleaned.isEmpty()) return
        _state.update {
            it.copy(
                lastSpokenText = cleaned,
                currentQueueIndex = -1,
                totalQueueSize = 0,
                isPaused = false
            )
        }
        speakInternal(cleaned, utteranceId)
    }

    fun speakQueue(items: List<Pair<String, String>>, startIndex: Int = 0) {
        stopCustomPlayer()
        if (items.isEmpty()) return
        val safeStart = startIndex.coerceIn(0, items.lastIndex)
        activeQueue = items.map { (id, text) -> id to sanitizeForHindiSpeech(text) }
        pausedIndex = -1
        _state.update {
            it.copy(
                totalQueueSize = activeQueue.size,
                currentQueueIndex = safeStart,
                isPaused = false,
                lastSpokenText = activeQueue[safeStart].second
            )
        }
        speakQueueItemAt(safeStart)
    }

    private fun speakQueueItemAt(index: Int) {
        val pair = activeQueue.getOrNull(index) ?: return
        _state.update {
            it.copy(
                currentQueueIndex = index,
                currentUtteranceId = pair.first,
                lastSpokenText = pair.second
            )
        }
        speakInternal(pair.second, pair.first)
    }

    private fun speakInternal(text: String, utteranceId: String) {
        val engine = tts ?: return
        engine.setSpeechRate(_state.value.speechRate)
        val params = Bundle().apply {
            putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, utteranceId)
        }
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, params, utteranceId)
    }

    fun pause() {
        val st = _state.value
        if (!st.isSpeaking) return
        stopCustomPlayer()
        pausedIndex = st.currentQueueIndex
        tts?.stop()
        _state.update { it.copy(isSpeaking = false, isPaused = true) }
    }

    fun resume() {
        val st = _state.value
        if (!st.isPaused) {
            if (st.lastSpokenText.isNotEmpty()) {
                speak(st.lastSpokenText)
            }
            return
        }
        if (activeQueue.isNotEmpty() && pausedIndex in activeQueue.indices) {
            _state.update { it.copy(isPaused = false) }
            speakQueueItemAt(pausedIndex)
        } else if (st.lastSpokenText.isNotEmpty()) {
            _state.update { it.copy(isPaused = false) }
            speakInternal(st.lastSpokenText, st.currentUtteranceId.ifEmpty { "resume_${System.currentTimeMillis()}" })
        }
    }

    fun stop() {
        stopCustomPlayer()
        activeQueue = emptyList()
        pausedIndex = -1
        tts?.stop()
        _state.update {
            it.copy(
                isSpeaking = false,
                isPaused = false,
                currentUtteranceId = "",
                currentQueueIndex = -1,
                totalQueueSize = 0
            )
        }
    }

    fun repeatLast() {
        val last = _state.value.lastSpokenText
        if (last.isNotEmpty()) {
            speak(last, "repeat_${System.currentTimeMillis()}")
        }
    }

    fun setSpeechRate(rate: Float) {
        val clamped = rate.coerceIn(0.4f, 1.5f)
        tts?.setSpeechRate(clamped)
        _state.update { it.copy(speechRate = clamped) }
    }

    fun toggleRepeatMode() {
        _state.update { it.copy(isRepeatEnabled = !it.isRepeatEnabled) }
    }

    fun selectVoice(voiceName: String) {
        val engine = tts ?: return
        runCatching {
            val match = engine.voices?.firstOrNull { it.name == voiceName }
            if (match != null) {
                engine.voice = match
                _state.update { it.copy(selectedVoiceName = voiceName) }
            }
        }
    }

    fun openInstallHindiVoiceIntent(activityContext: Context) {
        val installIntent = Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        val fallbackIntent = Intent("com.android.settings.TTS_SETTINGS").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching {
            activityContext.startActivity(installIntent)
        }.onFailure {
            runCatching { activityContext.startActivity(fallbackIntent) }
        }
    }

    private fun tryPlayAudioUri(uriString: String, utteranceId: String): Boolean {
        return runCatching {
            val player = MediaPlayer().apply {
                setDataSource(context, Uri.parse(uriString))
                setOnPreparedListener {
                    _state.update { s -> s.copy(isSpeaking = true, isPaused = false, currentUtteranceId = utteranceId) }
                    start()
                }
                setOnCompletionListener {
                    _state.update { s -> s.copy(isSpeaking = false, currentUtteranceId = "") }
                    stopCustomPlayer()
                }
                setOnErrorListener { _, _, _ ->
                    _state.update { s -> s.copy(isSpeaking = false, currentUtteranceId = "") }
                    stopCustomPlayer()
                    true
                }
                prepareAsync()
            }
            customMediaPlayer = player
            true
        }.getOrDefault(false)
    }

    private fun stopCustomPlayer() {
        runCatching {
            customMediaPlayer?.stop()
            customMediaPlayer?.release()
        }
        customMediaPlayer = null
    }

    private fun sanitizeForHindiSpeech(raw: String): String {
        return raw
            .replace("→", ", ")
            .replace("...", " ")
            .replace("___", " खाली स्थान ")
            .trim()
    }

    fun shutdown() {
        stopCustomPlayer()
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
