package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.TtsState
import com.example.data.model.ExplanationLanguage
import com.example.ui.components.AnimatedMascotAvatar
import com.example.ui.components.HindiAudioButton
import com.example.ui.components.KidBigButton
import com.example.ui.components.KidChunkyCard
import com.example.ui.theme.HindiMitraBackdrop

@Composable
fun OnboardingScreen(
    ttsState: TtsState,
    onSpeakSample: () -> Unit,
    onContinue: (ExplanationLanguage) -> Unit
) {
    var selectedLanguage by remember { mutableStateOf(ExplanationLanguage.ENGLISH) }
    val isTamil = selectedLanguage == ExplanationLanguage.TAMIL
    val primary = MaterialTheme.colorScheme.primary

    HindiMitraBackdrop {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 22.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                // Animated smiling school kids waving hello
                AnimatedMascotAvatar(
                    drawableRes = R.drawable.img_mascot_kids_1797448376367,
                    contentDescription = "Riya and Aarav welcoming kids to Hindi Mitra",
                    size = 156.dp,
                    ringColor = primary,
                    onTap = onSpeakSample
                )

                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Hindi Mitra",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = if (isTamil) "குழந்தைகளுக்கான எளிய இந்தி கற்றல்" else "Easy Hindi for Kids & Everyone",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }

                // Playful speech bubble with speaker button
                KidChunkyCard(
                    onClick = onSpeakSample
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                text = "नमस्ते दोस्त!",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = if (isTamil) "வணக்கம் நண்பா! வா, இந்தி கற்கலாம்!" else "Hello friend! Let's learn Hindi!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        HindiAudioButton(
                            textToSpeak = "नमस्ते दोस्त!",
                            utteranceId = "onboarding_namaste",
                            ttsState = ttsState,
                            onSpeak = onSpeakSample,
                            isPrimary = true
                        )
                    }
                }

                Text(
                    text = if (isTamil) "உங்கள் விளக்க மொழியைத் தேர்ந்தெடுங்கள்" else "Choose your support language",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                val langChoices = listOf(
                    ExplanationLanguage.ENGLISH to "English",
                    ExplanationLanguage.TAMIL to "தமிழ் (Tamil)"
                )

                langChoices.forEach { (lang, label) ->
                    val isSelected = selectedLanguage == lang
                    KidChunkyCard(
                        onClick = { selectedLanguage = lang },
                        isTinted = isSelected,
                        borderColor = if (isSelected) primary else null,
                        modifier = Modifier.testTag("onboarding_lang_${lang.name.lowercase()}")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isSelected) primary else MaterialTheme.colorScheme.primaryContainer
                                ) {
                                    Text(
                                        text = if (lang == ExplanationLanguage.TAMIL) "தமிழ்" else "EN",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = "Selected",
                                    tint = primary,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(4.dp))

                KidBigButton(
                    text = if (isTamil) "கற்றலைத் தொடங்கு" else "Start Learning",
                    icon = Icons.Filled.PlayArrow,
                    onClick = { onContinue(selectedLanguage) },
                    modifier = Modifier.testTag("onboarding_start_btn")
                )
            }
        }
    }
}
