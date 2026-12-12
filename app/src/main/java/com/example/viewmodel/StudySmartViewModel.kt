package com.example.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.curriculum.UpBoardCatalog
import com.example.data.local.ChapterProgressEntity
import com.example.data.local.StudentPreferences
import com.example.data.local.TestResultEntity
import com.example.data.repository.AiTeacherRepository
import com.example.data.repository.StudyRepository
import com.example.model.AiChatMessage
import com.example.model.AnnouncementItem
import com.example.model.AppScreen
import com.example.model.AppTab
import com.example.model.ChapterContent
import com.example.model.FormulaItem
import com.example.model.PhotoSolutionResult
import com.example.model.StudentProfile
import com.example.model.SubjectItem
import com.example.model.TestDefinition
import com.example.model.TimetableSession
import com.example.model.VideoLessonItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface AiUiState {
    data object Idle : AiUiState
    data object Loading : AiUiState
    data class Error(val message: String) : AiUiState
}

sealed interface PhotoSolverUiState {
    data object Idle : PhotoSolverUiState
    data object Analyzing : PhotoSolverUiState
    data class Solved(val result: PhotoSolutionResult) : PhotoSolverUiState
    data class Error(val message: String) : PhotoSolverUiState
}

data class StudyDashboardUiState(
    val profile: StudentProfile = StudentProfile(),
    val isOnboarded: Boolean = false,
    val subjects: List<SubjectItem> = emptyList(),
    val chapters: List<ChapterContent> = emptyList(),
    val chapterProgress: Map<String, ChapterProgressEntity> = emptyMap(),
    val tests: List<TestDefinition> = emptyList(),
    val testResults: List<TestResultEntity> = emptyList(),
    val timetable: List<TimetableSession> = emptyList(),
    val formulas: List<FormulaItem> = UpBoardCatalog.formulas,
    val videos: List<VideoLessonItem> = emptyList(),
    val announcements: List<AnnouncementItem> = emptyList()
)

