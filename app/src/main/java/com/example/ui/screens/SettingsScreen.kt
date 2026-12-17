package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.R
import com.example.audio.TtsState
import com.example.data.model.AccentPalette
import com.example.data.model.AppThemeMode
import com.example.data.model.ExplanationLanguage
import com.example.data.model.FontSizeScale
import com.example.data.model.UserPreferences
import com.example.ui.components.AccentDotRow
import com.example.ui.components.KidChunkyCard
import com.example.ui.components.ThemePreviewGrid
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.LocalHindiMitraStyle
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    preferences: UserPreferences,
    ttsState: TtsState,
    offlineStatsSummary: String,
    onBack: () -> Unit,
    onLanguageChange: (ExplanationLanguage) -> Unit,
    onThemeChange: (AppThemeMode) -> Unit,
    onAccentChange: (AccentPalette) -> Unit,
    onFontScaleChange: (FontSizeScale) -> Unit,
    onSpeechRateChange: (Float) -> Unit,
    onSelectVoice: (String) -> Unit,
    onTestAudio: () -> Unit,
    onInstallHindiVoice: () -> Unit,
    onRecheckVoices: () -> Unit,
    onReminderChange: (Boolean, Int, Int) -> Unit,
    onHighContrastChange: (Boolean) -> Unit,
    onShowTransliterationChange: (Boolean) -> Unit,
    onResetProgress: () -> Unit
) {
    val context = LocalContext.current
    var showResetDialog by remember { mutableStateOf(false) }

    val notifPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onReminderChange(true, preferences.dailyReminderHour, preferences.dailyReminderMinute)
        }
    }

    val appStyle = LocalHindiMitraStyle.current
    val isTamil = preferences.explanationLanguage == ExplanationLanguage.TAMIL
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = appStyle.barContainer),
                title = { Text(if (isTamil) "அமைப்புகள்" else "Settings", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("settings_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 1. Support Language (strictly EN or தமிழ்)
            item {
                SettingsSectionCard(if (isTamil) "விளக்க மொழி" else "Support Language") {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(ExplanationLanguage.ENGLISH, ExplanationLanguage.TAMIL).forEach { lang ->
                            FilterChip(
                                selected = preferences.explanationLanguage == lang,
                                onClick = { onLanguageChange(lang) },
                                label = { Text(if (lang == ExplanationLanguage.TAMIL) "தமிழ் (Tamil)" else "English") },
                                modifier = Modifier.testTag("settings_lang_${lang.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            // 2. Audio & Hindi Voice Settings
            item {
                SettingsSectionCard(if (isTamil) "இந்தி ஒலிப்பு அமைப்புகள்" else "Hindi Audio & Voice") {
                    Text("Playback Speed", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = preferences.speechRate <= 0.7f,
                            onClick = { onSpeechRateChange(0.5f) },
                            label = { Text("0.5x Slow (Beginner)") }
                        )
                        FilterChip(
                            selected = preferences.speechRate > 0.7f,
                            onClick = { onSpeechRateChange(1.0f) },
                            label = { Text("1.0x Normal") }
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        FilledTonalButton(onClick = onTestAudio, modifier = Modifier.weight(1f).testTag("settings_test_audio_btn")) {
                            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Test Hindi Voice")
                        }
                        OutlinedButton(onClick = onInstallHindiVoice, modifier = Modifier.weight(1f)) {
                            Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Voice Data")
                        }
                    }

                    Text(
                        text = if (ttsState.isHindiAvailable) "Status: Hindi (hi-IN) voice ready ✓" else "Status: Hindi voice pack missing — tap Voice Data to install.",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (ttsState.isHindiAvailable) SuccessGreen else ErrorCrimson
                    )

                    if (ttsState.availableHindiVoices.isNotEmpty()) {
                        Text("Available Hindi Voices:", style = MaterialTheme.typography.labelMedium)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            ttsState.availableHindiVoices.take(6).forEach { voice ->
                                FilterChip(
                                    selected = ttsState.selectedVoiceName == voice.name,
                                    onClick = { onSelectVoice(voice.name) },
                                    label = { Text(voice.displayLabel) }
                                )
                            }
                        }
                    } else {
                        TextButton(onClick = onRecheckVoices) { Text("Recheck Installed Voices") }
                    }
                }
            }

            // 3. Appearance: Visual Theme Picker, Accent & Font Size
            item {
                SettingsSectionCard(if (isTamil) "தீம் & நிறங்கள்" else "Theme & Accent Colors") {
                    Text("App Theme (Uniform Colors)", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                    ThemePreviewGrid(
                        currentTheme = preferences.themeMode,
                        currentAccent = preferences.accentPalette,
                        onSelectTheme = onThemeChange
                    )

                    Text("Accent Color", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                    AccentDotRow(
                        currentAccent = preferences.accentPalette,
                        onSelectAccent = onAccentChange
                    )

                    Text("Text Size", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        FontSizeScale.entries.forEach { scale ->
                            FilterChip(
                                selected = preferences.fontSizeScale == scale,
                                onClick = { onFontScaleChange(scale) },
                                label = { Text(scale.label) }
                            )
                        }
                    }
                }
            }

            // 4. Accessibility
            item {
                SettingsSectionCard("Accessibility & Reading Aids") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Show Roman Transliteration", style = MaterialTheme.typography.titleSmall)
                            Text("Display pronunciation guide (e.g., Namaste) below Hindi", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(checked = preferences.showTransliteration, onCheckedChange = onShowTransliterationChange)
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("High Contrast Mode", style = MaterialTheme.typography.titleSmall)
                            Text("Stronger text and border contrast for easier reading", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(checked = preferences.highContrastMode, onCheckedChange = onHighContrastChange)
                    }
                }
            }

            // 5. Daily Reminder
            item {
                SettingsSectionCard(if (isTamil) "தினசரி நினைவூட்டல்" else "Daily Learning Reminder") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
                            Icon(Icons.Filled.NotificationsActive, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Column {
                                Text("Daily Study Reminder", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    if (preferences.dailyReminderEnabled) "Scheduled at %02d:%02d".format(preferences.dailyReminderHour, preferences.dailyReminderMinute)
                                    else "Off — turn on to protect your streak",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = preferences.dailyReminderEnabled,
                            onCheckedChange = { wantEnabled ->
                                if (wantEnabled) {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                                    ) {
                                        notifPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    } else {
                                        onReminderChange(true, preferences.dailyReminderHour, preferences.dailyReminderMinute)
                                    }
                                } else {
                                    onReminderChange(false, preferences.dailyReminderHour, preferences.dailyReminderMinute)
                                }
                            }
                        )
                    }
                    if (preferences.dailyReminderEnabled) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(7 to 0, 17 to 0, 19 to 0, 20 to 30).forEach { (h, m) ->
                                FilterChip(
                                    selected = preferences.dailyReminderHour == h && preferences.dailyReminderMinute == m,
                                    onClick = { onReminderChange(true, h, m) },
                                    label = { Text("%02d:%02d".format(h, m)) }
                                )
                            }
                        }
                    }
                }
            }

            // 6. Offline Content & Reset
            item {
                SettingsSectionCard("Offline Content & Data Management") {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Filled.OfflinePin, contentDescription = null, tint = SuccessGreen)
                        Text(offlineStatsSummary, style = MaterialTheme.typography.bodyMedium)
                    }
                    Text(
                        "All built-in lessons, vocabulary, quizzes, conversations, stories, and teacher edits are stored locally on your device for offline learning.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = { showResetDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = ErrorCrimson),
                        modifier = Modifier.fillMaxWidth().testTag("settings_reset_btn")
                    ) {
                        Icon(Icons.Filled.DeleteForever, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Reset Learning Progress")
                    }
                }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset Learning Progress?") },
            text = { Text("This clears completed lessons, learned word checkmarks, streaks, quiz scores, and achievements. Your custom Teacher lessons will remain safe.") },
            confirmButton = {
                Button(
                    onClick = {
                        showResetDialog = false
                        onResetProgress()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorCrimson)
                ) { Text("Reset Progress") }
            },
            dismissButton = { TextButton(onClick = { showResetDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun SettingsSectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    KidChunkyCard(cornerRadius = 20.dp) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            content()
        }
    }
}
