package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.db.AchievementEntity
import com.example.data.db.LessonEntity
import com.example.data.db.UserProgressEntity
import com.example.data.db.VocabItemEntity
import com.example.data.model.CurriculumLevels
import com.example.data.model.PracticeMode
import com.example.data.model.UserPreferences
import com.example.ui.components.KidChunkyCard
import com.example.ui.components.LocalizedText
import com.example.ui.theme.LocalHindiMitraStyle
import com.example.ui.theme.StarGold
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(
    lessons: List<LessonEntity>,
    vocab: List<VocabItemEntity>,
    progress: UserProgressEntity,
    achievements: List<AchievementEntity>,
    preferences: UserPreferences,
    onBack: () -> Unit,
    onPracticeTopic: (PracticeMode) -> Unit
) {
    val completedLessons = lessons.count { it.isCompleted }
    val learnedWords = vocab.count { it.isLearned }
    val quizAccuracy = if (progress.totalQuizAttempts == 0) 0 else (progress.totalQuizCorrect * 100) / progress.totalQuizAttempts
    val proficiencyPct = run {
        val lessonScore = if (lessons.isEmpty()) 0f else completedLessons.toFloat() / lessons.size
        val vocabScore = if (vocab.isEmpty()) 0f else learnedWords.toFloat() / vocab.size
        (((lessonScore * 0.6f) + (vocabScore * 0.4f)) * 100).toInt().coerceIn(0, 100)
    }
    val weakTopics = progress.weakTopicsPipe.split("|").map { it.trim() }.filter { it.isNotEmpty() }

    val appStyle = LocalHindiMitraStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val isTamil = preferences.explanationLanguage == com.example.data.model.ExplanationLanguage.TAMIL

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = appStyle.barContainer),
                title = { Text(if (isTamil) "முன்னேற்றம் & பதக்கங்கள்" else "Progress & Trophies", fontWeight = FontWeight.Bold) },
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                KidChunkyCard(isTinted = true) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = if (isTamil) "மொத்த இந்தித் திறன்" else "Overall Hindi Proficiency",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = when {
                                        proficiencyPct >= 80 -> if (isTamil) "மேம்பட்ட அறிஞர்" else "Advanced Scholar"
                                        proficiencyPct >= 45 -> if (isTamil) "நம்பிக்கையான பேச்சாளர்" else "Confident Speaker"
                                        proficiencyPct >= 15 -> if (isTamil) "வளரும் மாணவர்" else "Rising Learner"
                                        else -> if (isTamil) "புதிய தொடக்கம்" else "Fresh Beginner"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = "$proficiencyPct%",
                                style = MaterialTheme.typography.displaySmall,
                                color = primary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                        LinearProgressIndicator(
                            progress = { proficiencyPct / 100f },
                            color = primary,
                            trackColor = primary.copy(alpha = 0.16f),
                            modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp))
                        )
                    }
                }
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MetricTile(Icons.Filled.LocalFireDepartment, primary, "${progress.streakDays} Days", "Streak", Modifier.weight(1f))
                    MetricTile(Icons.Filled.AccessTime, primary, "${progress.totalMinutesSpent} min", "Time Spent", Modifier.weight(1f))
                }
            }
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MetricTile(Icons.Filled.MenuBook, primary, "$learnedWords / ${vocab.size}", "Words Learned", Modifier.weight(1f))
                    MetricTile(Icons.Filled.Percent, primary, "$quizAccuracy%", "Quiz Accuracy", Modifier.weight(1f))
                }
            }

            item {
                Text(
                    text = if (isTamil) "நிலை முன்னேற்றம்" else "Level Completion",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            items(CurriculumLevels.all, key = { it.levelNumber }) { lvl ->
                val lvlLessons = lessons.filter { it.levelNumber == lvl.levelNumber }
                val done = lvlLessons.count { it.isCompleted }
                val frac = if (lvlLessons.isEmpty()) 0f else done.toFloat() / lvlLessons.size

                KidChunkyCard(cornerRadius = 18.dp) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(if (isTamil) lvl.titleTamil else lvl.titleEnglish, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                            Text("$done / ${lvlLessons.size}", style = MaterialTheme.typography.labelMedium, color = primary, fontWeight = FontWeight.Bold)
                        }
                        LinearProgressIndicator(
                            progress = { frac },
                            color = primary,
                            trackColor = primary.copy(alpha = 0.16f),
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                        )
                    }
                }
            }

            if (weakTopics.isNotEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = if (isTamil) "மீண்டும் பயிற்சி செய்க" else "Topics to Review",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            weakTopics.forEach { topic ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(topic, style = MaterialTheme.typography.bodyMedium)
                                    FilledTonalButton(onClick = { onPracticeTopic(PracticeMode.MULTIPLE_CHOICE) }) {
                                        Text(if (isTamil) "பயிற்சி" else "Practice")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                Text(
                    text = if (isTamil) "சாதனைப் பதக்கங்கள்" else "Achievements",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            items(achievements, key = { it.id }) { ach ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (ach.isUnlocked) MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                        else MaterialTheme.colorScheme.surface
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = if (ach.isUnlocked) Icons.Filled.WorkspacePremium else Icons.Filled.EmojiEvents,
                            contentDescription = ach.titleEnglish,
                            tint = if (ach.isUnlocked) StarGold else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f),
                            modifier = Modifier.size(34.dp)
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            LocalizedText(
                                english = ach.titleEnglish,
                                tamil = ach.titleTamil,
                                language = preferences.explanationLanguage,
                                style = MaterialTheme.typography.titleSmall
                            )
                            LocalizedText(
                                english = ach.descriptionEnglish,
                                tamil = ach.descriptionTamil,
                                language = preferences.explanationLanguage,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            LinearProgressIndicator(
                                progress = { (ach.currentCount.toFloat() / ach.targetCount.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f) },
                                modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp))
                            )
                        }
                        if (ach.isUnlocked) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = "Unlocked", tint = SuccessGreen)
                        } else {
                            Text("${ach.currentCount}/${ach.targetCount}", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MetricTile(
    icon: ImageVector,
    tint: Color,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    KidChunkyCard(
        cornerRadius = 18.dp,
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(22.dp))
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
