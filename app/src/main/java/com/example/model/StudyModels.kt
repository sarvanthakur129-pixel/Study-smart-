package com.example.model

enum class BoardClass(
    val number: Int,
    val labelHi: String,
    val hasStreams: Boolean
) {
    CLASS_9(9, "कक्षा 9", false),
    CLASS_10(10, "कक्षा 10", false),
    CLASS_11(11, "कक्षा 11", true),
    CLASS_12(12, "कक्षा 12", true);

    companion object {
        fun fromNumber(num: Int): BoardClass = entries.firstOrNull { it.number == num } ?: CLASS_9
    }
}

enum class AcademicStream(
    val id: String,
    val labelHi: String,
    val subtitleHi: String
) {
    GENERAL("general", "सामान्य (कक्षा 9–10)", "हाईस्कूल विषय संयोजन"),
    SCIENCE("science", "विज्ञान (Science)", "भौतिकी, रसायन, गणित / जीव विज्ञान"),
    ARTS("arts", "कला (Arts)", "इतिहास, भूगोल, राजनीति विज्ञान, अर्थशास्त्र"),
    COMMERCE("commerce", "वाणिज्य (Commerce)", "लेखाशास्त्र, व्यवसाय अध्ययन, अर्थशास्त्र");

    companion object {
        fun fromId(id: String): AcademicStream = entries.firstOrNull { it.id == id } ?: GENERAL
    }
}

data class SubjectItem(
    val id: String,
    val classNumber: Int,
    val streamId: String,
    val nameHi: String,
    val nameEn: String,
    val codeLabel: String,
    val isCompulsory: Boolean,
    val isPublished: Boolean = true,
    val descriptionHi: String,
    val verificationNote: String = "UPMSP पाठ्यक्रम संदर्भ"
)

data class DefinitionItem(
    val term: String,
    val meaningHi: String
)

data class SolvedQuestionItem(
    val question: String,
    val answer: String,
    val steps: List<String> = emptyList()
)

data class McqQuestion(
    val id: String,
    val chapterId: String,
    val subjectId: String,
    val classNumber: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationHi: String,
    val isDemo: Boolean = true
)

data class DiagramSpec(
    val title: String,
    val caption: String,
    val type: DiagramType
)

enum class DiagramType {
    STATES_OF_MATTER,
    DISTANCE_TIME_GRAPH,
    PLANT_ANIMAL_CELL,
    RIGHT_TRIANGLE_PYTHAGORAS,
    NONE
}

data class ChapterContent(
    val id: String,
    val subjectId: String,
    val classNumber: Int,
    val chapterNumber: Int,
    val titleHi: String,
    val titleEn: String,
    val syllabusReference: String,
    val verificationStatus: VerificationStatus,
    val isContentReady: Boolean,
    val isPublished: Boolean = true,
    val introduction: String = "",
    val learningObjectives: List<String> = emptyList(),
    val simpleHindiNotes: List<String> = emptyList(),
    val definitions: List<DefinitionItem> = emptyList(),
    val examples: List<String> = emptyList(),
    val solvedQuestions: List<SolvedQuestionItem> = emptyList(),
    val shortQuestions: List<SolvedQuestionItem> = emptyList(),
    val longQuestions: List<SolvedQuestionItem> = emptyList(),
    val quickRevisionPoints: List<String> = emptyList(),
    val diagramSpec: DiagramSpec? = null,
    val formulaIds: List<String> = emptyList(),
    val mcqs: List<McqQuestion> = emptyList(),
    val isDemo: Boolean = true
)

enum class VerificationStatus(val badgeHi: String) {
    SYLLABUS_ALIGNED("UPMSP पाठ्यक्रम आधारित (डेमो नोट्स)"),
    NEEDS_VERIFICATION("सत्यापन आवश्यक"),
    COMING_SOON("कंटेंट जल्द उपलब्ध होगा")
}

data class FormulaItem(
    val id: String,
    val classNumber: Int,
    val subjectId: String,
    val subjectNameHi: String,
    val chapterTitleHi: String,
    val titleHi: String,
    val expression: String,
    val symbolsAndUnits: List<String>,
    val exampleHi: String,
    val isDemo: Boolean = true
)

data class VideoLessonItem(
    val id: String,
    val classNumber: Int,
    val subjectId: String,
    val subjectNameHi: String,
    val chapterId: String,
    val chapterTitleHi: String,
    val titleHi: String,
    val descriptionHi: String,
    val durationText: String?,
    val youtubeUrl: String?, // Null unless verified/added by admin — never invented!
    val isPublished: Boolean = true
)

data class TestDefinition(
    val id: String,
    val titleHi: String,
    val category: TestCategory,
    val classNumber: Int,
    val subjectId: String?,
    val chapterId: String?,
    val durationMinutes: Int,
    val questions: List<McqQuestion>,
    val disclaimerHi: String = "अभ्यास टेस्ट (डेमो) — यह आधिकारिक बोर्ड पेपर नहीं है।"
)

enum class TestCategory(val labelHi: String) {
    CHAPTER("अध्याय-वार टेस्ट"),
    SUBJECT("विषय-वार टेस्ट"),
    FULL_MOCK("पूर्ण पाठ्यक्रम मॉक टेस्ट")
}

data class TimetableSession(
    val id: Long = 0L,
    val dayOfWeek: Int, // 1 = सोम .. 7 = रवि
    val timeSlot: String,
    val subjectName: String,
    val topic: String,
    val isBreak: Boolean = false,
    val isCompleted: Boolean = false,
    val isDemo: Boolean = true
)

data class AnnouncementItem(
    val id: Long = 0L,
    val titleHi: String,
    val messageHi: String,
    val tagHi: String,
    val timestampMillis: Long = System.currentTimeMillis(),
    val isPublished: Boolean = true
)

data class StudentProfile(
    val name: String = "आरव शर्मा (डेमो)",
    val boardName: String = "UP Board (UPMSP)",
    val classNumber: Int = 9,
    val streamId: String = "general",
    val selectedSubjectIds: Set<String> = emptySet(),
    val isAdminRoleEnabled: Boolean = false
)

data class AiChatMessage(
    val id: String,
    val isFromUser: Boolean,
    val text: String,
    val followUpSuggestions: List<String> = emptyList(),
    val isDemoNotice: Boolean = false
)

data class PhotoSolutionResult(
    val detectedTopic: String,
    val stepsHindi: List<String>,
    val finalAnswer: String,
    val isUnclearWarning: Boolean = false,
    val isDemoMode: Boolean = true
)

enum class AppTab(val labelHi: String) {
    HOME("होम"),
    STUDY("अध्ययन"),
    TEST("टेस्ट"),
    TIMETABLE("टाइमटेबल"),
    PROFILE("प्रोफ़ाइल")
}

sealed interface AppScreen {
    data object MainTabs : AppScreen
    data object ClassSetup : AppScreen
    data class SubjectDetail(val subjectId: String) : AppScreen
    data class ChapterDetail(val chapterId: String) : AppScreen
    data object AiTeacher : AppScreen
    data object PhotoSolver : AppScreen
    data object FormulaLibrary : AppScreen
    data object VideoLessons : AppScreen
    data class ActiveTest(val testId: String) : AppScreen
    data object AdminPanel : AppScreen
    data object GlobalSearch : AppScreen
}
