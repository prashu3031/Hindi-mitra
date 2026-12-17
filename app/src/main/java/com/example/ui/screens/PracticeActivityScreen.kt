package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.RecorderState
import com.example.audio.TtsState
import com.example.data.db.QuizQuestionEntity
import com.example.data.db.VocabItemEntity
import com.example.data.model.PracticeMode
import com.example.data.model.UserPreferences
import com.example.ui.components.AnimatedMascotAvatar
import com.example.ui.components.ConfettiCelebrationOverlay
import com.example.ui.components.HindiAudioButton
import com.example.ui.components.KidBigButton
import com.example.ui.components.KidChunkyCard
import com.example.ui.components.LocalizedText
import com.example.ui.components.PronunciationStudioCard
import com.example.ui.components.TrilingualMeaningBlock
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.ErrorCrimsonContainer
import com.example.ui.theme.LocalHindiMitraStyle
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeActivityScreen(
    mode: PracticeMode,
    levelFilter: Int,
    lessonFilterId: Long,
    allVocab: List<VocabItemEntity>,
    allQuizzes: List<QuizQuestionEntity>,
    preferences: UserPreferences,
    ttsState: TtsState,
    recorderState: RecorderState,
    onBack: () -> Unit,
    onSpeak: (String, String) -> Unit,
    onSpeakSlow: (String, String) -> Unit,
    onMarkVocabLearned: (Long, Boolean) -> Unit,
    onRecordQuizOutcome: (Boolean, String, Boolean) -> Unit,
    onStartRecording: () -> Unit,
    onStopRecording: () -> Unit,
    onPlayRecording: () -> Unit,
    onStopPlayback: () -> Unit
) {
    var confettiTrigger by remember { mutableIntStateOf(0) }

    val filteredVocab = remember(allVocab, levelFilter, lessonFilterId) {
        val base = when {
            lessonFilterId > 0L -> allVocab.filter { it.lessonId == lessonFilterId }
            levelFilter > 0 -> allVocab.filter { it.levelNumber == levelFilter }
            else -> allVocab
        }
        if (base.size >= 4) base else allVocab
    }

    val appStyle = LocalHindiMitraStyle.current
    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = appStyle.barContainer),
                    title = {
                        Column {
                            Text(mode.titleEnglish, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(mode.titleTamil, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("practice_back_btn")) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                        }
                    }
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                when (mode) {
                    PracticeMode.FLASHCARDS -> FlashcardsRunner(
                        items = filteredVocab.take(15),
                        preferences = preferences,
                        ttsState = ttsState,
                        onSpeak = onSpeak,
                        onSpeakSlow = onSpeakSlow,
                        onMarkLearned = { id, learned ->
                            if (learned) confettiTrigger++
                            onMarkVocabLearned(id, learned)
                        },
                        onFinish = onBack
                    )

                    PracticeMode.MATCH_HINDI_TAMIL -> MatchingRunner(
                        items = filteredVocab.shuffled().take(5),
                        matchWithTamil = true,
                        onSpeak = onSpeak,
                        onRecordOutcome = { ok ->
                            if (ok) confettiTrigger++
                            onRecordQuizOutcome(ok, "Hindi-Tamil Match", false)
                        },
                        onDone = onBack
                    )

                    PracticeMode.MATCH_HINDI_ENGLISH -> MatchingRunner(
                        items = filteredVocab.shuffled().take(5),
                        matchWithTamil = false,
                        onSpeak = onSpeak,
                        onRecordOutcome = { ok ->
                            if (ok) confettiTrigger++
                            onRecordQuizOutcome(ok, "Hindi-English Match", false)
                        },
                        onDone = onBack
                    )

                    PracticeMode.LISTEN_REPEAT -> ListenAndRepeatRunner(
                        items = filteredVocab.take(10),
                        preferences = preferences,
                        ttsState = ttsState,
                        recorderState = recorderState,
                        onSpeak = onSpeak,
                        onSpeakSlow = onSpeakSlow,
                        onStartRecording = onStartRecording,
                        onStopRecording = onStopRecording,
                        onPlayRecording = onPlayRecording,
                        onStopPlayback = onStopPlayback,
                        onFinish = onBack
                    )

                    PracticeMode.SENTENCE_ARRANGE -> {
                        val arrangeQuestions = remember(allQuizzes, levelFilter) {
                            val seeded = allQuizzes.filter { it.questionType == "SENTENCE_ARRANGE" }
                            val levelFiltered = if (levelFilter > 0) seeded.filter { it.levelNumber == levelFilter } else seeded
                            if (levelFiltered.isNotEmpty()) levelFiltered else seeded
                        }
                        SentenceArrangeRunner(
                            questions = arrangeQuestions,
                            preferences = preferences,
                            ttsState = ttsState,
                            onSpeak = onSpeak,
                            onOutcome = { ok ->
                                if (ok) confettiTrigger++
                                onRecordQuizOutcome(ok, "Sentence Builder", false)
                            },
                            onDone = onBack
                        )
                    }

                    else -> {
                        val questions = remember(allQuizzes, filteredVocab, mode, levelFilter, lessonFilterId) {
                            buildQuizSetForMode(mode, allQuizzes, filteredVocab, levelFilter, lessonFilterId)
                        }
                        StandardQuizRunner(
                            mode = mode,
                            questions = questions,
                            preferences = preferences,
                            ttsState = ttsState,
                            onSpeak = onSpeak,
                            onOutcome = { ok, topic ->
                                if (ok) confettiTrigger++
                                onRecordQuizOutcome(ok, topic, mode == PracticeMode.DAILY_CHALLENGE)
                            },
                            onDone = onBack
                        )
                    }
                }
            }
        }

        ConfettiCelebrationOverlay(triggerKey = confettiTrigger)
    }
}

