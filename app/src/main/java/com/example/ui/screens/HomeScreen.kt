package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.TtsState
import com.example.data.db.AchievementEntity
import com.example.data.db.LessonEntity
import com.example.data.db.UserProgressEntity
import com.example.data.db.VocabItemEntity
import com.example.data.model.CurriculumLevels
import com.example.data.model.ExplanationLanguage
import com.example.data.model.PracticeMode
import com.example.data.model.UserPreferences
import com.example.ui.components.AnimatedMascotAvatar
import com.example.ui.components.HindiAudioButton
import com.example.ui.components.HindiVoiceMissingBanner
import com.example.ui.components.InteractiveMascotBanner
import com.example.ui.components.KidBigButton
import com.example.ui.components.KidChunkyCard
import com.example.ui.components.KidStarProgress
import com.example.ui.theme.LocalHindiMitraStyle
import com.example.ui.theme.StarGold
import com.example.ui.theme.SuccessGreen
import java.util.Calendar

private val levelNicknamesEnglish = listOf(
    "Letter Island",
    "Word Jungle",
    "Talking Village",
    "Grammar Castle",
    "Story Forest",
    "Champion Peak"
)

private val levelNicknamesTamil = listOf(
    "எழுத்துத் தீவு",
    "சொல் காடு",
    "பேச்சு ஊர்",
    "இலக்கணக் கோட்டை",
    "கதை வனம்",
    "வெற்றி சிகரம்"
)