class StudySmartViewModel(
    private val repository: StudyRepository,
    private val aiRepository: AiTeacherRepository
) : ViewModel() {

    val isLiveGeminiEnabled: Boolean get() = aiRepository.isLiveGeminiEnabled

    private val _showSplash = MutableStateFlow(true)
    val showSplash: StateFlow<Boolean> = _showSplash.asStateFlow()

    private val _selectedTab = MutableStateFlow(AppTab.HOME)
    val selectedTab: StateFlow<AppTab> = _selectedTab.asStateFlow()

    private val _backStack = MutableStateFlow<List<AppScreen>>(listOf(AppScreen.MainTabs))
    val currentScreen: StateFlow<AppScreen> = _backStack
        .combine(MutableStateFlow(Unit)) { stack, _ -> stack.lastOrNull() ?: AppScreen.MainTabs }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), AppScreen.MainTabs)

    private val _studyClassFilter = MutableStateFlow<Int?>(null)
    val studyClassFilter: StateFlow<Int?> = _studyClassFilter.asStateFlow()

    private val _studyStreamFilter = MutableStateFlow<String?>(null)
    val studyStreamFilter: StateFlow<String?> = _studyStreamFilter.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _chatMessages = MutableStateFlow(
        listOf(
            AiChatMessage(
                id = "welcome",
                isFromUser = false,
                text = "नमस्ते! मैं आपका STUDY SMART AI शिक्षक हूँ। आप UP Board कक्षा 9 से 12 के विज्ञान, गणित, हिंदी, English या सामाजिक विज्ञान से कोई भी प्रश्न पूछ सकते हैं।\n\nमैं आपको सरल हिंदी में चरण-दर-चरण उत्तर, उदाहरण और अभ्यास प्रश्न दूँगा।",
                followUpSuggestions = listOf(
                    "गुप्त ऊष्मा क्या है?",
                    "न्यूटन का द्वितीय नियम समझाओ",
                    "पाइथागोरस प्रमेय उदाहरण सहित",
                    "Tense सरल हिंदी में बताओ"
                ),
                isDemoNotice = true
            )
        )
    )
    val chatMessages: StateFlow<List<AiChatMessage>> = _chatMessages.asStateFlow()

    private val _aiUiState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val aiUiState: StateFlow<AiUiState> = _aiUiState.asStateFlow()

    private val _selectedPhotoUri = MutableStateFlow<Uri?>(null)
    val selectedPhotoUri: StateFlow<Uri?> = _selectedPhotoUri.asStateFlow()

    private val _photoSolverState = MutableStateFlow<PhotoSolverUiState>(PhotoSolverUiState.Idle)
    val photoSolverState: StateFlow<PhotoSolverUiState> = _photoSolverState.asStateFlow()

    private val _showSetupGuideDialog = MutableStateFlow(false)
    val showSetupGuideDialog: StateFlow<Boolean> = _showSetupGuideDialog.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    val uiState: StateFlow<StudyDashboardUiState> = combine(
        repository.studentProfile,
        repository.isOnboarded,
        repository.subjects,
        repository.allChapters,
        repository.chapterProgress
    ) { profile, onboarded, subjects, chapters, progressList ->
        StudyDashboardUiState(
            profile = profile,
            isOnboarded = onboarded,
            subjects = subjects,
            chapters = chapters,
            chapterProgress = progressList.associateBy { it.chapterId }
        )
    }.combine(
        combine(
            repository.tests,
            repository.testResults,
            repository.timetableSessions,
            repository.videos,
            repository.announcements
        ) { tests, results, timetable, videos, announcements ->
            listOf(tests, results, timetable, videos, announcements)
        }
    ) { base, extra ->
        @Suppress("UNCHECKED_CAST")
        base.copy(
            tests = extra[0] as List<TestDefinition>,
            testResults = extra[1] as List<TestResultEntity>,
            timetable = extra[2] as List<TimetableSession>,
            videos = extra[3] as List<VideoLessonItem>,
            announcements = extra[4] as List<AnnouncementItem>
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = StudyDashboardUiState()
    )

    init {
        viewModelScope.launch {
            repository.seedInitialDemoDataIfEmpty()
        }
    }

    fun finishSplash() {
        _showSplash.value = false
    }

    fun selectTab(tab: AppTab) {
        _selectedTab.value = tab
        _backStack.value = listOf(AppScreen.MainTabs)
    }

    fun navigateTo(screen: AppScreen) {
        _backStack.value = _backStack.value + screen
    }

    fun popBack(): Boolean {
        val current = _backStack.value
        return if (current.size > 1) {
            _backStack.value = current.dropLast(1)
            true
        } else {
            false
        }
    }

    fun openChapter(chapterId: String) {
        viewModelScope.launch {
            repository.markChapterOpened(chapterId)
        }
        navigateTo(AppScreen.ChapterDetail(chapterId))
    }

    fun toggleChapterCompleted(chapterId: String) {
        viewModelScope.launch {
            repository.toggleChapterCompleted(chapterId)
        }
    }

    fun toggleChapterBookmarked(chapterId: String) {
        viewModelScope.launch {
            repository.toggleChapterBookmarked(chapterId)
        }
    }

    fun setStudyFilters(classNum: Int?, streamId: String?) {
        _studyClassFilter.value = classNum
        _studyStreamFilter.value = streamId
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun saveStudentProfile(
        name: String,
        classNumber: Int,
        streamId: String,
        selectedSubjectIds: Set<String>
    ) {
        viewModelScope.launch {
            val current = uiState.value.profile
            val resolvedSubjects = selectedSubjectIds.ifEmpty {
                StudentPreferences.defaultSubjectSelection(classNumber, streamId)
            }
            repository.saveProfile(
                current.copy(
                    name = name.ifBlank { "विद्यार्थी" },
                    classNumber = classNumber,
                    streamId = streamId,
                    selectedSubjectIds = resolvedSubjects
                )
            )
            _studyClassFilter.value = classNumber
            _studyStreamFilter.value = streamId
            _snackbarMessage.value = "प्रोफ़ाइल और विषय संयोजन सहेजा गया!"
        }
    }

    fun setAdminRole(enabled: Boolean) {
        viewModelScope.launch {
            repository.setAdminRole(enabled)
            _snackbarMessage.value = if (enabled) "डेमो एडमिन मोड सक्रिय किया गया" else "छात्र मोड सक्रिय किया गया"
        }
    }

    fun resetDemoSession() {
        viewModelScope.launch {
            repository.resetProfileToDemo()
            _studyClassFilter.value = null
            _studyStreamFilter.value = null
            _selectedTab.value = AppTab.HOME
            _backStack.value = listOf(AppScreen.MainTabs)
            _snackbarMessage.value = "डेमो सत्र रीसेट किया गया"
        }
    }

    fun askAiTeacher(question: String, subjectHint: String? = null) {
        val trimmed = question.trim()
        if (trimmed.isBlank()) return
        val userMsg = AiChatMessage(
            id = "u_${System.currentTimeMillis()}",
            isFromUser = true,
            text = trimmed
        )
        _chatMessages.value = _chatMessages.value + userMsg
        _aiUiState.value = AiUiState.Loading
        viewModelScope.launch {
            try {
                val reply = aiRepository.askTeacher(
                    question = trimmed,
                    classNumber = uiState.value.profile.classNumber,
                    subjectHint = subjectHint
                )
                val botMsg = AiChatMessage(
                    id = "a_${System.currentTimeMillis()}",
                    isFromUser = false,
                    text = reply,
                    followUpSuggestions = listOf(
                        "इसका एक और उदाहरण दें",
                        "परीक्षा के लिए महत्वपूर्ण बिंदु बताएँ"
                    ),
                    isDemoNotice = !aiRepository.isLiveGeminiEnabled
                )
                _chatMessages.value = _chatMessages.value + botMsg
                _aiUiState.value = AiUiState.Idle
            } catch (e: Exception) {
                _aiUiState.value = AiUiState.Error(e.localizedMessage ?: "उत्तर लाने में त्रुटि हुई")
            }
        }
    }

    fun clearChat() {
        _chatMessages.value = _chatMessages.value.take(1)
    }

    fun selectPhotoForSolver(uri: Uri?) {
        _selectedPhotoUri.value = uri
        _photoSolverState.value = PhotoSolverUiState.Idle
    }

    fun analyzePhotoQuestion(extraHint: String, simulateUnclear: Boolean = false) {
        val uri = _selectedPhotoUri.value ?: return
        _photoSolverState.value = PhotoSolverUiState.Analyzing
        viewModelScope.launch {
            try {
                val result = aiRepository.solveQuestionFromPhoto(
                    imageUri = uri,
                    extraHint = extraHint,
                    classNumber = uiState.value.profile.classNumber,
                    simulateUnclear = simulateUnclear
                )
                _photoSolverState.value = PhotoSolverUiState.Solved(result)
            } catch (e: Exception) {
                _photoSolverState.value = PhotoSolverUiState.Error(
                    e.localizedMessage ?: "फोटो विश्लेषण में त्रुटि हुई"
                )
            }
        }
    }

    // Timetable CRUD
    fun upsertTimetableSession(session: TimetableSession) {
        viewModelScope.launch {
            repository.upsertTimetableSession(session)
            _snackbarMessage.value = "समय-सारणी अपडेट की गई"
        }
    }

    fun toggleTimetableCompleted(session: TimetableSession) {
        viewModelScope.launch {
            repository.upsertTimetableSession(session.copy(isCompleted = !session.isCompleted))
        }
    }

    fun deleteTimetableSession(id: Long) {
        viewModelScope.launch {
            repository.deleteTimetableSession(id)
            _snackbarMessage.value = "सत्र हटाया गया"
        }
    }

    // Test Submission
    fun recordTestResult(
        test: TestDefinition,
        correctCount: Int,
        timeSpentSeconds: Int
    ) {
        viewModelScope.launch {
            repository.saveTestResult(
                testId = test.id,
                testTitle = test.titleHi,
                categoryName = test.category.labelHi,
                totalQuestions = test.questions.size,
                correctCount = correctCount,
                timeSpentSeconds = timeSpentSeconds
            )
        }
    }

    // Admin Operations
    fun adminAddChapter(
        subjectId: String,
        classNumber: Int,
        chapterNumber: Int,
        titleHi: String,
        titleEn: String,
        introduction: String,
        notesBody: String,
        revisionSummary: String
    ) {
        viewModelScope.launch {
            repository.addCustomChapter(
                subjectId, classNumber, chapterNumber, titleHi, titleEn,
                introduction, notesBody, revisionSummary
            )
            _snackbarMessage.value = "नया अध्याय जोड़ा गया!"
        }
    }

    fun adminToggleChapterPublished(chapterId: String) {
        viewModelScope.launch {
            repository.toggleChapterPublished(chapterId)
        }
    }

    fun adminToggleSubjectVisibility(subjectId: String) {
        viewModelScope.launch {
            repository.toggleSubjectVisibility(subjectId)
        }
    }

    fun adminAddMcq(
        chapterId: String,
        subjectId: String,
        classNumber: Int,
        question: String,
        options: List<String>,
        correctIndex: Int,
        explanationHi: String
    ) {
        viewModelScope.launch {
            repository.addCustomMcq(chapterId, subjectId, classNumber, question, options, correctIndex, explanationHi)
            _snackbarMessage.value = "MCQ प्रश्न जोड़ा गया!"
        }
    }

    fun adminAddVideo(
        classNumber: Int,
        subjectId: String,
        subjectNameHi: String,
        chapterId: String,
        chapterTitleHi: String,
        titleHi: String,
        descriptionHi: String,
        durationText: String,
        youtubeUrl: String
    ) {
        viewModelScope.launch {
            repository.addCustomVideo(
                classNumber, subjectId, subjectNameHi, chapterId, chapterTitleHi,
                titleHi, descriptionHi, durationText, youtubeUrl
            )
            _snackbarMessage.value = "वीडियो लिंक जोड़ा गया!"
        }
    }

    fun adminAddAnnouncement(titleHi: String, messageHi: String, tagHi: String) {
        viewModelScope.launch {
            repository.addAnnouncement(titleHi, messageHi, tagHi)
            _snackbarMessage.value = "नई सूचना प्रकाशित की गई!"
        }
    }

    fun adminDeleteAnnouncement(id: Long) {
        viewModelScope.launch {
            repository.deleteAnnouncement(id)
        }
    }

    fun openSetupGuide(open: Boolean) {
        _showSetupGuideDialog.value = open
    }

    fun showMessage(msg: String) {
        _snackbarMessage.value = msg
    }

    fun clearMessage() {
        _snackbarMessage.value = null
    }
}