private fun buildQuizSetForMode(
    mode: PracticeMode,
    allQuizzes: List<QuizQuestionEntity>,
    vocab: List<VocabItemEntity>,
    levelFilter: Int,
    lessonFilterId: Long
): List<QuizQuestionEntity> {
    val targetType = when (mode) {
        PracticeMode.FILL_BLANKS -> "FILL_BLANK"
        PracticeMode.LISTEN_IDENTIFY -> "LISTEN_IDENTIFY"
        PracticeMode.TRANSLATION -> "TRANSLATION"
        PracticeMode.GRAMMAR -> "GRAMMAR"
        PracticeMode.READING_COMP -> "READING_COMP"
        else -> null
    }

    val seeded = allQuizzes.filter { q ->
        val matchesType = targetType == null || q.questionType == targetType
        val matchesScope = when {
            lessonFilterId > 0L -> q.lessonId == lessonFilterId
            levelFilter > 0 -> q.levelNumber == levelFilter
            else -> true
        }
        matchesType && matchesScope
    }

    val generatedFromVocab = if (mode == PracticeMode.MULTIPLE_CHOICE || mode == PracticeMode.LISTEN_IDENTIFY || mode == PracticeMode.DAILY_CHALLENGE || seeded.size < 4) {
        vocab.shuffled().take(8).mapNotNull { item ->
            val distractors = vocab.filter { it.id != item.id }.shuffled().take(3)
            if (distractors.size < 3) return@mapNotNull null
            val correctOpt = "${item.tamil} / ${item.english}"
            val opts = (distractors.map { "${it.tamil} / ${it.english}" } + correctOpt).shuffled()
            QuizQuestionEntity(
                id = 10000L + item.id,
                lessonId = item.lessonId,
                levelNumber = item.levelNumber,
                questionType = if (mode == PracticeMode.LISTEN_IDENTIFY) "LISTEN_IDENTIFY" else "MCQ",
                promptHindi = item.hindi,
                promptTranslit = item.transliteration,
                promptTamil = if (mode == PracticeMode.LISTEN_IDENTIFY) "ஒலியைக் கேட்டு சரியான பொருளைத் தேர்க:" else "'${item.hindi}' என்பதன் பொருள் என்ன?",
                promptEnglish = if (mode == PracticeMode.LISTEN_IDENTIFY) "Listen carefully and pick the right meaning:" else "What is the meaning of '${item.hindi}'?",
                optionsPipe = opts.joinToString("|"),
                correctAnswer = correctOpt,
                explanationTamil = "${item.hindi} (${item.transliteration}) = ${item.tamil}. எ.கா: ${item.exampleHindi}",
                explanationEnglish = "${item.hindi} (${item.transliteration}) means ${item.english}. Example: ${item.exampleHindi}"
            )
        }
    } else emptyList()

    val combined = when (mode) {
        PracticeMode.DAILY_CHALLENGE -> (allQuizzes.shuffled().take(4) + generatedFromVocab.take(2)).shuffled().take(6)
        else -> (seeded + generatedFromVocab).distinctBy { it.promptHindi + it.correctAnswer }.take(8)
    }
    return combined.ifEmpty { allQuizzes.take(6) }
}

