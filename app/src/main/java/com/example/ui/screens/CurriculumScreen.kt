package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.TtsState
import com.example.data.db.LessonEntity
import com.example.data.model.CurriculumLevels
import com.example.data.model.ExplanationLanguage
import com.example.data.model.UserPreferences
import com.example.ui.components.AnimatedMascotAvatar
import com.example.ui.components.HindiAudioButton
import com.example.ui.components.KidChunkyCard
import com.example.ui.theme.SuccessGreen

@Composable
fun CurriculumScreen(
    initialLevel: Int,
    lessons: List<LessonEntity>,
    preferences: UserPreferences,
    ttsState: TtsState,
    onSpeak: (String, String) -> Unit,
    onOpenLesson: (Long) -> Unit
) {
    val isTamil = preferences.explanationLanguage == ExplanationLanguage.TAMIL
    var selectedLevel by remember(initialLevel) { mutableIntStateOf(initialLevel) }
    val visibleLessons = remember(lessons, selectedLevel) {
        if (selectedLevel == 0) lessons else lessons.filter { it.levelNumber == selectedLevel }
    }
    val primary = MaterialTheme.colorScheme.primary

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Friendly Kid Header with Riya & Aarav
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                AnimatedMascotAvatar(
                    drawableRes = R.drawable.img_mascot_kids_1797448376367,
                    contentDescription = "Riya and Aarav",
                    size = 64.dp,
                    ringColor = primary,
                    onTap = { onSpeak("चलो नया पाठ सीखते हैं!", "curr_mascot") }
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isTamil) "பாடம் தேர்ந்தெடு" else "Pick a Lesson",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = if (isTamil) "ஒலியுடன் கற்க எந்தப் பாடத்தையும் தொடு" else "Tap any card to start learning with audio",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Uniform Level Pill Switcher
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    LevelPillButton(
                        label = "All",
                        selected = selectedLevel == 0,
                        onClick = { selectedLevel = 0 },
                        modifier = Modifier.testTag("curriculum_filter_all")
                    )
                }
                items(CurriculumLevels.all, key = { it.levelNumber }) { lvl ->
                    LevelPillButton(
                        label = "L${lvl.levelNumber} ${lvl.badgeHindi}",
                        selected = selectedLevel == lvl.levelNumber,
                        onClick = { selectedLevel = lvl.levelNumber },
                        modifier = Modifier.testTag("curriculum_filter_${lvl.levelNumber}")
                    )
                }
            }
        }

        items(visibleLessons, key = { it.id }) { lesson ->
            KidChunkyCard(
                onClick = { onOpenLesson(lesson.id) },
                modifier = Modifier.testTag("curriculum_lesson_${lesson.id}")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(if (lesson.isCompleted) SuccessGreen else primary),
                        contentAlignment = Alignment.Center
                    ) {
                        if (lesson.isCompleted) {
                            Icon(Icons.Filled.Star, contentDescription = "Done", tint = Color.White, modifier = Modifier.size(26.dp))
                        } else {
                            Text(
                                text = "${lesson.levelNumber}.${lesson.chapterOrder}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }

                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = lesson.titleHindi,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isTamil) lesson.titleTamil else lesson.titleEnglish,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    HindiAudioButton(
                        textToSpeak = lesson.titleHindi,
                        utteranceId = "lesson_title_${lesson.id}",
                        ttsState = ttsState,
                        onSpeak = { onSpeak(lesson.titleHindi, "lesson_title_${lesson.id}") }
                    )
                }
            }
        }
    }
}

@Composable
private fun LevelPillButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
        modifier = modifier
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 15.dp, vertical = 9.dp)
        )
    }
}
