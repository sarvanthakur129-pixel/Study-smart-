package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Icon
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.local.StudentPreferences
import com.example.data.local.StudyDatabase
import com.example.data.repository.DemoAiTeacherRepository
import com.example.data.repository.StudyRepository
import com.example.model.AppScreen
import com.example.model.AppTab
import com.example.ui.components.FirebaseAndGeminiSetupDialog
import com.example.ui.screens.ActiveTestScreen
import com.example.ui.screens.AdminPanelScreen
import com.example.ui.screens.AiTeacherScreen
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.ClassAndSubjectSetupScreen
import com.example.ui.screens.FormulaLibraryScreen
import com.example.ui.screens.GlobalSearchScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PhotoSolverScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.StudyHubScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.screens.TestCenterScreen
import com.example.ui.screens.TimetableScreen
import com.example.ui.screens.VideoLessonsScreen
import com.example.ui.theme.BrightLavender
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.StudySmartTheme
import com.example.viewmodel.StudySmartViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContent {
            StudySmartTheme {
                StudySmartAppRoot()
            }
        }
    }
}

@Composable
fun StudySmartAppRoot() {
    val viewModel: StudySmartViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY])
                val db = StudyDatabase.getInstance(app)
                val prefs = StudentPreferences(app)
                val repo = StudyRepository(db.studyDao(), prefs)
                val aiRepo = DemoAiTeacherRepository()
                StudySmartViewModel(repo, aiRepo)
            }
        }
    )

    val showSplash by viewModel.showSplash.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val classFilter by viewModel.studyClassFilter.collectAsStateWithLifecycle()
    val streamFilter by viewModel.studyStreamFilter.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val aiUiState by viewModel.aiUiState.collectAsStateWithLifecycle()
    val selectedPhotoUri by viewModel.selectedPhotoUri.collectAsStateWithLifecycle()
    val photoSolverState by viewModel.photoSolverState.collectAsStateWithLifecycle()
    val showSetupGuide by viewModel.showSetupGuideDialog.collectAsStateWithLifecycle()
    val snackbarMsg by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(snackbarMsg) {
        if (snackbarMsg != null) {
            snackbarHostState.showSnackbar(snackbarMsg!!)
            viewModel.clearMessage()
        }
    }

    if (showSplash) {
        SplashScreen(onFinished = { viewModel.finishSplash() })
        return
    }

    Box(modifier = Modifier.fillMaxSize()) {
        when (val screen = currentScreen) {
            AppScreen.MainTabs -> {
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val useRail = maxWidth >= 600.dp

                    Scaffold(
                        containerColor = MaterialTheme.colorScheme.background,
                        contentWindowInsets = WindowInsets.safeDrawing,
                        snackbarHost = { SnackbarHost(snackbarHostState) },
                        bottomBar = {
                            if (!useRail) {
                                NavigationBar(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    tonalElevation = 4.dp
                                ) {
                                    AppTab.entries.forEach { tab ->
                                        val selected = selectedTab == tab
                                        val icon = when (tab) {
                                            AppTab.HOME -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
                                            AppTab.STUDY -> if (selected) Icons.AutoMirrored.Filled.MenuBook else Icons.AutoMirrored.Outlined.MenuBook
                                            AppTab.TEST -> if (selected) Icons.Filled.Quiz else Icons.Outlined.Quiz
                                            AppTab.TIMETABLE -> if (selected) Icons.Filled.CalendarMonth else Icons.Outlined.CalendarMonth
                                            AppTab.PROFILE -> if (selected) Icons.Filled.Person else Icons.Outlined.Person
                                        }
                                        NavigationBarItem(
                                            selected = selected,
                                            onClick = { viewModel.selectTab(tab) },
                                            icon = { Icon(icon, contentDescription = tab.labelHi) },
                                            label = { Text(tab.labelHi, maxLines = 1) },
                                            colors = NavigationBarItemDefaults.colors(
                                                selectedIconColor = Color.White,
                                                selectedTextColor = BrightLavender,
                                                indicatorColor = RoyalPurple,
                                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                            ),
                                            modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                                        )
                                    }
                                }
                            }
                        }
                    ) { innerPadding ->
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            if (useRail) {
                                NavigationRail(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    modifier = Modifier.fillMaxHeight()
                                ) {
                                    AppTab.entries.forEach { tab ->
                                        val selected = selectedTab == tab
                                        val icon = when (tab) {
                                            AppTab.HOME -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
                                            AppTab.STUDY -> if (selected) Icons.AutoMirrored.Filled.MenuBook else Icons.AutoMirrored.Outlined.MenuBook
                                            AppTab.TEST -> if (selected) Icons.Filled.Quiz else Icons.Outlined.Quiz
                                            AppTab.TIMETABLE -> if (selected) Icons.Filled.CalendarMonth else Icons.Outlined.CalendarMonth
                                            AppTab.PROFILE -> if (selected) Icons.Filled.Person else Icons.Outlined.Person
                                        }
                                        NavigationRailItem(
                                            selected = selected,
                                            onClick = { viewModel.selectTab(tab) },
                                            icon = { Icon(icon, contentDescription = tab.labelHi) },
                                            label = { Text(tab.labelHi) }
                                        )
                                    }
                                }
                            }

                            Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                                when (selectedTab) {
                                    AppTab.HOME -> HomeScreen(
                                        state = uiState,
                                        onNavigate = { viewModel.navigateTo(it) },
                                        onSelectTab = { viewModel.selectTab(it) },
                                        onOpenChapter = { viewModel.openChapter(it) },
                                        onToggleTimetableDone = { viewModel.toggleTimetableCompleted(it) },
                                        onOpenSetupGuide = { viewModel.openSetupGuide(true) }
                                    )
                                    AppTab.STUDY -> StudyHubScreen(
                                        state = uiState,
                                        classFilter = classFilter,
                                        streamFilter = streamFilter,
                                        onFilterChange = { c, s -> viewModel.setStudyFilters(c, s) },
                                        onNavigate = { viewModel.navigateTo(it) },
                                        onOpenSubject = { viewModel.navigateTo(AppScreen.SubjectDetail(it)) }
                                    )
                                    AppTab.TEST -> TestCenterScreen(
                                        state = uiState,
                                        onStartTest = { viewModel.navigateTo(AppScreen.ActiveTest(it)) }
                                    )
                                    AppTab.TIMETABLE -> TimetableScreen(
                                        sessions = uiState.timetable,
                                        onToggleComplete = { viewModel.toggleTimetableCompleted(it) },
                                        onUpsertSession = { viewModel.upsertTimetableSession(it) },
                                        onDeleteSession = { viewModel.deleteTimetableSession(it) }
                                    )
                                    AppTab.PROFILE -> ProfileScreen(
                                        state = uiState,
                                        onNavigate = { viewModel.navigateTo(it) },
                                        onOpenChapter = { viewModel.openChapter(it) },
                                        onToggleAdminRole = { viewModel.setAdminRole(it) },
                                        onOpenSetupGuide = { viewModel.openSetupGuide(true) },
                                        onResetDemo = { viewModel.resetDemoSession() }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            AppScreen.ClassSetup -> ClassAndSubjectSetupScreen(
                currentProfile = uiState.profile,
                allSubjects = uiState.subjects,
                onBack = { viewModel.popBack() },
                onSave = { name, cls, st, subs -> viewModel.saveStudentProfile(name, cls, st, subs) }
            )

            is AppScreen.SubjectDetail -> SubjectDetailScreen(
                subjectId = screen.subjectId,
                state = uiState,
                onBack = { viewModel.popBack() },
                onOpenChapter = { viewModel.openChapter(it) }
            )

            is AppScreen.ChapterDetail -> ChapterDetailScreen(
                chapterId = screen.chapterId,
                state = uiState,
                onBack = { viewModel.popBack() },
                onToggleComplete = { viewModel.toggleChapterCompleted(it) },
                onToggleBookmark = { viewModel.toggleChapterBookmarked(it) },
                onStartChapterTest = { testId -> viewModel.navigateTo(AppScreen.ActiveTest(testId)) }
            )

            AppScreen.AiTeacher -> AiTeacherScreen(
                classNumber = uiState.profile.classNumber,
                messages = chatMessages,
                aiUiState = aiUiState,
                isLiveGeminiEnabled = viewModel.isLiveGeminiEnabled,
                onAsk = { viewModel.askAiTeacher(it) },
                onClearChat = { viewModel.clearChat() },
                onOpenSetupGuide = { viewModel.openSetupGuide(true) },
                onBack = { viewModel.popBack() }
            )

            AppScreen.PhotoSolver -> PhotoSolverScreen(
                classNumber = uiState.profile.classNumber,
                selectedUri = selectedPhotoUri,
                solverState = photoSolverState,
                isLiveGeminiEnabled = viewModel.isLiveGeminiEnabled,
                onPhotoSelected = { viewModel.selectPhotoForSolver(it) },
                onSolvePhoto = { hint, unclear -> viewModel.analyzePhotoQuestion(hint, unclear) },
                onOpenSetupGuide = { viewModel.openSetupGuide(true) },
                onBack = { viewModel.popBack() }
            )

            AppScreen.FormulaLibrary -> FormulaLibraryScreen(
                formulas = uiState.formulas,
                onBack = { viewModel.popBack() }
            )

            AppScreen.VideoLessons -> VideoLessonsScreen(
                videos = uiState.videos,
                classNumber = uiState.profile.classNumber,
                onBack = { viewModel.popBack() }
            )

            is AppScreen.ActiveTest -> ActiveTestScreen(
                test = uiState.tests.find { it.id == screen.testId },
                onSubmitResult = { t, score, spent -> viewModel.recordTestResult(t, score, spent) },
                onBack = { viewModel.popBack() }
            )

            AppScreen.AdminPanel -> AdminPanelScreen(
                state = uiState,
                onAddChapter = { sub, cls, num, tHi, tEn, intro, notes, sum ->
                    viewModel.adminAddChapter(sub, cls, num, tHi, tEn, intro, notes, sum)
                },
                onToggleChapterPublish = { viewModel.adminToggleChapterPublished(it) },
                onToggleSubjectVisibility = { viewModel.adminToggleSubjectVisibility(it) },
                onAddMcq = { ch, sub, cls, q, opts, idx, exp ->
                    viewModel.adminAddMcq(ch, sub, cls, q, opts, idx, exp)
                },
                onAddVideo = { cls, subId, subHi, chId, chHi, tHi, desc, dur, url ->
                    viewModel.adminAddVideo(cls, subId, subHi, chId, chHi, tHi, desc, dur, url)
                },
                onAddAnnouncement = { t, m, tag -> viewModel.adminAddAnnouncement(t, m, tag) },
                onDeleteAnnouncement = { viewModel.adminDeleteAnnouncement(it) },
                onBack = { viewModel.popBack() }
            )

            AppScreen.GlobalSearch -> GlobalSearchScreen(
                query = searchQuery,
                state = uiState,
                onQueryChange = { viewModel.updateSearchQuery(it) },
                onOpenSubject = { viewModel.navigateTo(AppScreen.SubjectDetail(it)) },
                onOpenChapter = { viewModel.openChapter(it) },
                onOpenFormulas = { viewModel.navigateTo(AppScreen.FormulaLibrary) },
                onBack = { viewModel.popBack() }
            )
        }

        if (showSetupGuide) {
            FirebaseAndGeminiSetupDialog(onDismiss = { viewModel.openSetupGuide(false) })
        }
    }
}