@Composable
private fun FlashcardsRunner(
    items: List<VocabItemEntity>,
    preferences: UserPreferences,
    ttsState: TtsState,
    onSpeak: (String, String) -> Unit,
    onSpeakSlow: (String, String) -> Unit,
    onMarkLearned: (Long, Boolean) -> Unit,
    onFinish: () -> Unit
) {
    if (items.isEmpty()) {
        Text("No flashcards available yet.")
        return
    }
    var index by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }
    var knownCount by remember { mutableIntStateOf(0) }

    if (index >= items.size) {
        PracticeCompleteCard(
            title = "Superstar! शाबाश!",
            scoreText = "You reviewed ${items.size} words and mastered $knownCount!",
            onRestart = {
                index = 0
                flipped = false
                knownCount = 0
            },
            onDone = onFinish
        )
        return
    }

    val current = items[index]
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        LinearProgressIndicator(
            progress = { (index + 1).toFloat() / items.size.toFloat() },
            modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp))
        )
        Text("Card ${index + 1} of ${items.size} • Tap card to flip!", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)

        KidChunkyCard(
            onClick = { flipped = !flipped },
            isTinted = flipped,
            cornerRadius = 26.dp,
            modifier = Modifier.testTag("flashcard_surface")
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().height(290.dp).padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                if (!flipped) {
                    Text(current.category, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = current.hindi,
                        style = MaterialTheme.typography.displaySmall,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.ExtraBold
                    )
                    if (preferences.showTransliteration) {
                        Spacer(Modifier.height(6.dp))
                        Text(current.transliteration, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    }
                    Spacer(Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        HindiAudioButton(
                            textToSpeak = current.hindi,
                            utteranceId = "fc_${current.id}",
                            ttsState = ttsState,
                            onSpeak = { onSpeak(current.hindi, "fc_${current.id}") },
                            isPrimary = true
                        )
                        OutlinedButton(onClick = { onSpeakSlow(current.hindi, "fc_slow_${current.id}") }) {
                            Text("Slow 0.5x")
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Filled.Flip, contentDescription = null, modifier = Modifier.size(16.dp))
                        Text("Tap to flip!", style = MaterialTheme.typography.labelSmall)
                    }
                } else {
                    TrilingualMeaningBlock(
                        hindi = current.hindi,
                        transliteration = current.transliteration,
                        tamil = current.tamil,
                        english = current.english,
                        language = preferences.explanationLanguage,
                        showTransliteration = preferences.showTransliteration
                    )
                    if (current.exampleHindi.isNotBlank()) {
                        Spacer(Modifier.height(12.dp))
                        Text(current.exampleHindi, style = MaterialTheme.typography.titleSmall, textAlign = TextAlign.Center)
                        LocalizedText(
                            english = current.exampleEnglish,
                            tamil = current.exampleTamil,
                            language = preferences.explanationLanguage,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(
                onClick = {
                    flipped = false
                    index++
                },
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.weight(1f).height(56.dp).testTag("flashcard_again_btn")
            ) {
                Text("Try Later", fontWeight = FontWeight.Bold)
            }
            KidBigButton(
                text = "I Know This!",
                icon = Icons.Filled.CheckCircle,
                containerColor = SuccessGreen,
                onClick = {
                    onMarkLearned(current.id, true)
                    knownCount++
                    flipped = false
                    index++
                },
                modifier = Modifier.weight(1.2f).testTag("flashcard_know_btn")
            )
        }
    }
}

@Composable
private fun MatchingRunner(
    items: List<VocabItemEntity>,
    matchWithTamil: Boolean,
    onSpeak: (String, String) -> Unit,
    onRecordOutcome: (Boolean) -> Unit,
    onDone: () -> Unit
) {
    val leftItems = remember(items) { items }
    val rightItems = remember(items) { items.shuffled() }
    var selectedLeftId by remember { mutableStateOf<Long?>(null) }
    val matchedIds = remember { mutableStateListOf<Long>() }
    var feedback by remember { mutableStateOf("Tap a Hindi word on the left, then tap its matching twin on the right!") }
    var isPositive by remember { mutableStateOf(true) }

    if (matchedIds.size == leftItems.size && leftItems.isNotEmpty()) {
        PracticeCompleteCard(
            title = "All Twins Matched! बहुत बढ़िया!",
            scoreText = "You matched all ${leftItems.size} Hindi words!",
            onRestart = {
                matchedIds.clear()
                selectedLeftId = null
                feedback = "Awesome! Let's play again!"
            },
            onDone = onDone
        )
        return
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = if (isPositive) MaterialTheme.colorScheme.primaryContainer else ErrorCrimsonContainer,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = feedback,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (isPositive) MaterialTheme.colorScheme.onPrimaryContainer else ErrorCrimson,
                modifier = Modifier.padding(14.dp)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Hindi (हिंदी)", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.ExtraBold)
                leftItems.forEach { item ->
                    val isMatched = item.id in matchedIds
                    val isSelected = selectedLeftId == item.id
                    KidChunkyCard(
                        onClick = {
                            if (!isMatched) {
                                selectedLeftId = item.id
                                onSpeak(item.hindi, "match_${item.id}")
                            }
                        },
                        isTinted = isSelected && !isMatched,
                        containerColor = if (isMatched) SuccessGreenContainer else null,
                        borderColor = when {
                            isMatched -> SuccessGreen
                            isSelected -> MaterialTheme.colorScheme.primary
                            else -> null
                        },
                        cornerRadius = 18.dp
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(item.hindi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
                            Text(item.transliteration, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    if (matchWithTamil) "Tamil (தமிழ்)" else "English",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.ExtraBold
                )
                rightItems.forEach { item ->
                    val isMatched = item.id in matchedIds
                    KidChunkyCard(
                        onClick = {
                            val leftId = selectedLeftId
                            if (!isMatched && leftId != null) {
                                if (leftId == item.id) {
                                    matchedIds.add(item.id)
                                    selectedLeftId = null
                                    isPositive = true
                                    feedback = "Yay! शाबाश! ${item.hindi} = ${if (matchWithTamil) item.tamil else item.english}"
                                    onRecordOutcome(true)
                                } else {
                                    isPositive = false
                                    feedback = "Oops! Try another one — tap the Hindi word to listen again!"
                                    onRecordOutcome(false)
                                }
                            }
                        },
                        containerColor = if (isMatched) SuccessGreenContainer else MaterialTheme.colorScheme.surface,
                        lipColor = if (isMatched) SuccessGreen.copy(alpha = 0.4f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
                        cornerRadius = 18.dp
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = if (matchWithTamil) item.tamil else item.english,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SentenceArrangeRunner(
    questions: List<QuizQuestionEntity>,
    preferences: UserPreferences,
    ttsState: TtsState,
    onSpeak: (String, String) -> Unit,
    onOutcome: (Boolean) -> Unit,
    onDone: () -> Unit
) {
    if (questions.isEmpty()) {
        Text("No sentence puzzles available.")
        return
    }
    var index by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }

    if (index >= questions.size) {
        PracticeCompleteCard(
            title = "Puzzle Master!",
            scoreText = "You built $score of ${questions.size} Hindi sentences!",
            onRestart = {
                index = 0
                score = 0
            },
            onDone = onDone
        )
        return
    }

    val q = questions[index]
    key(q.id, index) {
        val tokens = remember(q) { q.optionsPipe.split("|").map { it.trim() }.filter { it.isNotEmpty() }.shuffled() }
        val chosenIndices = remember(q) { mutableStateListOf<Int>() }
        var checked by remember { mutableStateOf(false) }
        var wasCorrect by remember { mutableStateOf(false) }

        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            LinearProgressIndicator(
                progress = { (index + 1).toFloat() / questions.size.toFloat() },
                modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp))
            )

            KidChunkyCard(isTinted = true) {
                Column(modifier = Modifier.padding(16.dp)) {
                    LocalizedText(
                        english = q.promptEnglish,
                        tamil = q.promptTamil,
                        language = preferences.explanationLanguage,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Tap words below in order:", style = MaterialTheme.typography.labelSmall)
                    if (chosenIndices.isEmpty()) {
                        Text("Build your Hindi sentence here...", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    } else {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            chosenIndices.forEach { tokenIdx ->
                                SuggestionChip(
                                    onClick = { if (!checked) chosenIndices.remove(tokenIdx) },
                                    label = { Text(tokens[tokenIdx], style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
                                )
                            }
                        }
                    }
                }
            }

            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                tokens.forEachIndexed { i, word ->
                    val alreadyUsed = i in chosenIndices
                    FilledTonalButton(
                        onClick = {
                            if (!checked && !alreadyUsed) {
                                chosenIndices.add(i)
                                onSpeak(word, "arr_word_$i")
                            }
                        },
                        enabled = !alreadyUsed && !checked,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(word, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                }
            }

            if (!checked) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(onClick = { chosenIndices.clear() }, modifier = Modifier.weight(1f).height(52.dp)) { Text("Clear") }
                    Button(
                        onClick = {
                            val built = chosenIndices.joinToString(" ") { tokens[it] }.trim()
                            wasCorrect = built == q.correctAnswer.trim()
                            if (wasCorrect) score++
                            checked = true
                            onOutcome(wasCorrect)
                            onSpeak(q.correctAnswer, "arr_ans_${q.id}")
                        },
                        enabled = chosenIndices.size == tokens.size,
                        modifier = Modifier.weight(1.3f).height(52.dp).testTag("arrange_check_btn")
                    ) { Text("Check!") }
                }
            } else {
                AnswerFeedbackCard(
                    isCorrect = wasCorrect,
                    correctHindi = q.correctAnswer,
                    explanationEnglish = q.explanationEnglish,
                    explanationTamil = q.explanationTamil,
                    preferences = preferences,
                    ttsState = ttsState,
                    onSpeakCorrect = { onSpeak(q.correctAnswer, "arr_fb_${q.id}") },
                    onNext = { index++ },
                    isLast = index == questions.lastIndex
                )
            }
        }
    }
}

@Composable
private fun ListenAndRepeatRunner(
    items: List<VocabItemEntity>,
    preferences: UserPreferences,
    ttsState: TtsState,
    recorderState: RecorderState,
    onSpeak: (String, String) -> Unit,
    onSpeakSlow: (String, String) -> Unit,
    onStartRecording: () -> Unit,
    onStopRecording: () -> Unit,
    onPlayRecording: () -> Unit,
    onStopPlayback: () -> Unit,
    onFinish: () -> Unit
) {
    if (items.isEmpty()) return
    var idx by remember { mutableIntStateOf(0) }
    val item = items[idx]

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        LinearProgressIndicator(
            progress = { (idx + 1).toFloat() / items.size.toFloat() },
            modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp))
        )
        PronunciationStudioCard(
            targetHindi = item.hindi,
            targetTranslit = item.transliteration,
            ttsState = ttsState,
            recorderState = recorderState,
            onSpeakNormal = { onSpeak(item.hindi, "lr_norm_${item.id}") },
            onSpeakSlow = { onSpeakSlow(item.hindi, "lr_slow_${item.id}") },
            onStartRecording = onStartRecording,
            onStopRecording = onStopRecording,
            onPlayRecording = onPlayRecording,
            onStopPlayback = onStopPlayback
        )
        KidChunkyCard(isTinted = true) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                LocalizedText(
                    english = "Meaning: ${item.english}",
                    tamil = "பொருள்: ${item.tamil}",
                    language = preferences.explanationLanguage,
                    style = MaterialTheme.typography.titleSmall
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = { if (idx > 0) idx-- }, enabled = idx > 0, modifier = Modifier.weight(1f).height(52.dp)) { Text("Back") }
            KidBigButton(
                text = if (idx == items.lastIndex) "All Done!" else "Next Word",
                onClick = { if (idx < items.lastIndex) idx++ else onFinish() },
                modifier = Modifier.weight(1.2f)
            )
        }
    }
}

@Composable
private fun StandardQuizRunner(
    mode: PracticeMode,
    questions: List<QuizQuestionEntity>,
    preferences: UserPreferences,
    ttsState: TtsState,
    onSpeak: (String, String) -> Unit,
    onOutcome: (Boolean, String) -> Unit,
    onDone: () -> Unit
) {
    if (questions.isEmpty()) {
        Text("No questions available for this topic.")
        return
    }
    var index by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }

    if (index >= questions.size) {
        PracticeCompleteCard(
            title = if (score >= questions.size / 2) "Woohoo! बहुत बढ़िया!" else "Great Try! Keep Playing!",
            scoreText = "You scored $score out of ${questions.size} stars!",
            onRestart = {
                index = 0
                score = 0
            },
            onDone = onDone
        )
        return
    }

    val q = questions[index]
    key(q.id, index) {
        val options = remember(q) { q.optionsPipe.split("|").map { it.trim() }.filter { it.isNotEmpty() }.shuffled() }
        var selectedOption by remember { mutableStateOf<String?>(null) }
        val isAnswered = selectedOption != null
        val isCorrect = selectedOption == q.correctAnswer

        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            LinearProgressIndicator(
                progress = { (index + 1).toFloat() / questions.size.toFloat() },
                modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp))
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Question ${index + 1} of ${questions.size}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                Text("Stars: $score", style = MaterialTheme.typography.labelLarge, color = SuccessGreen, fontWeight = FontWeight.ExtraBold)
            }

            KidChunkyCard(isTinted = true) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (mode == PracticeMode.LISTEN_IDENTIFY || q.questionType == "LISTEN_IDENTIFY") {
                        KidBigButton(
                            text = "Tap to Listen!",
                            icon = Icons.AutoMirrored.Filled.VolumeUp,
                            onClick = { onSpeak(q.promptHindi, "listen_q_${q.id}") },
                            modifier = Modifier.testTag("listen_identify_play_btn")
                        )
                        if (isAnswered) {
                            Text(q.promptHindi, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
                        }
                    } else if (q.promptHindi.isNotBlank()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(q.promptHindi, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
                                if (preferences.showTransliteration && q.promptTranslit.isNotBlank()) {
                                    Text(q.promptTranslit, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                            HindiAudioButton(
                                textToSpeak = q.promptHindi,
                                utteranceId = "quiz_prompt_${q.id}",
                                ttsState = ttsState,
                                onSpeak = { onSpeak(q.promptHindi, "quiz_prompt_${q.id}") },
                                isPrimary = true
                            )
                        }
                    }

                    LocalizedText(
                        english = q.promptEnglish,
                        tamil = q.promptTamil,
                        language = preferences.explanationLanguage,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

            options.forEachIndexed { optIdx, option ->
                val isThisSelected = selectedOption == option
                val isThisCorrect = option == q.correctAnswer
                val bgColor = when {
                    !isAnswered -> MaterialTheme.colorScheme.surface
                    isThisCorrect -> SuccessGreenContainer
                    isThisSelected && !isThisCorrect -> ErrorCrimsonContainer
                    else -> MaterialTheme.colorScheme.surface
                }
                val lip = when {
                    !isAnswered -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                    isThisCorrect -> SuccessGreen
                    isThisSelected -> ErrorCrimson
                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                }
                KidChunkyCard(
                    onClick = {
                        if (!isAnswered) {
                            selectedOption = option
                            val right = option == q.correctAnswer
                            if (right) score++
                            onOutcome(right, mode.titleEnglish)
                        }
                    },
                    containerColor = bgColor,
                    lipColor = lip,
                    cornerRadius = 18.dp,
                    modifier = Modifier.testTag("quiz_option_$optIdx")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(option, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        if (isAnswered && isThisCorrect) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = "Correct", tint = SuccessGreen)
                        }
                    }
                }
            }

            if (isAnswered) {
                val audioToPlay = if (q.correctAnswer.any { it in '\u0900'..'\u097F' }) q.correctAnswer else q.promptHindi
                AnswerFeedbackCard(
                    isCorrect = isCorrect,
                    correctHindi = audioToPlay,
                    explanationEnglish = q.explanationEnglish,
                    explanationTamil = q.explanationTamil,
                    preferences = preferences,
                    ttsState = ttsState,
                    onSpeakCorrect = { onSpeak(audioToPlay, "quiz_fb_${q.id}") },
                    onNext = { index++ },
                    isLast = index == questions.lastIndex
                )
            }
        }
    }
}

@Composable
private fun AnswerFeedbackCard(
    isCorrect: Boolean,
    correctHindi: String,
    explanationEnglish: String,
    explanationTamil: String,
    preferences: UserPreferences,
    ttsState: TtsState,
    onSpeakCorrect: () -> Unit,
    onNext: () -> Unit,
    isLast: Boolean
) {
    AnimatedVisibility(visible = true, enter = scaleIn()) {
        KidChunkyCard(
            isTinted = !isCorrect,
            containerColor = if (isCorrect) SuccessGreenContainer else null,
            borderColor = if (isCorrect) SuccessGreen else MaterialTheme.colorScheme.primary,
            modifier = Modifier.testTag("quiz_feedback_card")
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(
                            imageVector = if (isCorrect) Icons.Filled.CheckCircle else Icons.Filled.ThumbUp,
                            contentDescription = null,
                            tint = if (isCorrect) SuccessGreen else MaterialTheme.colorScheme.primary
                        )
                        val isTamil = preferences.explanationLanguage == com.example.data.model.ExplanationLanguage.TAMIL
                        Text(
                            text = when {
                                isCorrect && isTamil -> "மிகச் சரி! शाबाश!"
                                isCorrect -> "Great job! शाबाश!"
                                isTamil -> "நல்ல முயற்சி! கற்றுக்கொள்வோம்:"
                                else -> "Nice try! Let's learn it:"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    HindiAudioButton(
                        textToSpeak = correctHindi,
                        utteranceId = "fb_audio_${correctHindi.hashCode()}",
                        ttsState = ttsState,
                        onSpeak = onSpeakCorrect
                    )
                }

                LocalizedText(
                    english = explanationEnglish,
                    tamil = explanationTamil,
                    language = preferences.explanationLanguage,
                    style = MaterialTheme.typography.bodyMedium
                )

                KidBigButton(
                    text = if (isLast) "See My Stars!" else "Next Question!",
                    containerColor = if (isCorrect) SuccessGreen else MaterialTheme.colorScheme.primary,
                    onClick = onNext,
                    modifier = Modifier.testTag("quiz_next_btn")
                )
            }
        }
    }
}

@Composable
private fun PracticeCompleteCard(
    title: String,
    scoreText: String,
    onRestart: () -> Unit,
    onDone: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        KidChunkyCard(
            isTinted = true,
            cornerRadius = 28.dp
        ) {
            Column(
                modifier = Modifier.padding(26.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                AnimatedMascotAvatar(
                    drawableRes = R.drawable.img_mascot_kids_1797448376367,
                    contentDescription = "Riya and Aarav celebrating!",
                    size = 128.dp,
                    ringColor = MaterialTheme.colorScheme.primary
                )
                Text(title, style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center, fontWeight = FontWeight.ExtraBold)
                Text(scoreText, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(onClick = onRestart, shape = RoundedCornerShape(16.dp), modifier = Modifier.weight(1f).height(52.dp)) {
                        Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Play Again")
                    }
                    KidBigButton(text = "Done!", onClick = onDone, containerColor = SuccessGreen, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
