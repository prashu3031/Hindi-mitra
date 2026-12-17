package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ViewList
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.ViewCarousel
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.RecorderState
import com.example.audio.TtsState
import com.example.data.db.LessonEntity
import com.example.data.db.VocabItemEntity
import com.example.data.model.ExplanationLanguage
import com.example.data.model.PracticeMode
import com.example.data.model.UserPreferences
import com.example.ui.components.AnimatedMascotAvatar
import com.example.ui.components.AudioControlBar
import com.example.ui.components.ConfettiCelebrationOverlay
import com.example.ui.components.HindiAudioButton
import com.example.ui.components.KidBigButton
import com.example.ui.components.KidChunkyCard
import com.example.ui.components.LocalizedText
import com.example.ui.components.PronunciationStudioCard
import com.example.ui.components.TrilingualMeaningBlock
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.LocalFontScale
import com.example.ui.theme.LocalHindiMitraStyle
import com.example.ui.theme.StarGold
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun LessonDetailScreen(
    lesson: LessonEntity?,
    vocabItems: List<VocabItemEntity>,
    preferences: UserPreferences,
    ttsState: TtsState,
    recorderState: RecorderState,
    onBack: () -> Unit,
    onMarkStudied: (Long) -> Unit,
    onToggleCompleted: (Long, Boolean) -> Unit,
    onToggleFavorite: (Long, Boolean) -> Unit,
    onToggleLearned: (Long, Boolean) -> Unit,
    onSpeak: (String, String, String) -> Unit,
    onSpeakSlow: (String, String) -> Unit,
    onPlayAll: (List<Pair<String, String>>) -> Unit,
    onPauseAudio: () -> Unit,
    onResumeAudio: () -> Unit,
    onStopAudio: () -> Unit,
    onRepeatLast: () -> Unit,
    onToggleRepeatMode: () -> Unit,
    onToggleSpeed: () -> Unit,
    onStartRecording: () -> Unit,
    onStopRecording: () -> Unit,
    onPlayRecording: () -> Unit,
    onStopPlayback: () -> Unit,
    onLaunchPractice: (PracticeMode, Long) -> Unit
) {
    if (lesson == null) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Lesson") },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                        }
                    }
                )
            }
        ) { padding ->
            Column(modifier = Modifier.padding(padding).padding(24.dp)) { Text("Lesson not found.") }
        }
        return
    }

    LaunchedEffect(lesson.id) { onMarkStudied(lesson.id) }

    val isTamil = preferences.explanationLanguage == ExplanationLanguage.TAMIL
    var selectedTab by remember { mutableIntStateOf(0) } // 0=Cards/Learn, 1=Tips, 2=Speak
    var cardMode by remember { mutableStateOf(true) } // Default to super clean Kid Card-by-Card view!
    var currentIndex by remember { mutableIntStateOf(0) }
    var confettiCount by remember { mutableIntStateOf(0) }
    val accent = MaterialTheme.colorScheme.primary
    val appStyle = LocalHindiMitraStyle.current
    val fontScale = LocalFontScale.current

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = appStyle.barContainer),
                    title = {
                        Column {
                            Text(lesson.titleHindi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 1)
                            Text(
                                text = if (isTamil) lesson.titleTamil else lesson.titleEnglish,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = {
                            onStopAudio()
                            onBack()
                        }, modifier = Modifier.testTag("lesson_back_btn")) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                        }
                    },
                    actions = {
                        if (selectedTab == 0) {
                            IconButton(onClick = { cardMode = !cardMode }) {
                                Icon(
                                    imageVector = if (cardMode) Icons.AutoMirrored.Filled.ViewList else Icons.Filled.ViewCarousel,
                                    contentDescription = if (cardMode) "Switch to List View" else "Switch to Big Card View"
                                )
                            }
                        }
                        IconButton(
                            onClick = {
                                val next = !lesson.isCompleted
                                if (next) confettiCount++
                                onToggleCompleted(lesson.id, next)
                            },
                            modifier = Modifier.testTag("lesson_complete_icon_btn")
                        ) {
                            Icon(
                                imageVector = if (lesson.isCompleted) Icons.Filled.Star else Icons.Outlined.CheckCircle,
                                contentDescription = "Mark Complete",
                                tint = if (lesson.isCompleted) StarGold else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                PrimaryTabRow(selectedTabIndex = selectedTab, containerColor = appStyle.barContainer) {
                    Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Learn") })
                    Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Tips") })
                    Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("Speak") })
                }

                when (selectedTab) {
                    0 -> {
                        if (cardMode && vocabItems.isNotEmpty()) {
                            // BIG, JOYFUL ONE-WORD-AT-A-TIME KID MODE!
                            val safeIndex = currentIndex.coerceIn(0, vocabItems.lastIndex)
                            val item = vocabItems[safeIndex]

                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState())
                                    .padding(horizontal = 18.dp, vertical = 14.dp),
                                verticalArrangement = Arrangement.spacedBy(14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                // Progress bar + Gaju Buddy
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    AnimatedMascotAvatar(
                                        drawableRes = R.drawable.img_mascot_elephant_1797448375604,
                                        contentDescription = "Gaju cheering",
                                        size = 48.dp,
                                        ringColor = accent,
                                        onTap = { onSpeak(item.hindi, "gaju_word_${item.id}", item.audioUri) }
                                    )
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(
                                            text = "Card ${safeIndex + 1} of ${vocabItems.size}",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = accent,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        LinearProgressIndicator(
                                            progress = { (safeIndex + 1).toFloat() / vocabItems.size.toFloat() },
                                            color = accent,
                                            trackColor = accent.copy(alpha = 0.16f),
                                            modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp))
                                        )
                                    }
                                    IconButton(onClick = { onToggleFavorite(item.id, !item.isFavorite) }) {
                                        Icon(
                                            imageVector = if (item.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                            contentDescription = stringResource(R.string.cd_favorite),
                                            tint = if (item.isFavorite) ErrorCrimson else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                // GIANT HERO WORD CARD
                                AnimatedContent(targetState = item, label = "word_card_anim") { current ->
                                    KidChunkyCard(
                                        onClick = { onSpeak(current.hindi, "hero_word_${current.id}", current.audioUri) },
                                        cornerRadius = 26.dp,
                                        modifier = Modifier.testTag("vocab_card_${current.id}")
                                    ) {
                                        Column(
                                            modifier = Modifier.fillMaxWidth().padding(22.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(12.dp)
                                        ) {
                                            Text(
                                                text = current.hindi,
                                                fontSize = (42f * fontScale).sp,
                                                lineHeight = (54f * fontScale).sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = accent,
                                                textAlign = TextAlign.Center
                                            )
                                            if (preferences.showTransliteration && current.transliteration.isNotBlank()) {
                                                Surface(
                                                    shape = RoundedCornerShape(12.dp),
                                                    color = accent.copy(alpha = 0.12f)
                                                ) {
                                                    Text(
                                                        text = current.transliteration,
                                                        style = MaterialTheme.typography.titleMedium,
                                                        fontStyle = FontStyle.Italic,
                                                        color = accent,
                                                        fontWeight = FontWeight.Bold,
                                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                                                    )
                                                }
                                            }

                                            // Single active support language meaning
                                            val activeMeaning = if (isTamil) current.tamil else current.english
                                            if (activeMeaning.isNotBlank()) {
                                                Text(
                                                    text = activeMeaning,
                                                    style = MaterialTheme.typography.titleLarge,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSurface,
                                                    textAlign = TextAlign.Center
                                                )
                                            }

                                            // Big Listen & Slow Buttons
                                            Row(
                                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                KidBigButton(
                                                    text = "Listen",
                                                    icon = Icons.AutoMirrored.Filled.VolumeUp,
                                                    onClick = { onSpeak(current.hindi, "hero_word_${current.id}", current.audioUri) },
                                                    modifier = Modifier.weight(1.3f)
                                                )
                                                KidBigButton(
                                                    text = "Slow",
                                                    icon = Icons.Filled.Speed,
                                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                                    onClick = { onSpeakSlow(current.hindi, "hero_slow_${current.id}") },
                                                    modifier = Modifier.weight(1f)
                                                )
                                            }
                                        }
                                    }
                                }

                                // Example Sentence Bubble
                                if (item.exampleHindi.isNotBlank()) {
                                    KidChunkyCard(
                                        onClick = { onSpeak(item.exampleHindi, "ex_${item.id}", "") },
                                        isTinted = true
                                    ) {
                                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                                    Text(
                                                        text = if (isTamil) "வாக்கியத்தில் பயன்பாடு" else "USE IN A SENTENCE",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = accent,
                                                        fontWeight = FontWeight.ExtraBold
                                                    )
                                                    Text(item.exampleHindi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                                    LocalizedText(
                                                        english = item.exampleEnglish,
                                                        tamil = item.exampleTamil,
                                                        language = preferences.explanationLanguage,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                                HindiAudioButton(
                                                    textToSpeak = item.exampleHindi,
                                                    utteranceId = "ex_${item.id}",
                                                    ttsState = ttsState,
                                                    onSpeak = { onSpeak(item.exampleHindi, "ex_${item.id}", "") },
                                                    isPrimary = true
                                                )
                                            }
                                            if (item.wordBreakdown.isNotBlank()) {
                                                FlowRow(
                                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                                ) {
                                                    item.wordBreakdown.split("|").map { it.trim() }.filter { it.isNotEmpty() }.forEach { tok ->
                                                        Surface(
                                                            shape = RoundedCornerShape(10.dp),
                                                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                                                        ) {
                                                            Text(
                                                                text = tok,
                                                                style = MaterialTheme.typography.labelSmall,
                                                                color = MaterialTheme.colorScheme.onSurface,
                                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                                            )
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                // Giant Back / Next Navigation
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = { if (safeIndex > 0) currentIndex = safeIndex - 1 },
                                        enabled = safeIndex > 0,
                                        shape = RoundedCornerShape(18.dp),
                                        modifier = Modifier.weight(1f).height(54.dp)
                                    ) {
                                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                                        Spacer(Modifier.width(6.dp))
                                        Text("Back", fontWeight = FontWeight.Bold)
                                    }

                                    if (safeIndex < vocabItems.lastIndex) {
                                        KidBigButton(
                                            text = "Next Word",
                                            icon = Icons.AutoMirrored.Filled.ArrowForward,
                                            containerColor = MaterialTheme.colorScheme.primary,
                                            onClick = {
                                                onToggleLearned(item.id, true)
                                                currentIndex = safeIndex + 1
                                            },
                                            modifier = Modifier.weight(1.3f)
                                        )
                                    } else {
                                        KidBigButton(
                                            text = "Finish Lesson!",
                                            icon = Icons.Filled.Star,
                                            containerColor = SuccessGreen,
                                            onClick = {
                                                onToggleLearned(item.id, true)
                                                onToggleCompleted(lesson.id, true)
                                                confettiCount++
                                            },
                                            modifier = Modifier.weight(1.3f).testTag("lesson_mark_done_btn")
                                        )
                                    }
                                }

                                // Fun Game Launchers
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    FilledTonalButton(
                                        onClick = { onLaunchPractice(PracticeMode.FLASHCARDS, lesson.id) },
                                        shape = RoundedCornerShape(16.dp),
                                        modifier = Modifier.weight(1f).height(48.dp).testTag("lesson_flashcards_btn")
                                    ) {
                                        Icon(Icons.Filled.Style, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Word Cards")
                                    }
                                    Button(
                                        onClick = { onLaunchPractice(PracticeMode.MULTIPLE_CHOICE, lesson.id) },
                                        shape = RoundedCornerShape(16.dp),
                                        modifier = Modifier.weight(1f).height(48.dp).testTag("lesson_quiz_btn")
                                    ) {
                                        Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Play Quiz")
                                    }
                                }
                            }
                        } else {
                            // Full List + Play All Mode
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                item {
                                    AudioControlBar(
                                        ttsState = ttsState,
                                        onPlayAll = {
                                            onPlayAll(vocabItems.map { "lesson_item_${it.id}" to "${it.hindi}. ${it.exampleHindi}" })
                                        },
                                        playAllLabel = "Play All Lesson",
                                        onPause = onPauseAudio,
                                        onResume = onResumeAudio,
                                        onStop = onStopAudio,
                                        onRepeatLast = onRepeatLast,
                                        onToggleRepeatMode = onToggleRepeatMode,
                                        onToggleSpeed = onToggleSpeed
                                    )
                                }
                                itemsIndexed(vocabItems, key = { _, it -> it.id }) { idx, item ->
                                    val isHighlighted = ttsState.isSpeaking && (
                                        ttsState.currentUtteranceId == "lesson_item_${item.id}" || ttsState.currentQueueIndex == idx
                                        )
                                    KidChunkyCard(
                                        onClick = { onSpeak(item.hindi, "word_${item.id}", item.audioUri) },
                                        isTinted = isHighlighted
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            TrilingualMeaningBlock(
                                                hindi = item.hindi,
                                                transliteration = item.transliteration,
                                                tamil = item.tamil,
                                                english = item.english,
                                                language = preferences.explanationLanguage,
                                                showTransliteration = preferences.showTransliteration,
                                                largeHindi = false,
                                                modifier = Modifier.weight(1f)
                                            )
                                            HindiAudioButton(
                                                textToSpeak = item.hindi,
                                                utteranceId = "word_${item.id}",
                                                ttsState = ttsState,
                                                onSpeak = { onSpeak(item.hindi, "word_${item.id}", item.audioUri) },
                                                isPrimary = true
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    1 -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            item {
                                KidChunkyCard(isTinted = true) {
                                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = accent)
                                            Text(
                                                text = if (isTamil) "எளிய குறிப்பு" else "Easy Tip",
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                        }
                                        LocalizedText(
                                            english = lesson.grammarNoteEnglish,
                                            tamil = lesson.grammarNoteTamil,
                                            language = preferences.explanationLanguage,
                                            style = MaterialTheme.typography.bodyLarge
                                        )
                                    }
                                }
                            }
                        }
                    }

                    2 -> {
                        val safeIdx = currentIndex.coerceIn(0, vocabItems.lastIndex.coerceAtLeast(0))
                        val currentItem = vocabItems.getOrNull(safeIdx)
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            if (currentItem != null) {
                                item {
                                    PronunciationStudioCard(
                                        targetHindi = currentItem.hindi,
                                        targetTranslit = currentItem.transliteration,
                                        ttsState = ttsState,
                                        recorderState = recorderState,
                                        onSpeakNormal = { onSpeak(currentItem.hindi, "studio_norm_${currentItem.id}", currentItem.audioUri) },
                                        onSpeakSlow = { onSpeakSlow(currentItem.hindi, "studio_slow_${currentItem.id}") },
                                        onStartRecording = onStartRecording,
                                        onStopRecording = onStopRecording,
                                        onPlayRecording = onPlayRecording,
                                        onStopPlayback = onStopPlayback
                                    )
                                }
                                item {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                        OutlinedButton(
                                            onClick = { if (safeIdx > 0) currentIndex = safeIdx - 1 },
                                            enabled = safeIdx > 0,
                                            modifier = Modifier.weight(1f).height(50.dp)
                                        ) { Text("Previous") }
                                        Button(
                                            onClick = { if (safeIdx < vocabItems.lastIndex) currentIndex = safeIdx + 1 },
                                            enabled = safeIdx < vocabItems.lastIndex,
                                            modifier = Modifier.weight(1f).height(50.dp)
                                        ) { Text("Next Word") }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        ConfettiCelebrationOverlay(triggerKey = confettiCount)
    }
}
