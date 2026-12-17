package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.TtsState
import com.example.data.db.VocabItemEntity
import com.example.data.model.UserPreferences
import com.example.ui.components.HindiAudioButton
import com.example.ui.components.KidChunkyCard
import com.example.ui.components.LocalizedText
import com.example.ui.components.TrilingualMeaningBlock
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.LocalHindiMitraStyle

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DictionaryScreen(
    allVocab: List<VocabItemEntity>,
    preferences: UserPreferences,
    ttsState: TtsState,
    onBack: () -> Unit,
    onSpeak: (String, String, String) -> Unit,
    onToggleFavorite: (Long, Boolean) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var favoritesOnly by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf("All") }
    var selectedItem by remember { mutableStateOf<VocabItemEntity?>(null) }

    val categories = remember(allVocab) {
        listOf("All") + allVocab.map { it.category }.distinct().sorted()
    }

    val filtered = remember(allVocab, query, favoritesOnly, selectedCategory) {
        val q = query.trim().lowercase()
        allVocab.filter { item ->
            val favOk = !favoritesOnly || item.isFavorite
            val catOk = selectedCategory == "All" || item.category == selectedCategory
            val qOk = q.isEmpty() ||
                item.hindi.lowercase().contains(q) ||
                item.transliteration.lowercase().contains(q) ||
                item.tamil.lowercase().contains(q) ||
                item.english.lowercase().contains(q) ||
                item.category.lowercase().contains(q)
            favOk && catOk && qOk
        }
    }

    val appStyle = LocalHindiMitraStyle.current
    val isTamil = preferences.explanationLanguage == com.example.data.model.ExplanationLanguage.TAMIL
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = appStyle.barContainer),
                title = { Text(if (isTamil) "சொல் அகராதி" else "Word Finder", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Type Hindi, Tamil, or English word...") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search") },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Filled.Close, contentDescription = "Clear search")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth().testTag("dictionary_search_input")
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = favoritesOnly,
                        onClick = { favoritesOnly = !favoritesOnly },
                        label = { Text("Saved (${allVocab.count { it.isFavorite }})") },
                        leadingIcon = {
                            Icon(
                                imageVector = if (favoritesOnly) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        modifier = Modifier.testTag("dictionary_favorites_chip")
                    )
                }
                items(categories) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(cat) }
                    )
                }
            }

            if (filtered.isEmpty()) {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (favoritesOnly) "No saved words yet!" else "No matching words found",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (favoritesOnly) "Tap the heart on any word to save it here."
                            else "Try typing mango, மாம்பழம், or आम!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filtered, key = { it.id }) { item ->
                        KidChunkyCard(
                            onClick = { selectedItem = item },
                            cornerRadius = 20.dp,
                            modifier = Modifier.testTag("dict_item_${item.id}")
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
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(onClick = { onToggleFavorite(item.id, !item.isFavorite) }) {
                                        Icon(
                                            imageVector = if (item.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                            contentDescription = stringResource(R.string.cd_favorite),
                                            tint = if (item.isFavorite) ErrorCrimson else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    HindiAudioButton(
                                        textToSpeak = item.hindi,
                                        utteranceId = "dict_${item.id}",
                                        ttsState = ttsState,
                                        onSpeak = { onSpeak(item.hindi, "dict_${item.id}", item.audioUri) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    selectedItem?.let { current ->
        val latest = allVocab.firstOrNull { it.id == current.id } ?: current
        val related = allVocab.filter { it.category == latest.category && it.id != latest.id }.take(5)
        ModalBottomSheet(onDismissRequest = { selectedItem = null }) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                        Text(
                            text = "Level ${latest.levelNumber} • ${latest.category}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Row {
                        IconButton(onClick = { onToggleFavorite(latest.id, !latest.isFavorite) }) {
                            Icon(
                                imageVector = if (latest.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                contentDescription = stringResource(R.string.cd_favorite),
                                tint = if (latest.isFavorite) ErrorCrimson else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        HindiAudioButton(
                            textToSpeak = latest.hindi,
                            utteranceId = "dict_sheet_${latest.id}",
                            ttsState = ttsState,
                            onSpeak = { onSpeak(latest.hindi, "dict_sheet_${latest.id}", latest.audioUri) },
                            isPrimary = true
                        )
                    }
                }

                TrilingualMeaningBlock(
                    hindi = latest.hindi,
                    transliteration = latest.transliteration,
                    tamil = latest.tamil,
                    english = latest.english,
                    language = preferences.explanationLanguage,
                    showTransliteration = preferences.showTransliteration
                )

                if (latest.exampleHindi.isNotBlank()) {
                    HorizontalDivider()
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text("Example Sentence", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            Text(latest.exampleHindi, style = MaterialTheme.typography.titleMedium)
                            LocalizedText(
                                english = latest.exampleEnglish,
                                tamil = latest.exampleTamil,
                                language = preferences.explanationLanguage,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        HindiAudioButton(
                            textToSpeak = latest.exampleHindi,
                            utteranceId = "dict_sheet_ex_${latest.id}",
                            ttsState = ttsState,
                            onSpeak = { onSpeak(latest.exampleHindi, "dict_sheet_ex_${latest.id}", "") }
                        )
                    }
                }

                if (related.isNotEmpty()) {
                    HorizontalDivider()
                    Text("More Fun Words", style = MaterialTheme.typography.labelLarge)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        related.forEach { rel ->
                            Surface(
                                onClick = {
                                    selectedItem = rel
                                    onSpeak(rel.hindi, "dict_rel_${rel.id}", rel.audioUri)
                                },
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = "${rel.hindi} (${if (isTamil) rel.tamil else rel.english})",
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}
