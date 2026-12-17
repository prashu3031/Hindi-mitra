package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.SortByAlpha
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Translate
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.PracticeMode
import com.example.data.model.UserPreferences
import com.example.ui.components.InteractiveMascotBanner
import com.example.ui.components.KidChunkyCard

@Composable
fun PracticeHubScreen(
    preferences: UserPreferences,
    onSpeakCheer: (String) -> Unit,
    onStartActivity: (PracticeMode, Int) -> Unit
) {
    val isTamil = preferences.explanationLanguage == com.example.data.model.ExplanationLanguage.TAMIL
    var selectedLevel by remember { mutableIntStateOf(0) }
    val pairs = remember { PracticeMode.entries.chunked(2) }
    val primary = MaterialTheme.colorScheme.primary

    val peacockCheers = remember {
        listOf(
            Triple("आओ मज़ेदार खेल खेलें!", "வா, வேடிக்கையான விளையாட்டு விளையாடுவோம்!", "Let's play fun Hindi games!"),
            Triple("हर खेल में सितारे जीतो!", "ஒவ்வொரு விளையாட்டிலும் நட்சத்திரங்கள் வெல்லு!", "Win stars in every game!"),
            Triple("बहुत बढ़िया! तुम चैंपियन हो!", "மிக நன்று! நீ ஒரு சாம்பியன்!", "Awesome! You are a Hindi champion!")
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Mitu Peacock & Tota Parrot Interactive Buddy
        item {
            InteractiveMascotBanner(
                mascotRes = R.drawable.img_mascot_peacock_1797448374607,
                mascotName = if (isTamil) "மிட்டு & தோத்தா" else "Mitu & Tota",
                cheers = peacockCheers,
                language = preferences.explanationLanguage,
                onSpeakHindi = onSpeakCheer
            )
        }

        // Uniform Level Pills
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    Surface(
                        onClick = { selectedLevel = 0 },
                        shape = RoundedCornerShape(16.dp),
                        color = if (selectedLevel == 0) primary else MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = if (isTamil) "அனைத்து நிலைகள்" else "All Levels",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = if (selectedLevel == 0) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                        )
                    }
                }
                for (lvl in 1..6) {
                    item {
                        Surface(
                            onClick = { selectedLevel = lvl },
                            shape = RoundedCornerShape(16.dp),
                            color = if (selectedLevel == lvl) primary else MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = "L$lvl",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (selectedLevel == lvl) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                            )
                        }
                    }
                }
            }
        }

        // Uniform 2-Column Games Grid — single active support language only
        items(pairs) { rowModes ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowModes.forEach { mode ->
                    KidChunkyCard(
                        onClick = { onStartActivity(mode, selectedLevel) },
                        cornerRadius = 20.dp,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("practice_mode_${mode.name.lowercase()}")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(52.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = iconForPracticeMode(mode),
                                        contentDescription = if (isTamil) mode.titleTamil else mode.titleEnglish,
                                        tint = primary,
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                            }
                            Text(
                                text = if (isTamil) mode.titleTamil else shortKidGameTitle(mode),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                if (rowModes.size == 1) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }
        item { Spacer(Modifier.height(6.dp)) }
    }
}

private fun shortKidGameTitle(mode: PracticeMode): String = when (mode) {
    PracticeMode.FLASHCARDS -> "Word Cards"
    PracticeMode.MULTIPLE_CHOICE -> "Quiz Fun"
    PracticeMode.MATCH_HINDI_TAMIL -> "Tamil Match"
    PracticeMode.MATCH_HINDI_ENGLISH -> "English Match"
    PracticeMode.FILL_BLANKS -> "Fill Blanks"
    PracticeMode.SENTENCE_ARRANGE -> "Word Puzzle"
    PracticeMode.LISTEN_IDENTIFY -> "Listen Game"
    PracticeMode.TRANSLATION -> "Translate"
    PracticeMode.GRAMMAR -> "Grammar Fun"
    PracticeMode.READING_COMP -> "Story Quiz"
    PracticeMode.LISTEN_REPEAT -> "Speak Studio"
    PracticeMode.DAILY_CHALLENGE -> "Daily Quest"
}

private fun iconForPracticeMode(mode: PracticeMode): ImageVector = when (mode) {
    PracticeMode.FLASHCARDS -> Icons.Filled.Style
    PracticeMode.MULTIPLE_CHOICE -> Icons.Filled.Quiz
    PracticeMode.MATCH_HINDI_TAMIL -> Icons.Filled.CompareArrows
    PracticeMode.MATCH_HINDI_ENGLISH -> Icons.Filled.CompareArrows
    PracticeMode.FILL_BLANKS -> Icons.Filled.EditNote
    PracticeMode.SENTENCE_ARRANGE -> Icons.Filled.SortByAlpha
    PracticeMode.LISTEN_IDENTIFY -> Icons.Filled.Headphones
    PracticeMode.TRANSLATION -> Icons.Filled.Translate
    PracticeMode.GRAMMAR -> Icons.Filled.Psychology
    PracticeMode.READING_COMP -> Icons.Filled.MenuBook
    PracticeMode.LISTEN_REPEAT -> Icons.Filled.Mic
    PracticeMode.DAILY_CHALLENGE -> Icons.Filled.LocalFireDepartment
}
