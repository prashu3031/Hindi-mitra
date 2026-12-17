package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.R
import com.example.audio.RecorderState
import com.example.audio.TtsState
import com.example.data.model.ExplanationLanguage
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.LocalFontScale
import com.example.ui.theme.LocalHindiMitraStyle
import com.example.ui.theme.SuccessGreen

@Composable
fun HindiAudioButton(
    textToSpeak: String,
    utteranceId: String,
    ttsState: TtsState,
    onSpeak: () -> Unit,
    modifier: Modifier = Modifier,
    isPrimary: Boolean = false
) {
    val isThisPlaying = ttsState.isSpeaking && ttsState.currentUtteranceId == utteranceId
    val infiniteTransition = rememberInfiniteTransition(label = "audio_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isThisPlaying) 1.12f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(520),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )
    val containerColor by animateColorAsState(
        targetValue = when {
            isThisPlaying -> MaterialTheme.colorScheme.primary
            isPrimary -> MaterialTheme.colorScheme.primaryContainer
            else -> MaterialTheme.colorScheme.secondaryContainer
        },
        label = "audio_btn_bg"
    )
    val contentColor by animateColorAsState(
        targetValue = when {
            isThisPlaying -> MaterialTheme.colorScheme.onPrimary
            isPrimary -> MaterialTheme.colorScheme.onPrimaryContainer
            else -> MaterialTheme.colorScheme.onSecondaryContainer
        },
        label = "audio_btn_fg"
    )

    FilledTonalIconButton(
        onClick = onSpeak,
        modifier = modifier
            .scale(pulseScale)
            .testTag("audio_btn_$utteranceId"),
        shape = CircleShape,
        colors = IconButtonDefaults.filledTonalIconButtonColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        Icon(
            imageVector = if (isThisPlaying) Icons.Filled.GraphicEq else Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = stringResource(R.string.cd_speak_hindi) + ": $textToSpeak",
            modifier = Modifier.size(22.dp)
        )
    }
}

@Composable
fun HindiVoiceMissingBanner(
    ttsState: TtsState,
    onInstallVoice: () -> Unit,
    onRecheck: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (ttsState.isHindiAvailable) return
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Icon(
                    imageVector = Icons.Filled.Warning,
                    contentDescription = "Hindi voice notice",
                    tint = MaterialTheme.colorScheme.onTertiaryContainer
                )
                Text(
                    text = "Hindi (hi-IN) Offline Voice Recommended",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
            }
            Text(
                text = "Install the free Google Hindi speech voice on your device for crystal-clear offline pronunciation. (இந்தி ஒலிப்பிற்காக இந்தி குரலை நிறுவவும்.)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onTertiaryContainer
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onInstallVoice, modifier = Modifier.testTag("install_hindi_voice_btn")) {
                    Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Install Hindi Voice")
                }
                OutlinedButton(onClick = onRecheck) {
                    Text("Recheck")
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AudioControlBar(
    ttsState: TtsState,
    onPlayAll: (() -> Unit)? = null,
    playAllLabel: String = "Play All",
    onPause: () -> Unit,
    onResume: () -> Unit,
    onStop: () -> Unit,
    onRepeatLast: () -> Unit,
    onToggleRepeatMode: () -> Unit,
    onToggleSpeed: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isSlow = ttsState.speechRate <= 0.7f
    val appStyle = LocalHindiMitraStyle.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = appStyle.cardSurface,
        border = BorderStroke(1.dp, appStyle.cardBorder),
        tonalElevation = if (appStyle.isGlass) 0.dp else 1.dp
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                if (onPlayAll != null) {
                    Button(
                        onClick = {
                            if (ttsState.isSpeaking) onPause()
                            else if (ttsState.isPaused) onResume()
                            else onPlayAll()
                        },
                        modifier = Modifier.testTag("audio_play_all_btn")
                    ) {
                        Icon(
                            imageVector = when {
                                ttsState.isSpeaking -> Icons.Filled.Pause
                                else -> Icons.Filled.PlayArrow
                            },
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = when {
                                ttsState.isSpeaking -> "Pause"
                                ttsState.isPaused -> "Resume"
                                else -> playAllLabel
                            }
                        )
                    }
                } else if (ttsState.isSpeaking || ttsState.isPaused) {
                    FilledTonalButton(
                        onClick = { if (ttsState.isSpeaking) onPause() else onResume() }
                    ) {
                        Icon(
                            imageVector = if (ttsState.isSpeaking) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(if (ttsState.isSpeaking) "Pause" else "Resume")
                    }
                }

                if (ttsState.isSpeaking || ttsState.isPaused) {
                    OutlinedButton(onClick = onStop, modifier = Modifier.testTag("audio_stop_btn")) {
                        Icon(Icons.Filled.Stop, contentDescription = "Stop audio", modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Stop")
                    }
                }

                FilterChip(
                    selected = isSlow,
                    onClick = onToggleSpeed,
                    label = { Text(if (isSlow) "0.5x Slow" else "1.0x Normal") },
                    leadingIcon = { Icon(Icons.Filled.Speed, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("audio_speed_chip")
                )

                FilterChip(
                    selected = ttsState.isRepeatEnabled,
                    onClick = onToggleRepeatMode,
                    label = { Text("Loop") },
                    leadingIcon = { Icon(Icons.Filled.Repeat, contentDescription = null, modifier = Modifier.size(16.dp)) }
                )

                if (ttsState.lastSpokenText.isNotEmpty()) {
                    FilterChip(
                        selected = false,
                        onClick = onRepeatLast,
                        label = { Text("Replay") },
                        leadingIcon = { Icon(Icons.Filled.Replay, contentDescription = null, modifier = Modifier.size(16.dp)) }
                    )
                }
            }
            if (ttsState.totalQueueSize > 0 && ttsState.currentQueueIndex >= 0) {
                Text(
                    text = "Playing ${ttsState.currentQueueIndex + 1} of ${ttsState.totalQueueSize}...",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun TrilingualMeaningBlock(
    hindi: String,
    transliteration: String,
    tamil: String,
    english: String,
    language: ExplanationLanguage,
    showTransliteration: Boolean,
    largeHindi: Boolean = true,
    modifier: Modifier = Modifier
) {
    val scale = LocalFontScale.current
    val isTamil = language == ExplanationLanguage.TAMIL
    val meaning = if (isTamil) tamil.ifBlank { english } else english.ifBlank { tamil }

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(
            text = hindi,
            fontSize = ((if (largeHindi) 24f else 18f) * scale).sp,
            lineHeight = ((if (largeHindi) 32f else 25f) * scale).sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        if (showTransliteration && transliteration.isNotBlank()) {
            Text(
                text = transliteration,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (meaning.isNotBlank()) {
            Text(
                text = meaning,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun LocalizedText(
    english: String,
    tamil: String,
    language: ExplanationLanguage,
    style: androidx.compose.ui.text.TextStyle = MaterialTheme.typography.bodyMedium,
    color: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface
) {
    val text = if (language == ExplanationLanguage.TAMIL) {
        tamil.ifBlank { english }
    } else {
        english.ifBlank { tamil }
    }
    Text(text = text, style = style, color = color)
}

@Composable
fun PronunciationStudioCard(
    targetHindi: String,
    targetTranslit: String,
    ttsState: TtsState,
    recorderState: RecorderState,
    onSpeakNormal: () -> Unit,
    onSpeakSlow: () -> Unit,
    onStartRecording: () -> Unit,
    onStopRecording: () -> Unit,
    onPlayRecording: () -> Unit,
    onStopPlayback: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var permissionDeniedMsg by remember { mutableStateOf(false) }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            permissionDeniedMsg = false
            onStartRecording()
        } else {
            permissionDeniedMsg = true
        }
    }

    val appStyle = LocalHindiMitraStyle.current
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = appStyle.cardSurface),
        border = BorderStroke(1.dp, appStyle.cardBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "Pronunciation Practice",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = targetHindi,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (targetTranslit.isNotBlank()) {
                Text(
                    text = targetTranslit,
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                FilledTonalButton(
                    onClick = onSpeakNormal,
                    modifier = Modifier.weight(1f).testTag("studio_listen_1x")
                ) {
                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Listen 1x")
                }
                OutlinedButton(
                    onClick = onSpeakSlow,
                    modifier = Modifier.weight(1f).testTag("studio_listen_slow")
                ) {
                    Icon(Icons.Filled.Speed, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Slow 0.5x")
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = {
                        if (recorderState.isRecording) {
                            onStopRecording()
                        } else {
                            val hasPerm = ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.RECORD_AUDIO
                            ) == PackageManager.PERMISSION_GRANTED
                            if (hasPerm) {
                                permissionDeniedMsg = false
                                onStartRecording()
                            } else {
                                micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (recorderState.isRecording) ErrorCrimson else MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier.weight(1f).testTag("studio_record_btn")
                ) {
                    Icon(
                        imageVector = if (recorderState.isRecording) Icons.Filled.Stop else Icons.Filled.Mic,
                        contentDescription = stringResource(R.string.cd_record),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(if (recorderState.isRecording) "Stop Recording" else "Record Voice")
                }

                if (recorderState.hasRecording) {
                    FilledTonalButton(
                        onClick = { if (recorderState.isPlaying) onStopPlayback() else onPlayRecording() },
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = if (recorderState.isPlaying) SuccessGreen else MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = if (recorderState.isPlaying) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        modifier = Modifier.weight(1f).testTag("studio_play_recording_btn")
                    ) {
                        Icon(
                            imageVector = if (recorderState.isPlaying) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                            contentDescription = stringResource(R.string.cd_play_recording),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (recorderState.isPlaying) "Stop" else "My Voice")
                    }
                }
            }

            if (permissionDeniedMsg) {
                Text(
                    text = "Microphone permission is needed to record your pronunciation. You can still listen to Hindi audio anytime!",
                    style = MaterialTheme.typography.bodySmall,
                    color = ErrorCrimson
                )
            } else if (recorderState.errorMessage.isNotBlank()) {
                Text(
                    text = recorderState.errorMessage,
                    style = MaterialTheme.typography.bodySmall,
                    color = ErrorCrimson
                )
            } else if (recorderState.isRecording) {
                Text(
                    text = "Recording... Speak clearly in Hindi, then tap Stop.",
                    style = MaterialTheme.typography.labelMedium,
                    color = ErrorCrimson
                )
            }
        }
    }
}
