package com.example.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Extension
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.data.model.PracticeMode
import com.example.ui.screens.CurriculumScreen
import com.example.ui.screens.DictionaryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.PracticeActivityScreen
import com.example.ui.screens.PracticeHubScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.StoriesAndConversationsScreen
import com.example.ui.screens.TeacherDashboardScreen
import com.example.data.model.ExplanationLanguage
import com.example.ui.components.LanguageTogglePill
import com.example.ui.components.ThemePickerBottomSheet
import com.example.ui.theme.HindiMitraBackdrop
import com.example.ui.theme.HindiMitraTheme
import com.example.ui.theme.LocalHindiMitraStyle
import com.example.viewmodel.HindiMitraViewModel

object Routes {
    const val HOME = "home"
    const val LEARN = "learn/{level}"
    const val LESSON_DETAIL = "lesson/{lessonId}"
    const val PRACTICE = "practice"
    const val PRACTICE_RUN = "practice_run/{mode}/{level}/{lessonId}"
    const val STORIES = "stories"
    const val DICTIONARY = "dictionary"
    const val PROGRESS = "progress"
    const val TEACHER = "teacher"
    const val SETTINGS = "settings"

    fun learn(level: Int = 0) = "learn/$level"
    fun lessonDetail(lessonId: Long) = "lesson/$lessonId"
    fun practiceRun(mode: PracticeMode, level: Int = 0, lessonId: Long = 0L) =
        "practice_run/${mode.name}/$level/$lessonId"
}

