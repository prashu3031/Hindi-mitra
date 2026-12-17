package com.example.data.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AccentPalette
import com.example.data.model.AppThemeMode
import com.example.data.model.ExplanationLanguage
import com.example.data.model.FontSizeScale
import com.example.data.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "hindi_mitra_prefs")

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val EXPLANATION_LANGUAGE = stringPreferencesKey("explanation_language")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val ACCENT_PALETTE = stringPreferencesKey("accent_palette")
        val FONT_SIZE_SCALE = stringPreferencesKey("font_size_scale")
        val SPEECH_RATE = floatPreferencesKey("speech_rate")
        val SELECTED_VOICE_NAME = stringPreferencesKey("selected_voice_name")
        val DAILY_REMINDER_ENABLED = booleanPreferencesKey("daily_reminder_enabled")
        val DAILY_REMINDER_HOUR = intPreferencesKey("daily_reminder_hour")
        val DAILY_REMINDER_MINUTE = intPreferencesKey("daily_reminder_minute")
        val HIGH_CONTRAST_MODE = booleanPreferencesKey("high_contrast_mode")
        val SHOW_TRANSLITERATION = booleanPreferencesKey("show_transliteration")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
            explanationLanguage = prefs[Keys.EXPLANATION_LANGUAGE]?.let { saved ->
                when (saved) {
                    "TAMIL" -> ExplanationLanguage.TAMIL
                    else -> ExplanationLanguage.ENGLISH
                }
            } ?: ExplanationLanguage.ENGLISH,
            themeMode = prefs[Keys.THEME_MODE]?.let { saved ->
                when (saved) {
                    "COLORFUL" -> AppThemeMode.SUNNY_KIDS
                    "DARK" -> AppThemeMode.MIDNIGHT_DARK
                    "LIGHT", "MINIMAL" -> AppThemeMode.GOOGLE_MATERIAL
                    else -> runCatching { AppThemeMode.valueOf(saved) }.getOrDefault(AppThemeMode.GOOGLE_MATERIAL)
                }
            } ?: AppThemeMode.GOOGLE_MATERIAL,
            accentPalette = prefs[Keys.ACCENT_PALETTE]?.let {
                runCatching { AccentPalette.valueOf(it) }.getOrDefault(AccentPalette.ROYAL_INDIGO)
            } ?: AccentPalette.ROYAL_INDIGO,
            fontSizeScale = prefs[Keys.FONT_SIZE_SCALE]?.let {
                runCatching { FontSizeScale.valueOf(it) }.getOrDefault(FontSizeScale.NORMAL)
            } ?: FontSizeScale.NORMAL,
            speechRate = prefs[Keys.SPEECH_RATE] ?: 1.0f,
            selectedVoiceName = prefs[Keys.SELECTED_VOICE_NAME] ?: "",
            dailyReminderEnabled = prefs[Keys.DAILY_REMINDER_ENABLED] ?: false,
            dailyReminderHour = prefs[Keys.DAILY_REMINDER_HOUR] ?: 19,
            dailyReminderMinute = prefs[Keys.DAILY_REMINDER_MINUTE] ?: 0,
            highContrastMode = prefs[Keys.HIGH_CONTRAST_MODE] ?: false,
            showTransliteration = prefs[Keys.SHOW_TRANSLITERATION] ?: true
        )
    }

    suspend fun completeOnboarding(language: ExplanationLanguage) {
        context.dataStore.edit { prefs ->
            prefs[Keys.ONBOARDING_COMPLETED] = true
            prefs[Keys.EXPLANATION_LANGUAGE] = language.name
        }
    }

    suspend fun setExplanationLanguage(language: ExplanationLanguage) {
        context.dataStore.edit { it[Keys.EXPLANATION_LANGUAGE] = language.name }
    }

    suspend fun setThemeMode(mode: AppThemeMode) {
        context.dataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setAccentPalette(palette: AccentPalette) {
        context.dataStore.edit { it[Keys.ACCENT_PALETTE] = palette.name }
    }

    suspend fun setFontSizeScale(scale: FontSizeScale) {
        context.dataStore.edit { it[Keys.FONT_SIZE_SCALE] = scale.name }
    }

    suspend fun setSpeechRate(rate: Float) {
        context.dataStore.edit { it[Keys.SPEECH_RATE] = rate }
    }

    suspend fun setSelectedVoiceName(voiceName: String) {
        context.dataStore.edit { it[Keys.SELECTED_VOICE_NAME] = voiceName }
    }

    suspend fun setDailyReminder(enabled: Boolean, hour: Int, minute: Int) {
        context.dataStore.edit {
            it[Keys.DAILY_REMINDER_ENABLED] = enabled
            it[Keys.DAILY_REMINDER_HOUR] = hour
            it[Keys.DAILY_REMINDER_MINUTE] = minute
        }
    }

    suspend fun setHighContrastMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.HIGH_CONTRAST_MODE] = enabled }
    }

    suspend fun setShowTransliteration(show: Boolean) {
        context.dataStore.edit { it[Keys.SHOW_TRANSLITERATION] = show }
    }
}
