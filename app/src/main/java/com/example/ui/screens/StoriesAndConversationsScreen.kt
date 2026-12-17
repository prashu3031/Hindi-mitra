package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.TtsState
import com.example.data.db.ConversationEntity
import com.example.data.db.StoryEntity
import com.example.data.db.VocabItemEntity
import com.example.data.model.UserPreferences
import com.example.data.model.WordGloss
import com.example.data.seed.JsonContentHelper
import com.example.ui.components.AudioControlBar
import com.example.ui.components.ConfettiCelebrationOverlay
import com.example.ui.components.HindiAudioButton
import com.example.ui.components.InteractiveMascotBanner
import com.example.ui.components.KidBigButton
import com.example.ui.components.KidChunkyCard
import com.example.ui.components.LocalizedText
import com.example.ui.components.TrilingualMeaningBlock
import com.example.ui.theme.LocalHindiMitraStyle
import com.example.ui.theme.StarGold
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoriesAndConversationsScreen(
    conversations: List<ConversationEntity>,
    stories: List<StoryEntity>,
    allVocab: List<VocabItemEntity>,
    preferences: UserPreferences,
    ttsState: TtsState,
    onSpeak: (String, String) -> Unit,
    onPlayQueue: (List<Pair<String, String>>) -> Unit,
    onPauseAudio: () -> Unit,
    onResumeAudio: () -> Unit,
    onStopAudio: () -> Unit,
    onRepeatLast: () -> Unit,
    onToggleRepeatMode: () -> Unit,
    onToggleSpeed: () -> Unit,
    onMarkConversationPracticed: (Long) -> Unit,
    onMarkStoryRead: (Long) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Stories (kids love stories first!), 1 = Talks
    var activeConversationId by remember { mutableStateOf<Long?>(null) }
    var activeStoryId by remember { mutableStateOf<Long?>(null) }

    val activeConversation = conversations.firstOrNull { it.id == activeConversationId }
    val activeStory = stories.firstOrNull { it.id == activeStoryId }

    if (activeConversation != null) {
        BackHandler {
            onStopAudio()
            activeConversationId = null
        }
        ConversationReaderView(
            conversation = activeConversation,
            preferences = preferences,
            ttsState = ttsState,
            onBack = {
                onStopAudio()
                activeConversationId = null
            },
            onSpeak = onSpeak,
            onPlayQueue = onPlayQueue,
            onPauseAudio = onPauseAudio,
            onResumeAudio = onResumeAudio,
            onStopAudio = onStopAudio,
            onRepeatLast = onRepeatLast,
            onToggleRepeatMode = onToggleRepeatMode,
            onToggleSpeed = onToggleSpeed,
            onMarkPracticed = { onMarkConversationPracticed(activeConversation.id) }
        )
        return
    }

    if (activeStory != null) {
        BackHandler {
            onStopAudio()
            activeStoryId = null
        }
        StoryReaderView(
            story = activeStory,
            allVocab = allVocab,
            preferences = preferences,
            ttsState = ttsState,
            onBack = {
                onStopAudio()
                activeStoryId = null
            },
            onSpeak = onSpeak,
            onPlayQueue = onPlayQueue,
            onPauseAudio = onPauseAudio,
            onResumeAudio = onResumeAudio,
            onStopAudio = onStopAudio,
            onRepeatLast = onRepeatLast,
            onToggleRepeatMode = onToggleRepeatMode,
            onToggleSpeed = onToggleSpeed,
            onMarkRead = { onMarkStoryRead(activeStory.id) }
        )
        return
    }

    val appStyle = LocalHindiMitraStyle.current
    val isTamil = preferences.explanationLanguage == com.example.data.model.ExplanationLanguage.TAMIL

    Column(modifier = Modifier.fillMaxSize()) {
        PrimaryTabRow(selectedTabIndex = selectedTab, containerColor = appStyle.barContainer) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text(if (isTamil) "கதைகள் (${stories.size})" else "Stories (${stories.size})", fontWeight = FontWeight.Bold) },
                icon = { Icon(Icons.Filled.AutoStories, contentDescription = null, modifier = Modifier.size(18.dp)) }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text(if (isTamil) "உரையாடல் (${conversations.size})" else "Talks (${conversations.size})", fontWeight = FontWeight.Bold) },
                icon = { Icon(Icons.Filled.Forum, contentDescription = null, modifier = Modifier.size(18.dp)) }
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                if (selectedTab == 0) {
                    InteractiveMascotBanner(
                        mascotRes = R.drawable.img_mascot_elephant_1797448375604,
                        mascotName = if (isTamil) "கஜு கதைசொல்லி" else "Gaju Storyteller",
                        cheers = listOf(
                            Triple("आओ मज़ेदार कहानी सुनें!", "வா, சுவையான கதை கேட்போம்!", "Let's read a fun Hindi story!"),
                            Triple("किसी भी शब्द पर छुओ और अर्थ जानो!", "எந்தச் சொல்லையும் தொட்டுப் பொருள் பார்!", "Tap any Hindi word to see its meaning!")
                        ),
                        language = preferences.explanationLanguage,
                        onSpeakHindi = { onSpeak(it, "story_mascot") }
                    )
                } else {
                    InteractiveMascotBanner(
                        mascotRes = R.drawable.img_mascot_kids_1797448376367,
                        mascotName = if (isTamil) "ரியா & ஆரவ்" else "Riya & Aarav",
                        cheers = listOf(
                            Triple("नमस्ते! आओ हिंदी में बात करें!", "வணக்கம்! இந்தியில் பேசப் பழகுவோம்!", "Hi! Let's practice talking in Hindi!"),
                            Triple("आप कैसे हैं? मैं ठीक हूँ!", "எப்படி இருக்கிறீர்கள்? நான் நலம்!", "How are you? I am fine!")
                        ),
                        language = preferences.explanationLanguage,
                        onSpeakHindi = { onSpeak(it, "talk_mascot") }
                    )
                }
            }

            if (selectedTab == 0) {
                items(stories, key = { it.id }) { story ->
                    KidChunkyCard(
                        onClick = { activeStoryId = story.id },
                        modifier = Modifier.testTag("story_card_${story.id}")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                                        Text(
                                            text = story.category,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    if (story.isRead) {
                                        Icon(Icons.Filled.Star, contentDescription = "Read", tint = StarGold, modifier = Modifier.size(20.dp))
                                    }
                                }
                                Text(story.titleHindi, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                                LocalizedText(
                                    english = story.titleEnglish,
                                    tamil = story.titleTamil,
                                    language = preferences.explanationLanguage,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            HindiAudioButton(
                                textToSpeak = story.titleHindi,
                                utteranceId = "story_title_${story.id}",
                                ttsState = ttsState,
                                onSpeak = { onSpeak(story.titleHindi, "story_title_${story.id}") },
                                isPrimary = true
                            )
                        }
                    }
                }
            } else {
                items(conversations, key = { it.id }) { conv ->
                    KidChunkyCard(
                        onClick = { activeConversationId = conv.id },
                        modifier = Modifier.testTag("conv_card_${conv.id}")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                                        Text(
                                            text = conv.category,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    if (conv.isPracticed) {
                                        Icon(Icons.Filled.Star, contentDescription = "Practiced", tint = StarGold, modifier = Modifier.size(20.dp))
                                    }
                                }
                                Text(conv.titleHindi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
                                LocalizedText(
                                    english = conv.titleEnglish,
                                    tamil = conv.titleTamil,
                                    language = preferences.explanationLanguage,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            HindiAudioButton(
                                textToSpeak = conv.titleHindi,
                                utteranceId = "conv_title_${conv.id}",
                                ttsState = ttsState,
                                onSpeak = { onSpeak(conv.titleHindi, "conv_title_${conv.id}") },
                                isPrimary = true
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ConversationReaderView(
    conversation: ConversationEntity,
    preferences: UserPreferences,
    ttsState: TtsState,
    onBack: () -> Unit,
    onSpeak: (String, String) -> Unit,
    onPlayQueue: (List<Pair<String, String>>) -> Unit,
    onPauseAudio: () -> Unit,
    onResumeAudio: () -> Unit,
    onStopAudio: () -> Unit,
    onRepeatLast: () -> Unit,
    onToggleRepeatMode: () -> Unit,
    onToggleSpeed: () -> Unit,
    onMarkPracticed: () -> Unit
) {
    val lines = remember(conversation.linesJson) { JsonContentHelper.decodeDialogueLines(conversation.linesJson) }
    var confetti by remember { mutableIntStateOf(0) }
    val appStyle = LocalHindiMitraStyle.current

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = appStyle.barContainer),
                    title = {
                        Column {
                            Text(conversation.titleHindi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(
                                text = if (preferences.explanationLanguage == com.example.data.model.ExplanationLanguage.TAMIL) conversation.titleTamil else conversation.titleEnglish,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                        }
                    }
                )
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    AudioControlBar(
                        ttsState = ttsState,
                        onPlayAll = { onPlayQueue(lines.mapIndexed { i, l -> "conv_${conversation.id}_$i" to l.hindi }) },
                        playAllLabel = "Play Full Talk",
                        onPause = onPauseAudio,
                        onResume = onResumeAudio,
                        onStop = onStopAudio,
                        onRepeatLast = onRepeatLast,
                        onToggleRepeatMode = onToggleRepeatMode,
                        onToggleSpeed = onToggleSpeed
                    )
                }

                itemsIndexed(lines) { index, line ->
                    val utteranceId = "conv_${conversation.id}_$index"
                    val isPlayingThis = ttsState.isSpeaking && (
                        ttsState.currentUtteranceId == utteranceId || ttsState.currentQueueIndex == index
                        )
                    val bubbleColor = when {
                        isPlayingThis -> appStyle.cardTinted
                        line.isFirstSpeaker -> appStyle.cardSurface
                        else -> appStyle.cardSubtleTint
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (line.isFirstSpeaker) Arrangement.Start else Arrangement.End
                    ) {
                        Card(
                            shape = RoundedCornerShape(
                                topStart = 22.dp,
                                topEnd = 22.dp,
                                bottomStart = if (line.isFirstSpeaker) 4.dp else 22.dp,
                                bottomEnd = if (line.isFirstSpeaker) 22.dp else 4.dp
                            ),
                            colors = CardDefaults.cardColors(containerColor = bubbleColor),
                            border = BorderStroke(
                                width = if (isPlayingThis) 2.dp else 1.dp,
                                color = if (isPlayingThis) MaterialTheme.colorScheme.primary else appStyle.cardBorder
                            ),
                            modifier = Modifier.fillMaxWidth(0.92f)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(line.speaker, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.ExtraBold)
                                    HindiAudioButton(
                                        textToSpeak = line.hindi,
                                        utteranceId = utteranceId,
                                        ttsState = ttsState,
                                        onSpeak = { onSpeak(line.hindi, utteranceId) }
                                    )
                                }
                                TrilingualMeaningBlock(
                                    hindi = line.hindi,
                                    transliteration = line.transliteration,
                                    tamil = line.tamil,
                                    english = line.english,
                                    language = preferences.explanationLanguage,
                                    showTransliteration = preferences.showTransliteration,
                                    largeHindi = false
                                )
                            }
                        }
                    }
                }

                item {
                    KidBigButton(
                        text = if (conversation.isPracticed) "Awesome! Practiced!" else "I Practiced This Talk!",
                        icon = Icons.Filled.CheckCircle,
                        containerColor = SuccessGreen,
                        onClick = {
                            confetti++
                            onMarkPracticed()
                        },
                        modifier = Modifier.testTag("conv_mark_practiced_btn")
                    )
                }
            }
        }
        ConfettiCelebrationOverlay(triggerKey = confetti)
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun StoryReaderView(
    story: StoryEntity,
    allVocab: List<VocabItemEntity>,
    preferences: UserPreferences,
    ttsState: TtsState,
    onBack: () -> Unit,
    onSpeak: (String, String) -> Unit,
    onPlayQueue: (List<Pair<String, String>>) -> Unit,
    onPauseAudio: () -> Unit,
    onResumeAudio: () -> Unit,
    onStopAudio: () -> Unit,
    onRepeatLast: () -> Unit,
    onToggleRepeatMode: () -> Unit,
    onToggleSpeed: () -> Unit,
    onMarkRead: () -> Unit
) {
    val sentences = remember(story.sentencesJson) { JsonContentHelper.decodeStorySentences(story.sentencesJson) }
    val glossary = remember(story.glossaryJson) { JsonContentHelper.decodeGlossary(story.glossaryJson) }
    var tappedWordGloss by remember { mutableStateOf<WordGloss?>(null) }
    var confetti by remember { mutableIntStateOf(0) }

    fun resolveWordGloss(rawToken: String): WordGloss {
        val clean = rawToken.trim('।', ',', '.', '?', '!', '—', '"', '\'', '(', ')')
        glossary.firstOrNull { g ->
            clean.equals(g.hindi, ignoreCase = true) || clean.contains(g.hindi) || g.hindi.contains(clean)
        }?.let { return it }
        allVocab.firstOrNull { v ->
            v.hindi.contains(clean) || clean.contains(v.hindi.substringBefore(" "))
        }?.let {
            return WordGloss(clean, it.transliteration, it.tamil, it.english)
        }
        return WordGloss(
            hindi = clean,
            transliteration = "",
            tamil = "இந்தச் சொல்லின் ஒலிப்பைக் கேட்க ஒலிப்பான் பொத்தானை அழுத்தவும்.",
            english = "Tap the speaker button to hear the Hindi pronunciation of '$clean'."
        )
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
                            Text(story.titleHindi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(
                                text = if (preferences.explanationLanguage == com.example.data.model.ExplanationLanguage.TAMIL) story.titleTamil else story.titleEnglish,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                        }
                    }
                )
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    AudioControlBar(
                        ttsState = ttsState,
                        onPlayAll = { onPlayQueue(sentences.mapIndexed { i, s -> "story_${story.id}_$i" to s.hindi }) },
                        playAllLabel = "Read Story Aloud",
                        onPause = onPauseAudio,
                        onResume = onResumeAudio,
                        onStop = onStopAudio,
                        onRepeatLast = onRepeatLast,
                        onToggleRepeatMode = onToggleRepeatMode,
                        onToggleSpeed = onToggleSpeed
                    )
                }

                item {
                    KidChunkyCard(isTinted = true, cornerRadius = 16.dp) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Filled.TouchApp, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text("Tap any highlighted Hindi word to see its meaning!", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                itemsIndexed(sentences) { index, sentence ->
                    val utteranceId = "story_${story.id}_$index"
                    val isPlayingThis = ttsState.isSpeaking && (
                        ttsState.currentUtteranceId == utteranceId || ttsState.currentQueueIndex == index
                        )

                    KidChunkyCard(isTinted = isPlayingThis) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                FlowRow(
                                    modifier = Modifier.weight(1f),
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    sentence.hindi.split(" ").filter { it.isNotBlank() }.forEach { token ->
                                        val cleanToken = token.trim('।', ',', '.', '?', '!', '—')
                                        val inGlossary = glossary.any { cleanToken.contains(it.hindi) || it.hindi.contains(cleanToken) }
                                        Surface(
                                            onClick = {
                                                val gloss = resolveWordGloss(token)
                                                tappedWordGloss = gloss
                                                onSpeak(gloss.hindi, "story_word_${gloss.hindi.hashCode()}")
                                            },
                                            shape = RoundedCornerShape(10.dp),
                                            color = if (inGlossary) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f) else Color.Transparent
                                        ) {
                                            Text(
                                                text = token,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = if (inGlossary) FontWeight.ExtraBold else FontWeight.SemiBold,
                                                color = if (inGlossary) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }
                                HindiAudioButton(
                                    textToSpeak = sentence.hindi,
                                    utteranceId = utteranceId,
                                    ttsState = ttsState,
                                    onSpeak = { onSpeak(sentence.hindi, utteranceId) }
                                )
                            }

                            if (preferences.showTransliteration) {
                                Text(
                                    text = sentence.transliteration,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            LocalizedText(
                                english = sentence.english,
                                tamil = sentence.tamil,
                                language = preferences.explanationLanguage,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                if (story.moralEnglish.isNotBlank() || story.moralTamil.isNotBlank()) {
                    item {
                        KidChunkyCard(isTinted = true) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = if (preferences.explanationLanguage == com.example.data.model.ExplanationLanguage.TAMIL) "கதையின் நீதி" else "Story Moral",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                LocalizedText(
                                    english = story.moralEnglish,
                                    tamil = story.moralTamil,
                                    language = preferences.explanationLanguage,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }

                item {
                    KidBigButton(
                        text = if (story.isRead) "Story Completed!" else "I Finished Reading!",
                        icon = Icons.Filled.Star,
                        containerColor = SuccessGreen,
                        onClick = {
                            confetti++
                            onMarkRead()
                        },
                        modifier = Modifier.testTag("story_mark_read_btn")
                    )
                }
            }
        }
        ConfettiCelebrationOverlay(triggerKey = confetti)
    }

    tappedWordGloss?.let { gloss ->
        ModalBottomSheet(onDismissRequest = { tappedWordGloss = null }) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (preferences.explanationLanguage == com.example.data.model.ExplanationLanguage.TAMIL) "சொற்பொருள்" else "Word Meaning",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    HindiAudioButton(
                        textToSpeak = gloss.hindi,
                        utteranceId = "gloss_${gloss.hindi.hashCode()}",
                        ttsState = ttsState,
                        onSpeak = { onSpeak(gloss.hindi, "gloss_${gloss.hindi.hashCode()}") },
                        isPrimary = true
                    )
                }
                TrilingualMeaningBlock(
                    hindi = gloss.hindi,
                    transliteration = gloss.transliteration,
                    tamil = gloss.tamil,
                    english = gloss.english,
                    language = preferences.explanationLanguage,
                    showTransliteration = preferences.showTransliteration
                )
                Spacer(Modifier.height(18.dp))
            }
        }
    }
}