@Composable
fun HomeScreen(
    lessons: List<LessonEntity>,
    vocab: List<VocabItemEntity>,
    progress: UserProgressEntity,
    achievements: List<AchievementEntity>,
    preferences: UserPreferences,
    ttsState: TtsState,
    todayKey: String,
    onSpeak: (String, String) -> Unit,
    onSpeakSlow: (String, String) -> Unit,
    onInstallHindiVoice: () -> Unit,
    onRecheckVoice: () -> Unit,
    onOpenLevel: (Int) -> Unit,
    onOpenLesson: (Long) -> Unit,
    onStartPractice: (PracticeMode) -> Unit,
    onOpenStories: () -> Unit,
    onOpenDictionary: () -> Unit,
    onOpenProgress: () -> Unit
) {
    val isTamil = preferences.explanationLanguage == ExplanationLanguage.TAMIL
    val learnedWords = remember(vocab) { vocab.count { it.isLearned } }
    val unlockedBadges = remember(achievements) { achievements.count { it.isUnlocked } }
    val recommendedLesson = remember(lessons) {
        lessons.firstOrNull { !it.isCompleted } ?: lessons.firstOrNull()
    }
    val wordOfDay = remember(vocab) {
        if (vocab.isEmpty()) null else vocab[Calendar.getInstance().get(Calendar.DAY_OF_YEAR) % vocab.size]
    }
    val dailyDone = progress.dailyChallengeCompletedDate == todayKey
    val primary = MaterialTheme.colorScheme.primary
    val appStyle = LocalHindiMitraStyle.current

    val gajuCheers = remember {
        listOf(
            Triple("नमस्ते दोस्त! आओ हिंदी खेलें!", "வணக்கம்! வா, விளையாடி இந்தி கற்போம்!", "Hi friend! Let's play & learn Hindi!"),
            Triple("शाबाश! तुम बहुत होशियार हो!", "சபாஷ்! நீ மிகவும் புத்திசாலி!", "Bravo! You are super smart!"),
            Triple("अ से अनार, आ से आम!", "அ — மாதுளை, ஆ — மாம்பழம்!", "A is for Anaar, Aa is for Aam!"),
            Triple("चलो आज नया शब्द सीखें!", "இன்று ஒரு புதிய சொல் கற்போம்!", "Let's learn a fun new word today!")
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Gaju Elephant Mascot Card — clean, single-language, pulsing avatar
        item {
            InteractiveMascotBanner(
                mascotRes = R.drawable.img_mascot_elephant_1797448375604,
                mascotName = if (isTamil) "கஜு யானை" else "Gaju Elephant",
                cheers = gajuCheers,
                language = preferences.explanationLanguage,
                onSpeakHindi = { text -> onSpeak(text, "gaju_cheer_${System.currentTimeMillis()}") },
                modifier = Modifier.testTag("home_gaju_mascot")
            )
        }

        if (!ttsState.isHindiAvailable) {
            item {
                HindiVoiceMissingBanner(
                    ttsState = ttsState,
                    onInstallVoice = onInstallHindiVoice,
                    onRecheck = onRecheckVoice
                )
            }
        }

        // 2. Compact Single-Row Horizontal Stats Pill
        item {
            CompactStatsSummaryBar(
                streakDays = progress.streakDays,
                learnedWords = learnedWords,
                unlockedBadges = unlockedBadges,
                isTamil = isTamil,
                streakColor = appStyle.ctaAccent,
                primaryColor = primary,
                onClick = onOpenProgress
            )
        }

        // 3. Visually Dominant Hero Card — UP NEXT Lesson
        if (recommendedLesson != null) {
            item {
                KidChunkyCard(
                    onClick = { onOpenLesson(recommendedLesson.id) },
                    cornerRadius = 22.dp,
                    elevation = 7.dp,
                    modifier = Modifier.testTag("home_continue_btn")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Text(
                                    text = if (isTamil) "அடுத்த பாடம்" else "UP NEXT",
                                    style = MaterialTheme.typography.labelSmall,
                                    letterSpacing = 1.sp,
                                    color = appStyle.ctaAccent,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = recommendedLesson.titleHindi,
                                    fontSize = 22.sp,
                                    lineHeight = 29.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (isTamil) recommendedLesson.titleTamil else recommendedLesson.titleEnglish,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            AnimatedMascotAvatar(
                                drawableRes = R.drawable.img_mascot_kids_1797448376367,
                                contentDescription = "Riya and Aarav",
                                size = 80.dp,
                                ringColor = primary,
                                onTap = { onSpeak(recommendedLesson.titleHindi, "home_rec_${recommendedLesson.id}") }
                            )
                        }
                        KidBigButton(
                            text = if (isTamil) "பாடத்தைத் தொடங்கு" else "Start Lesson",
                            icon = Icons.Filled.PlayArrow,
                            onClick = { onOpenLesson(recommendedLesson.id) }
                        )
                    }
                }
            }
        }

        // 4. Today's Phrase / Word Card — clean 3-line vertical stack
        if (wordOfDay != null) {
            item {
                val isPhrase = remember(wordOfDay.hindi) { wordOfDay.hindi.trim().contains(" ") }
                val labelText = when {
                    isTamil && isPhrase -> "இன்றைய சொற்றொடர்"
                    isTamil -> "இன்றைய சொல்"
                    isPhrase -> "TODAY'S PHRASE"
                    else -> "TODAY'S WORD"
                }
                val meaningText = if (isTamil) wordOfDay.tamil else wordOfDay.english

                KidChunkyCard(
                    onClick = { onSpeak(wordOfDay.hindi, "wotd_${wordOfDay.id}") },
                    cornerRadius = 20.dp,
                    modifier = Modifier.testTag("home_word_of_day")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    tint = primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = labelText,
                                    style = MaterialTheme.typography.labelSmall,
                                    letterSpacing = 0.8.sp,
                                    color = primary,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Spacer(Modifier.height(2.dp))
                            // Line 1: Bold Devanagari (24sp)
                            Text(
                                text = wordOfDay.hindi,
                                fontSize = 24.sp,
                                lineHeight = 32.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            // Line 2: Muted Romanized transliteration (14sp)
                            if (preferences.showTransliteration && wordOfDay.transliteration.isNotBlank()) {
                                Text(
                                    text = wordOfDay.transliteration,
                                    fontSize = 14.sp,
                                    lineHeight = 20.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            // Line 3: Single-language meaning (14sp medium)
                            Text(
                                text = meaningText,
                                fontSize = 14.sp,
                                lineHeight = 20.sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            HindiAudioButton(
                                textToSpeak = wordOfDay.hindi,
                                utteranceId = "wotd_${wordOfDay.id}",
                                ttsState = ttsState,
                                onSpeak = { onSpeak(wordOfDay.hindi, "wotd_${wordOfDay.id}") },
                                isPrimary = true
                            )
                            Box(
                                modifier = Modifier.minimumInteractiveComponentSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Surface(
                                    onClick = { onSpeakSlow(wordOfDay.hindi, "wotd_slow_${wordOfDay.id}") },
                                    shape = RoundedCornerShape(12.dp),
                                    color = primary.copy(alpha = 0.12f)
                                ) {
                                    Text(
                                        text = if (isTamil) "மெதுவாக" else "Slow",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = primary,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 5. Single Full-Width Daily Quest Card (no redundant Match Game / Stories / Dictionary tiles)
        item {
            KidChunkyCard(
                onClick = { onStartPractice(PracticeMode.DAILY_CHALLENGE) },
                cornerRadius = 20.dp,
                modifier = Modifier.testTag("home_daily_challenge_card")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (dailyDone) SuccessGreen.copy(alpha = 0.14f) else appStyle.ctaContainer,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (dailyDone) Icons.Filled.CheckCircle else Icons.Filled.Star,
                                contentDescription = null,
                                tint = if (dailyDone) SuccessGreen else appStyle.ctaAccent,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = when {
                                dailyDone && isTamil -> "இன்றைய சவால் முடிந்தது!"
                                dailyDone -> "Daily Quest Complete!"
                                isTamil -> "தினசரி சவால்"
                                else -> "Daily Quest"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isTamil) {
                                "5 விரைவு கேள்விகளுக்கு பதிலளித்து நட்சத்திரம் வெல்லு"
                            } else {
                                "Answer 5 quick questions to grow your streak"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }

        // 6. Explore 6 Hindi Levels (clean single-language section header & cards)
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(top = 6.dp)
            ) {
                AnimatedMascotAvatar(
                    drawableRes = R.drawable.img_mascot_peacock_1797448374607,
                    contentDescription = "Mitu Peacock and Tota Parrot",
                    size = 48.dp,
                    ringColor = primary,
                    onTap = { onSpeak("आओ नए स्तर की सैर करें!", "peacock_levels") }
                )
                Column {
                    Text(
                        text = if (isTamil) "6 இந்தி தீவுகள்" else "Your 6 Hindi Islands",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isTamil) "தொடங்க ஒரு நிலையைத் தேர்ந்தெடு" else "Pick an island to explore",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        items(CurriculumLevels.all, key = { it.levelNumber }) { level ->
            val levelLessons = lessons.filter { it.levelNumber == level.levelNumber }
            val doneCount = levelLessons.count { it.isCompleted }
            val fraction = if (levelLessons.isEmpty()) 0f else doneCount.toFloat() / levelLessons.size.toFloat()
            val earnedStars = (fraction * 3f).toInt().coerceIn(0, 3)
            val nickname = if (isTamil) {
                levelNicknamesTamil.getOrElse(level.levelNumber - 1) { level.titleTamil }
            } else {
                levelNicknamesEnglish.getOrElse(level.levelNumber - 1) { level.titleEnglish }
            }

            KidChunkyCard(
                onClick = { onOpenLevel(level.levelNumber) },
                cornerRadius = 20.dp,
                modifier = Modifier.testTag("home_level_card_${level.levelNumber}")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = level.badgeHindi,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isTamil) "நிலை ${level.levelNumber}" else "LEVEL ${level.levelNumber}",
                                style = MaterialTheme.typography.labelSmall,
                                color = primary,
                                fontWeight = FontWeight.ExtraBold
                            )
                            KidStarProgress(earnedStars = earnedStars, starSize = 18.dp)
                        }
                        Text(
                            text = nickname,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        LinearProgressIndicator(
                            progress = { fraction },
                            color = appStyle.ctaAccent,
                            trackColor = primary.copy(alpha = 0.12f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(7.dp)
                                .clip(RoundedCornerShape(4.dp))
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CompactStatsSummaryBar(
    streakDays: Int,
    learnedWords: Int,
    unlockedBadges: Int,
    isTamil: Boolean,
    streakColor: Color,
    primaryColor: Color,
    onClick: () -> Unit
) {
    KidChunkyCard(
        onClick = onClick,
        cornerRadius = 18.dp,
        elevation = 3.dp,
        modifier = Modifier.testTag("home_stats_summary_pill")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            CompactStatItem(
                icon = Icons.Filled.LocalFireDepartment,
                iconTint = streakColor,
                value = "$streakDays",
                label = if (isTamil) "தொடர்ச்சி" else "Streak",
                modifier = Modifier.weight(1f)
            )
            VerticalDivider(
                modifier = Modifier.height(22.dp),
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
            )
            CompactStatItem(
                icon = Icons.Filled.Star,
                iconTint = StarGold,
                value = "$learnedWords",
                label = if (isTamil) "சொற்கள்" else "Words",
                modifier = Modifier.weight(1f)
            )
            VerticalDivider(
                modifier = Modifier.height(22.dp),
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
            )
            CompactStatItem(
                icon = Icons.Filled.EmojiEvents,
                iconTint = primaryColor,
                value = "$unlockedBadges",
                label = if (isTamil) "கோப்பை" else "Trophies",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun CompactStatItem(
    icon: ImageVector,
    iconTint: Color,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = iconTint,
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.width(5.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.width(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