private data class KidNavTab(
    val route: String,
    val matchPrefix: String,
    val labelEnglish: String,
    val labelTamil: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val kidNavTabs = listOf(
    KidNavTab(Routes.HOME, Routes.HOME, "Home", "முகப்பு", Icons.Filled.Home, Icons.Outlined.Home),
    KidNavTab(Routes.learn(0), "learn/", "Levels", "நிலைகள்", Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    KidNavTab(Routes.PRACTICE, Routes.PRACTICE, "Games", "விளையாட்டு", Icons.Filled.Extension, Icons.Outlined.Extension),
    KidNavTab(Routes.STORIES, Routes.STORIES, "Stories", "கதைகள்", Icons.Filled.AutoStories, Icons.Outlined.AutoStories)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HindiMitraApp(viewModel: HindiMitraViewModel) {
    val context = LocalContext.current
    val preferences by viewModel.preferences.collectAsStateWithLifecycle()
    val publishedLessons by viewModel.publishedLessons.collectAsStateWithLifecycle()
    val allLessons by viewModel.allLessons.collectAsStateWithLifecycle()
    val allVocab by viewModel.allVocab.collectAsStateWithLifecycle()
    val allQuizzes by viewModel.allQuizzes.collectAsStateWithLifecycle()
    val allConversations by viewModel.allConversations.collectAsStateWithLifecycle()
    val allStories by viewModel.allStories.collectAsStateWithLifecycle()
    val progress by viewModel.userProgress.collectAsStateWithLifecycle()
    val achievements by viewModel.achievements.collectAsStateWithLifecycle()
    val ttsState by viewModel.ttsState.collectAsStateWithLifecycle()
    val recorderState by viewModel.recorderState.collectAsStateWithLifecycle()
    val toastMessage by viewModel.toastMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(toastMessage) {
        toastMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.consumeToast()
        }
    }

    HindiMitraTheme(
        themeMode = preferences.themeMode,
        accentPalette = preferences.accentPalette,
        fontSizeScale = preferences.fontSizeScale,
        highContrast = preferences.highContrastMode
    ) {
        if (!preferences.onboardingCompleted) {
            OnboardingScreen(
                ttsState = ttsState,
                onSpeakSample = { viewModel.ttsManager.speak("नमस्ते दोस्त! हिंदी मित्र में आपका स्वागत है।", "onboarding_namaste") },
                onContinue = { lang -> viewModel.completeOnboarding(lang) }
            )
            return@HindiMitraTheme
        }

        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route ?: Routes.HOME

        val isTopLevel = currentRoute == Routes.HOME ||
            currentRoute.startsWith("learn/") ||
            currentRoute == Routes.PRACTICE ||
            currentRoute == Routes.STORIES

        fun navigateTopLevel(route: String) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }

        var showParentMenu by remember { mutableStateOf(false) }
        var showThemePicker by remember { mutableStateOf(false) }
        val appStyle = LocalHindiMitraStyle.current
        val isTamil = preferences.explanationLanguage == ExplanationLanguage.TAMIL

        HindiMitraBackdrop {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 640.dp

                Scaffold(
                    containerColor = Color.Transparent,
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                    topBar = {
                        if (isTopLevel) {
                            TopAppBar(
                                colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = appStyle.barContainer,
                                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                                    actionIconContentColor = MaterialTheme.colorScheme.onSurface
                                ),
                                title = {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Image(
                                            painter = painterResource(id = R.drawable.ic_hindi_mitra_emblem),
                                            contentDescription = "Hindi Mitra",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.size(34.dp).clip(CircleShape)
                                        )
                                        Text(
                                            text = stringResource(R.string.app_name),
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.ExtraBold,
                                            maxLines = 1
                                        )
                                    }
                                },
                                actions = {
                                    LanguageTogglePill(
                                        language = preferences.explanationLanguage,
                                        onSelect = { viewModel.setExplanationLanguage(it) }
                                    )
                                    IconButton(
                                        onClick = { navController.navigate(Routes.DICTIONARY) },
                                        modifier = Modifier.testTag("top_dictionary_btn")
                                    ) {
                                        Icon(Icons.Filled.Search, contentDescription = "Search Dictionary")
                                    }
                                    Box {
                                        IconButton(
                                            onClick = { showParentMenu = true },
                                            modifier = Modifier.testTag("top_menu_btn")
                                        ) {
                                            Icon(Icons.Filled.MoreVert, contentDescription = "Menu and Settings")
                                        }
                                        DropdownMenu(
                                            expanded = showParentMenu,
                                            onDismissRequest = { showParentMenu = false }
                                        ) {
                                            DropdownMenuItem(
                                                text = { Text(if (isTamil) "முன்னேற்றம் & கோப்பைகள்" else "Progress & Trophies") },
                                                leadingIcon = { Icon(Icons.Filled.EmojiEvents, contentDescription = null) },
                                                onClick = {
                                                    showParentMenu = false
                                                    navController.navigate(Routes.PROGRESS)
                                                },
                                                modifier = Modifier.testTag("top_progress_btn")
                                            )
                                            DropdownMenuItem(
                                                text = { Text(if (isTamil) "தீம் & நிறங்கள்" else "Themes & Colors") },
                                                leadingIcon = { Icon(Icons.Filled.Palette, contentDescription = null) },
                                                onClick = {
                                                    showParentMenu = false
                                                    showThemePicker = true
                                                },
                                                modifier = Modifier.testTag("top_theme_picker_btn")
                                            )
                                            DropdownMenuItem(
                                                text = { Text(if (isTamil) "ஆசிரியர் தளம்" else "Teacher Mode") },
                                                leadingIcon = { Icon(Icons.Filled.School, contentDescription = null) },
                                                onClick = {
                                                    showParentMenu = false
                                                    navController.navigate(Routes.TEACHER)
                                                },
                                                modifier = Modifier.testTag("top_teacher_btn")
                                            )
                                            DropdownMenuItem(
                                                text = { Text(if (isTamil) "அமைப்புகள்" else "Settings") },
                                                leadingIcon = { Icon(Icons.Filled.Settings, contentDescription = null) },
                                                onClick = {
                                                    showParentMenu = false
                                                    navController.navigate(Routes.SETTINGS)
                                                },
                                                modifier = Modifier.testTag("top_settings_btn")
                                            )
                                        }
                                    }
                                }
                            )
                        }
                    },
                    bottomBar = {
                        if (isTopLevel && !useRail) {
                            NavigationBar(
                                containerColor = appStyle.barContainer,
                                tonalElevation = 0.dp
                            ) {
                                kidNavTabs.forEach { tab ->
                                    val selected = currentRoute == tab.route ||
                                        (tab.matchPrefix.endsWith("/") && currentRoute.startsWith(tab.matchPrefix))
                                    val tabLabel = if (isTamil) tab.labelTamil else tab.labelEnglish
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { navigateTopLevel(tab.route) },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.primary,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                        ),
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                contentDescription = tabLabel,
                                                modifier = Modifier.size(24.dp)
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = tabLabel,
                                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                                maxLines = 1
                                            )
                                        },
                                        modifier = Modifier.testTag("nav_tab_${tab.matchPrefix.trimEnd('/')}")
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                        if (isTopLevel && useRail) {
                            NavigationRail(
                                containerColor = appStyle.barContainer,
                                modifier = Modifier.fillMaxHeight()
                            ) {
                                kidNavTabs.forEach { tab ->
                                    val selected = currentRoute == tab.route ||
                                        (tab.matchPrefix.endsWith("/") && currentRoute.startsWith(tab.matchPrefix))
                                    val tabLabel = if (isTamil) tab.labelTamil else tab.labelEnglish
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { navigateTopLevel(tab.route) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                contentDescription = tabLabel
                                            )
                                        },
                                        label = { Text(tabLabel) }
                                    )
                                }
                            }
                        }

                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        NavHost(
                            navController = navController,
                            startDestination = Routes.HOME
                        ) {
                            composable(Routes.HOME) {
                                HomeScreen(
                                    lessons = publishedLessons,
                                    vocab = allVocab,
                                    progress = progress,
                                    achievements = achievements,
                                    preferences = preferences,
                                    ttsState = ttsState,
                                    todayKey = viewModel.todayKey(),
                                    onSpeak = { text, id ->
                                        viewModel.ttsManager.setSpeechRate(preferences.speechRate)
                                        viewModel.ttsManager.speak(text, id)
                                    },
                                    onSpeakSlow = { text, id ->
                                        viewModel.ttsManager.setSpeechRate(0.5f)
                                        viewModel.ttsManager.speak(text, id)
                                    },
                                    onInstallHindiVoice = { viewModel.ttsManager.openInstallHindiVoiceIntent(context) },
                                    onRecheckVoice = { viewModel.ttsManager.refreshHindiVoiceStatus() },
                                    onOpenLevel = { lvl -> navController.navigate(Routes.learn(lvl)) },
                                    onOpenLesson = { id -> navController.navigate(Routes.lessonDetail(id)) },
                                    onStartPractice = { mode -> navController.navigate(Routes.practiceRun(mode)) },
                                    onOpenStories = { navigateTopLevel(Routes.STORIES) },
                                    onOpenDictionary = { navController.navigate(Routes.DICTIONARY) },
                                    onOpenProgress = { navController.navigate(Routes.PROGRESS) }
                                )
                            }

                            composable(
                                route = Routes.LEARN,
                                arguments = listOf(navArgument("level") { type = NavType.IntType; defaultValue = 0 })
                            ) { entry ->
                                val level = entry.arguments?.getInt("level") ?: 0
                                CurriculumScreen(
                                    initialLevel = level,
                                    lessons = publishedLessons,
                                    preferences = preferences,
                                    ttsState = ttsState,
                                    onSpeak = { text, id -> viewModel.ttsManager.speak(text, id) },
                                    onOpenLesson = { id -> navController.navigate(Routes.lessonDetail(id)) }
                                )
                            }

                            composable(
                                route = Routes.LESSON_DETAIL,
                                arguments = listOf(navArgument("lessonId") { type = NavType.LongType })
                            ) { entry ->
                                val lessonId = entry.arguments?.getLong("lessonId") ?: 1L
                                val lesson = publishedLessons.firstOrNull { it.id == lessonId }
                                    ?: allLessons.firstOrNull { it.id == lessonId }
                                val vocabItems = allVocab.filter { it.lessonId == lessonId }
                                LessonDetailScreen(
                                    lesson = lesson,
                                    vocabItems = vocabItems,
                                    preferences = preferences,
                                    ttsState = ttsState,
                                    recorderState = recorderState,
                                    onBack = { navController.popBackStack() },
                                    onMarkStudied = { viewModel.markLessonStudied(it) },
                                    onToggleCompleted = { id, done -> viewModel.toggleLessonCompleted(id, done) },
                                    onToggleFavorite = { id, fav -> viewModel.toggleVocabFavorite(id, fav) },
                                    onToggleLearned = { id, learned -> viewModel.toggleVocabLearned(id, learned) },
                                    onSpeak = { text, id, uri ->
                                        viewModel.ttsManager.setSpeechRate(preferences.speechRate)
                                        viewModel.ttsManager.speak(text, id, uri)
                                    },
                                    onSpeakSlow = { text, id ->
                                        viewModel.ttsManager.setSpeechRate(0.5f)
                                        viewModel.ttsManager.speak(text, id)
                                    },
                                    onPlayAll = { queue -> viewModel.ttsManager.speakQueue(queue) },
                                    onPauseAudio = { viewModel.ttsManager.pause() },
                                    onResumeAudio = { viewModel.ttsManager.resume() },
                                    onStopAudio = { viewModel.ttsManager.stop() },
                                    onRepeatLast = { viewModel.ttsManager.repeatLast() },
                                    onToggleRepeatMode = { viewModel.ttsManager.toggleRepeatMode() },
                                    onToggleSpeed = {
                                        val nextRate = if (ttsState.speechRate <= 0.7f) 1.0f else 0.5f
                                        viewModel.setSpeechRate(nextRate)
                                    },
                                    onStartRecording = { viewModel.recorder.startRecording() },
                                    onStopRecording = { viewModel.recorder.stopRecording() },
                                    onPlayRecording = { viewModel.recorder.playRecording() },
                                    onStopPlayback = { viewModel.recorder.stopPlayback() },
                                    onLaunchPractice = { mode, lid ->
                                        navController.navigate(Routes.practiceRun(mode, level = 0, lessonId = lid))
                                    }
                                )
                            }

                            composable(Routes.PRACTICE) {
                                PracticeHubScreen(
                                    preferences = preferences,
                                    onSpeakCheer = { text -> viewModel.ttsManager.speak(text, "games_mascot_cheer") },
                                    onStartActivity = { mode, lvl ->
                                        navController.navigate(Routes.practiceRun(mode, level = lvl, lessonId = 0L))
                                    }
                                )
                            }

                            composable(
                                route = Routes.PRACTICE_RUN,
                                arguments = listOf(
                                    navArgument("mode") { type = NavType.StringType },
                                    navArgument("level") { type = NavType.IntType; defaultValue = 0 },
                                    navArgument("lessonId") { type = NavType.LongType; defaultValue = 0L }
                                )
                            ) { entry ->
                                val modeName = entry.arguments?.getString("mode") ?: PracticeMode.MULTIPLE_CHOICE.name
                                val mode = runCatching { PracticeMode.valueOf(modeName) }.getOrDefault(PracticeMode.MULTIPLE_CHOICE)
                                val level = entry.arguments?.getInt("level") ?: 0
                                val lessonId = entry.arguments?.getLong("lessonId") ?: 0L
                                PracticeActivityScreen(
                                    mode = mode,
                                    levelFilter = level,
                                    lessonFilterId = lessonId,
                                    allVocab = allVocab,
                                    allQuizzes = allQuizzes,
                                    preferences = preferences,
                                    ttsState = ttsState,
                                    recorderState = recorderState,
                                    onBack = { navController.popBackStack() },
                                    onSpeak = { text, id ->
                                        viewModel.ttsManager.setSpeechRate(preferences.speechRate)
                                        viewModel.ttsManager.speak(text, id)
                                    },
                                    onSpeakSlow = { text, id ->
                                        viewModel.ttsManager.setSpeechRate(0.5f)
                                        viewModel.ttsManager.speak(text, id)
                                    },
                                    onMarkVocabLearned = { id, learned -> viewModel.toggleVocabLearned(id, learned) },
                                    onRecordQuizOutcome = { ok, topic, isDaily ->
                                        viewModel.recordQuizOutcome(ok, topic, isDaily)
                                    },
                                    onStartRecording = { viewModel.recorder.startRecording() },
                                    onStopRecording = { viewModel.recorder.stopRecording() },
                                    onPlayRecording = { viewModel.recorder.playRecording() },
                                    onStopPlayback = { viewModel.recorder.stopPlayback() }
                                )
                            }

                            composable(Routes.STORIES) {
                                StoriesAndConversationsScreen(
                                    conversations = allConversations,
                                    stories = allStories,
                                    allVocab = allVocab,
                                    preferences = preferences,
                                    ttsState = ttsState,
                                    onSpeak = { text, id -> viewModel.ttsManager.speak(text, id) },
                                    onPlayQueue = { q -> viewModel.ttsManager.speakQueue(q) },
                                    onPauseAudio = { viewModel.ttsManager.pause() },
                                    onResumeAudio = { viewModel.ttsManager.resume() },
                                    onStopAudio = { viewModel.ttsManager.stop() },
                                    onRepeatLast = { viewModel.ttsManager.repeatLast() },
                                    onToggleRepeatMode = { viewModel.ttsManager.toggleRepeatMode() },
                                    onToggleSpeed = {
                                        val nextRate = if (ttsState.speechRate <= 0.7f) 1.0f else 0.5f
                                        viewModel.setSpeechRate(nextRate)
                                    },
                                    onMarkConversationPracticed = {
                                        viewModel.markConversationPracticed(it)
                                        viewModel.showToast("Conversation practiced! बहुत अच्छा!")
                                    },
                                    onMarkStoryRead = {
                                        viewModel.markStoryRead(it)
                                        viewModel.showToast("Story completed! शाबाश!")
                                    }
                                )
                            }

                            composable(Routes.DICTIONARY) {
                                DictionaryScreen(
                                    allVocab = allVocab,
                                    preferences = preferences,
                                    ttsState = ttsState,
                                    onBack = { navController.popBackStack() },
                                    onSpeak = { text, id, uri -> viewModel.ttsManager.speak(text, id, uri) },
                                    onToggleFavorite = { id, fav -> viewModel.toggleVocabFavorite(id, fav) }
                                )
                            }

                            composable(Routes.PROGRESS) {
                                ProgressScreen(
                                    lessons = publishedLessons,
                                    vocab = allVocab,
                                    progress = progress,
                                    achievements = achievements,
                                    preferences = preferences,
                                    onBack = { navController.popBackStack() },
                                    onPracticeTopic = { mode -> navController.navigate(Routes.practiceRun(mode)) }
                                )
                            }

                            composable(Routes.TEACHER) {
                                TeacherDashboardScreen(
                                    allLessons = allLessons,
                                    allVocab = allVocab,
                                    allQuizzes = allQuizzes,
                                    onBack = { navController.popBackStack() },
                                    onSaveLesson = { viewModel.saveTeacherLesson(it) },
                                    onDeleteLesson = { viewModel.deleteTeacherLesson(it) },
                                    onSaveVocab = { viewModel.saveTeacherVocab(it) },
                                    onDeleteVocab = { viewModel.deleteTeacherVocab(it) },
                                    onSaveQuiz = { viewModel.saveTeacherQuiz(it) },
                                    onDeleteQuiz = { viewModel.deleteTeacherQuiz(it) },
                                    onExportToUri = { uri, asCsv -> viewModel.exportContentToUri(uri, asCsv) },
                                    onImportFromUri = { uri, asCsv -> viewModel.importContentFromUri(uri, asCsv) }
                                )
                            }

                            composable(Routes.SETTINGS) {
                                SettingsScreen(
                                    preferences = preferences,
                                    ttsState = ttsState,
                                    offlineStatsSummary = "${publishedLessons.size} Lessons, ${allVocab.size} Words, ${allConversations.size} Dialogues, ${allStories.size} Stories ready offline",
                                    onBack = { navController.popBackStack() },
                                    onLanguageChange = { viewModel.setExplanationLanguage(it) },
                                    onThemeChange = { viewModel.setThemeMode(it) },
                                    onAccentChange = { viewModel.setAccentPalette(it) },
                                    onFontScaleChange = { viewModel.setFontSizeScale(it) },
                                    onSpeechRateChange = { viewModel.setSpeechRate(it) },
                                    onSelectVoice = { viewModel.selectVoice(it) },
                                    onTestAudio = {
                                        viewModel.ttsManager.speak("नमस्ते! हिंदी मित्र में आपका स्वागत है।", "settings_test")
                                    },
                                    onInstallHindiVoice = { viewModel.ttsManager.openInstallHindiVoiceIntent(context) },
                                    onRecheckVoices = { viewModel.ttsManager.refreshHindiVoiceStatus() },
                                    onReminderChange = { enabled, h, m -> viewModel.setDailyReminder(enabled, h, m) },
                                    onHighContrastChange = { viewModel.setHighContrastMode(it) },
                                    onShowTransliterationChange = { viewModel.setShowTransliteration(it) },
                                    onResetProgress = { viewModel.resetLearningProgress() }
                                )
                            }
                        }
                    }
                }
            }
            }

            if (showThemePicker) {
                ThemePickerBottomSheet(
                    currentTheme = preferences.themeMode,
                    currentAccent = preferences.accentPalette,
                    onSelectTheme = { viewModel.setThemeMode(it) },
                    onSelectAccent = { viewModel.setAccentPalette(it) },
                    onDismiss = { showThemePicker = false }
                )
            }
        }
    }
}
