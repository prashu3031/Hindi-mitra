package com.example.audio

import android.content.Context
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.os.Build
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.io.File

data class RecorderState(
    val isRecording: Boolean = false,
    val isPlaying: Boolean = false,
    val hasRecording: Boolean = false,
    val errorMessage: String = ""
)

class PronunciationRecorder(private val context: Context) {

    private var recorder: MediaRecorder? = null
    private var player: MediaPlayer? = null
    private val outputFile: File
        get() = File(context.cacheDir, "hindi_mitra_pronunciation.m4a")

    private val _state = MutableStateFlow(RecorderState(hasRecording = outputFile.exists()))
    val state: StateFlow<RecorderState> = _state.asStateFlow()

    fun startRecording() {
        stopPlayback()
        stopRecording()
        runCatching {
            val file = outputFile
            if (file.exists()) file.delete()
            val mr = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                @Suppress("DEPRECATION")
                MediaRecorder()
            }
            mr.setAudioSource(MediaRecorder.AudioSource.MIC)
            mr.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            mr.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            mr.setAudioSamplingRate(44100)
            mr.setAudioEncodingBitRate(96000)
            mr.setOutputFile(file.absolutePath)
            mr.prepare()
            mr.start()
            recorder = mr
            _state.update {
                it.copy(isRecording = true, isPlaying = false, errorMessage = "")
            }
        }.onFailure { e ->
            releaseRecorder()
            _state.update {
                it.copy(
                    isRecording = false,
                    errorMessage = "Could not start recording: ${e.localizedMessage ?: "Microphone unavailable"}"
                )
            }
        }
    }

    fun stopRecording() {
        val mr = recorder ?: return
        runCatching {
            mr.stop()
        }
        releaseRecorder()
        val exists = outputFile.exists() && outputFile.length() > 0L
        _state.update {
            it.copy(isRecording = false, hasRecording = exists)
        }
    }

    fun playRecording() {
        if (!outputFile.exists()) return
        stopRecording()
        stopPlayback()
        runCatching {
            val mp = MediaPlayer().apply {
                setDataSource(outputFile.absolutePath)
                setOnCompletionListener {
                    stopPlayback()
                }
                setOnErrorListener { _, _, _ ->
                    stopPlayback()
                    true
                }
                prepare()
                start()
            }
            player = mp
            _state.update { it.copy(isPlaying = true, errorMessage = "") }
        }.onFailure {
            stopPlayback()
            _state.update { it.copy(errorMessage = "Could not play back recording.") }
        }
    }

    fun stopPlayback() {
        runCatching {
            player?.stop()
            player?.release()
        }
        player = null
        _state.update { it.copy(isPlaying = false) }
    }

    private fun releaseRecorder() {
        runCatching { recorder?.release() }
        recorder = null
    }

    fun release() {
        stopRecording()
        stopPlayback()
    }
}
