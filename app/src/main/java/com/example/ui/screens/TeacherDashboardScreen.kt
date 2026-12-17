package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AudioFile
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Publish
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.db.LessonEntity
import com.example.data.db.QuizQuestionEntity
import com.example.data.db.VocabItemEntity
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.LocalHindiMitraStyle
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeacherDashboardScreen(
    allLessons: List<LessonEntity>,
    allVocab: List<VocabItemEntity>,
    allQuizzes: List<QuizQuestionEntity>,
    onBack: () -> Unit,
    onSaveLesson: (LessonEntity) -> Unit,
    onDeleteLesson: (Long) -> Unit,
    onSaveVocab: (VocabItemEntity) -> Unit,
    onDeleteVocab: (Long) -> Unit,
    onSaveQuiz: (QuizQuestionEntity) -> Unit,
    onDeleteQuiz: (Long) -> Unit,
    onExportToUri: (Uri, Boolean) -> Unit,
    onImportFromUri: (Uri, Boolean) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0=Lessons, 1=Vocab, 2=Quizzes, 3=Import/Export
    var editingLesson by remember { mutableStateOf<LessonEntity?>(null) }
    var showLessonDialog by remember { mutableStateOf(false) }

    var editingVocab by remember { mutableStateOf<VocabItemEntity?>(null) }
    var showVocabDialog by remember { mutableStateOf(false) }

    var editingQuiz by remember { mutableStateOf<QuizQuestionEntity?>(null) }
    var showQuizDialog by remember { mutableStateOf(false) }

    val exportJsonLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri -> uri?.let { onExportToUri(it, false) } }

    val exportCsvLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/csv")
    ) { uri -> uri?.let { onExportToUri(it, true) } }

    val importJsonLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri -> uri?.let { onImportFromUri(it, false) } }

    val importCsvLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri -> uri?.let { onImportFromUri(it, true) } }

    val appStyle = LocalHindiMitraStyle.current
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = appStyle.barContainer),
                title = {
                    Column {
                        Text("Teacher Mode", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Create, edit, publish & share Hindi content", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("teacher_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        },
        floatingActionButton = {
            if (selectedTab in 0..2) {
                FloatingActionButton(
                    onClick = {
                        when (selectedTab) {
                            0 -> {
                                editingLesson = null
                                showLessonDialog = true
                            }
                            1 -> {
                                editingVocab = null
                                showVocabDialog = true
                            }
                            2 -> {
                                editingQuiz = null
                                showQuizDialog = true
                            }
                        }
                    },
                    modifier = Modifier.testTag("teacher_fab_add")
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Add new content")
                }
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            PrimaryTabRow(selectedTabIndex = selectedTab) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Lessons") })
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Words") })
                Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("Quizzes") })
                Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }, text = { Text("Share") })
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp)
                            .clip(RoundedCornerShape(20.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_teacher_desk_1797446872421),
                            contentDescription = stringResource(R.string.cd_teacher_banner),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Brush.horizontalGradient(listOf(Color(0xCC0D3B36), Color(0x440D3B36))))
                        )
                        Column(
                            modifier = Modifier.align(Alignment.CenterStart).padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "Hindi Mitra Studio",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${allLessons.size} Lessons • ${allVocab.size} Words • ${allQuizzes.size} Quizzes",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFD8FFF8)
                            )
                        }
                    }
                }

                when (selectedTab) {
                    0 -> {
                        items(allLessons, key = { it.id }) { lesson ->
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = "L${lesson.levelNumber} • ${lesson.category}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = if (lesson.isPublished) SuccessGreen.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant
                                            ) {
                                                Text(
                                                    text = if (lesson.isPublished) "Published" else "Draft",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = if (lesson.isPublished) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                        Text(lesson.titleHindi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                        Text("${lesson.titleEnglish} • ${lesson.titleTamil}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Row {
                                        IconButton(onClick = { onSaveLesson(lesson.copy(isPublished = !lesson.isPublished)) }) {
                                            Icon(
                                                imageVector = if (lesson.isPublished) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                                contentDescription = "Toggle Publish"
                                            )
                                        }
                                        IconButton(onClick = {
                                            editingLesson = lesson
                                            showLessonDialog = true
                                        }) {
                                            Icon(Icons.Filled.Edit, contentDescription = "Edit lesson")
                                        }
                                        IconButton(onClick = { onDeleteLesson(lesson.id) }) {
                                            Icon(Icons.Filled.Delete, contentDescription = "Delete lesson", tint = ErrorCrimson)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    1 -> {
                        items(allVocab, key = { it.id }) { word ->
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text("${word.hindi} (${word.transliteration})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                        Text("தமிழ்: ${word.tamil} • EN: ${word.english}", style = MaterialTheme.typography.bodySmall)
                                        if (word.audioUri.isNotBlank()) {
                                            Text("Custom audio attached", style = MaterialTheme.typography.labelSmall, color = SuccessGreen)
                                        }
                                    }
                                    Row {
                                        IconButton(onClick = {
                                            editingVocab = word
                                            showVocabDialog = true
                                        }) {
                                            Icon(Icons.Filled.Edit, contentDescription = "Edit word")
                                        }
                                        IconButton(onClick = { onDeleteVocab(word.id) }) {
                                            Icon(Icons.Filled.Delete, contentDescription = "Delete word", tint = ErrorCrimson)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    2 -> {
                        items(allQuizzes, key = { it.id }) { quiz ->
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text("L${quiz.levelNumber} • ${quiz.questionType}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                        Text(quiz.promptEnglish.ifBlank { quiz.promptHindi }, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                                        Text("Answer: ${quiz.correctAnswer}", style = MaterialTheme.typography.bodySmall, color = SuccessGreen)
                                    }
                                    Row {
                                        IconButton(onClick = {
                                            editingQuiz = quiz
                                            showQuizDialog = true
                                        }) {
                                            Icon(Icons.Filled.Edit, contentDescription = "Edit quiz")
                                        }
                                        IconButton(onClick = { onDeleteQuiz(quiz.id) }) {
                                            Icon(Icons.Filled.Delete, contentDescription = "Delete quiz", tint = ErrorCrimson)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    3 -> {
                        item {
                            Card(
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text("Export Curriculum & Vocabulary", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Text(
                                        "Save your lessons, vocabulary, and quizzes to JSON or CSV so you can back them up, edit in spreadsheets, or share with students and fellow teachers.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                                        Button(
                                            onClick = { exportJsonLauncher.launch("hindi_mitra_curriculum.json") },
                                            modifier = Modifier.weight(1f).testTag("teacher_export_json_btn")
                                        ) {
                                            Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text("Export JSON")
                                        }
                                        FilledTonalButton(
                                            onClick = { exportCsvLauncher.launch("hindi_mitra_vocab.csv") },
                                            modifier = Modifier.weight(1f).testTag("teacher_export_csv_btn")
                                        ) {
                                            Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text("Export CSV")
                                        }
                                    }
                                }
                            }
                        }

                        item {
                            Card(
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text("Import Lessons & Word Lists", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Text(
                                        "Import a Hindi Mitra JSON package or a CSV file (columns: level, category, hindi, transliteration, tamil, english, exampleHindi, exampleTamil, exampleEnglish).",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                                        OutlinedButton(
                                            onClick = { importJsonLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) },
                                            modifier = Modifier.weight(1f).testTag("teacher_import_json_btn")
                                        ) {
                                            Icon(Icons.Filled.Upload, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text("Import JSON")
                                        }
                                        OutlinedButton(
                                            onClick = { importCsvLauncher.launch(arrayOf("text/csv", "text/comma-separated-values", "text/plain", "*/*")) },
                                            modifier = Modifier.weight(1f).testTag("teacher_import_csv_btn")
                                        ) {
                                            Icon(Icons.Filled.Upload, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text("Import CSV")
                                        }
                                    }
                                }
                            }
                        }

                        item {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("Offline Storage Ready", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(
                                        "All teacher lessons, words, audio links, and quizzes are saved immediately in the local offline Room database and work even without internet.",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showLessonDialog) {
        TeacherLessonDialog(
            initial = editingLesson,
            onDismiss = { showLessonDialog = false },
            onSave = {
                onSaveLesson(it)
                showLessonDialog = false
            }
        )
    }

    if (showVocabDialog) {
        TeacherVocabDialog(
            initial = editingVocab,
            lessons = allLessons,
            onDismiss = { showVocabDialog = false },
            onSave = {
                onSaveVocab(it)
                showVocabDialog = false
            }
        )
    }

    if (showQuizDialog) {
        TeacherQuizDialog(
            initial = editingQuiz,
            lessons = allLessons,
            onDismiss = { showQuizDialog = false },
            onSave = {
                onSaveQuiz(it)
                showQuizDialog = false
            }
        )
    }
}

@Composable
private fun TeacherLessonDialog(
    initial: LessonEntity?,
    onDismiss: () -> Unit,
    onSave: (LessonEntity) -> Unit
) {
    var level by remember { mutableIntStateOf(initial?.levelNumber ?: 1) }
    var category by remember { mutableStateOf(initial?.category ?: "Custom Lesson") }
    var titleHindi by remember { mutableStateOf(initial?.titleHindi ?: "") }
    var titleTranslit by remember { mutableStateOf(initial?.titleTranslit ?: "") }
    var titleTamil by remember { mutableStateOf(initial?.titleTamil ?: "") }
    var titleEnglish by remember { mutableStateOf(initial?.titleEnglish ?: "") }
    var grammarTamil by remember { mutableStateOf(initial?.grammarNoteTamil ?: "") }
    var grammarEnglish by remember { mutableStateOf(initial?.grammarNoteEnglish ?: "") }
    var isPublished by remember { mutableStateOf(initial?.isPublished ?: true) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "Create New Lesson" else "Edit Lesson") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Select Level:", style = MaterialTheme.typography.labelMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    for (l in 1..6) {
                        FilterChip(selected = level == l, onClick = { level = l }, label = { Text("L$l") })
                    }
                }
                OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = titleHindi, onValueChange = { titleHindi = it }, label = { Text("Hindi Title (हिंदी शीर्षक)*") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = titleTranslit, onValueChange = { titleTranslit = it }, label = { Text("Pronunciation (Transliteration)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = titleTamil, onValueChange = { titleTamil = it }, label = { Text("Tamil Title (தமிழ் தலைப்பு)*") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = titleEnglish, onValueChange = { titleEnglish = it }, label = { Text("English Title*") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = grammarTamil, onValueChange = { grammarTamil = it }, label = { Text("Grammar Explanation (Tamil)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = grammarEnglish, onValueChange = { grammarEnglish = it }, label = { Text("Grammar Explanation (English)") }, modifier = Modifier.fillMaxWidth())
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text("Publish to Students")
                    Switch(checked = isPublished, onCheckedChange = { isPublished = it })
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (titleHindi.isNotBlank() && titleEnglish.isNotBlank()) {
                        onSave(
                            (initial ?: LessonEntity(
                                levelNumber = level,
                                chapterOrder = 10,
                                category = category,
                                titleHindi = titleHindi,
                                titleTranslit = titleTranslit,
                                titleTamil = titleTamil,
                                titleEnglish = titleEnglish,
                                descriptionTamil = titleTamil,
                                descriptionEnglish = titleEnglish,
                                grammarNoteTamil = grammarTamil,
                                grammarNoteEnglish = grammarEnglish
                            )).copy(
                                levelNumber = level,
                                category = category.ifBlank { "Teacher Lesson" },
                                titleHindi = titleHindi.trim(),
                                titleTranslit = titleTranslit.trim(),
                                titleTamil = titleTamil.trim(),
                                titleEnglish = titleEnglish.trim(),
                                grammarNoteTamil = grammarTamil.trim(),
                                grammarNoteEnglish = grammarEnglish.trim(),
                                isPublished = isPublished,
                                isTeacherCreated = true
                            )
                        )
                    }
                },
                enabled = titleHindi.isNotBlank() && titleEnglish.isNotBlank()
            ) {
                Text("Save Lesson")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
private fun TeacherVocabDialog(
    initial: VocabItemEntity?,
    lessons: List<LessonEntity>,
    onDismiss: () -> Unit,
    onSave: (VocabItemEntity) -> Unit
) {
    val context = LocalContext.current
    var selectedLessonId by remember { mutableLongStateOf(initial?.lessonId ?: lessons.firstOrNull()?.id ?: 1L) }
    var level by remember { mutableIntStateOf(initial?.levelNumber ?: 1) }
    var category by remember { mutableStateOf(initial?.category ?: "Custom") }
    var hindi by remember { mutableStateOf(initial?.hindi ?: "") }
    var translit by remember { mutableStateOf(initial?.transliteration ?: "") }
    var tamil by remember { mutableStateOf(initial?.tamil ?: "") }
    var english by remember { mutableStateOf(initial?.english ?: "") }
    var exampleHindi by remember { mutableStateOf(initial?.exampleHindi ?: "") }
    var exampleTamil by remember { mutableStateOf(initial?.exampleTamil ?: "") }
    var exampleEnglish by remember { mutableStateOf(initial?.exampleEnglish ?: "") }
    var audioUri by remember { mutableStateOf(initial?.audioUri ?: "") }

    val pickAudioLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let {
            runCatching {
                context.contentResolver.takePersistableUriPermission(it, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            audioUri = it.toString()
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "Add Hindi Vocabulary" else "Edit Vocabulary") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Level:", style = MaterialTheme.typography.labelMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    for (l in 1..6) {
                        FilterChip(selected = level == l, onClick = {
                            level = l
                            lessons.firstOrNull { it.levelNumber == l }?.let { selectedLessonId = it.id }
                        }, label = { Text("L$l") })
                    }
                }
                OutlinedTextField(value = hindi, onValueChange = { hindi = it }, label = { Text("Hindi Word (हिंदी)*") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = translit, onValueChange = { translit = it }, label = { Text("Transliteration (Pronunciation)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = tamil, onValueChange = { tamil = it }, label = { Text("Tamil Meaning (தமிழ்)*") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = english, onValueChange = { english = it }, label = { Text("English Meaning*") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = exampleHindi, onValueChange = { exampleHindi = it }, label = { Text("Example Sentence (Hindi)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = exampleTamil, onValueChange = { exampleTamil = it }, label = { Text("Example (Tamil)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = exampleEnglish, onValueChange = { exampleEnglish = it }, label = { Text("Example (English)") }, modifier = Modifier.fillMaxWidth())

                OutlinedButton(
                    onClick = { pickAudioLauncher.launch(arrayOf("audio/*")) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Filled.AudioFile, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (audioUri.isBlank()) "Attach Custom Audio Recording (Optional)" else "Audio Attached ✓ (Tap to Change)")
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (hindi.isNotBlank() && english.isNotBlank()) {
                        onSave(
                            (initial ?: VocabItemEntity(
                                lessonId = selectedLessonId,
                                levelNumber = level,
                                category = category,
                                hindi = hindi,
                                transliteration = translit,
                                tamil = tamil,
                                english = english,
                                exampleHindi = exampleHindi,
                                exampleTranslit = "",
                                exampleTamil = exampleTamil,
                                exampleEnglish = exampleEnglish
                            )).copy(
                                lessonId = selectedLessonId,
                                levelNumber = level,
                                category = category.ifBlank { "Teacher Vocab" },
                                hindi = hindi.trim(),
                                transliteration = translit.trim(),
                                tamil = tamil.trim(),
                                english = english.trim(),
                                exampleHindi = exampleHindi.trim(),
                                exampleTamil = exampleTamil.trim(),
                                exampleEnglish = exampleEnglish.trim(),
                                audioUri = audioUri,
                                isTeacherCreated = true
                            )
                        )
                    }
                },
                enabled = hindi.isNotBlank() && english.isNotBlank()
            ) {
                Text("Save Word")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
private fun TeacherQuizDialog(
    initial: QuizQuestionEntity?,
    lessons: List<LessonEntity>,
    onDismiss: () -> Unit,
    onSave: (QuizQuestionEntity) -> Unit
) {
    var level by remember { mutableIntStateOf(initial?.levelNumber ?: 1) }
    var promptHindi by remember { mutableStateOf(initial?.promptHindi ?: "") }
    var promptTamil by remember { mutableStateOf(initial?.promptTamil ?: "") }
    var promptEnglish by remember { mutableStateOf(initial?.promptEnglish ?: "") }
    var optionsText by remember { mutableStateOf(initial?.optionsPipe?.replace("|", ", ") ?: "") }
    var correctAnswer by remember { mutableStateOf(initial?.correctAnswer ?: "") }
    var explanationTamil by remember { mutableStateOf(initial?.explanationTamil ?: "") }
    var explanationEnglish by remember { mutableStateOf(initial?.explanationEnglish ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "Create Quiz Question" else "Edit Quiz Question") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    for (l in 1..6) {
                        FilterChip(selected = level == l, onClick = { level = l }, label = { Text("L$l") })
                    }
                }
                OutlinedTextField(value = promptHindi, onValueChange = { promptHindi = it }, label = { Text("Hindi Word/Sentence") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = promptEnglish, onValueChange = { promptEnglish = it }, label = { Text("Question (English)*") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = promptTamil, onValueChange = { promptTamil = it }, label = { Text("Question (Tamil)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optionsText, onValueChange = { optionsText = it }, label = { Text("Options (comma separated)*") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = correctAnswer, onValueChange = { correctAnswer = it }, label = { Text("Correct Answer (exact match)*") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = explanationEnglish, onValueChange = { explanationEnglish = it }, label = { Text("Explanation (English)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = explanationTamil, onValueChange = { explanationTamil = it }, label = { Text("Explanation (Tamil)") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val opts = optionsText.split(",").map { it.trim() }.filter { it.isNotEmpty() }.toMutableList()
                    if (correctAnswer.trim().isNotEmpty() && !opts.contains(correctAnswer.trim())) {
                        opts.add(0, correctAnswer.trim())
                    }
                    val lessonId = lessons.firstOrNull { it.levelNumber == level }?.id ?: 1L
                    onSave(
                        (initial ?: QuizQuestionEntity(
                            lessonId = lessonId,
                            levelNumber = level,
                            questionType = "MCQ",
                            promptHindi = promptHindi,
                            promptTranslit = "",
                            promptTamil = promptTamil,
                            promptEnglish = promptEnglish,
                            optionsPipe = opts.joinToString("|"),
                            correctAnswer = correctAnswer.trim(),
                            explanationTamil = explanationTamil,
                            explanationEnglish = explanationEnglish
                        )).copy(
                            lessonId = lessonId,
                            levelNumber = level,
                            promptHindi = promptHindi.trim(),
                            promptTamil = promptTamil.trim(),
                            promptEnglish = promptEnglish.trim(),
                            optionsPipe = opts.joinToString("|"),
                            correctAnswer = correctAnswer.trim(),
                            explanationTamil = explanationTamil.trim(),
                            explanationEnglish = explanationEnglish.trim(),
                            isTeacherCreated = true
                        )
                    )
                },
                enabled = promptEnglish.isNotBlank() && correctAnswer.isNotBlank()
            ) {
                Text("Save Quiz")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
