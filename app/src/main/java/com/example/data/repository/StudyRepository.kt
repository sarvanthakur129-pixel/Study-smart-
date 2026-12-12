package com.example.data.repository

import com.example.data.curriculum.UpBoardCatalog
import com.example.data.local.AnnouncementEntity
import com.example.data.local.ChapterProgressEntity
import com.example.data.local.CustomChapterEntity
import com.example.data.local.CustomMcqEntity
import com.example.data.local.CustomVideoEntity
import com.example.data.local.StudentPreferences
import com.example.data.local.StudyDao
import com.example.data.local.TestResultEntity
import com.example.data.local.TimetableSessionEntity
import com.example.model.AnnouncementItem
import com.example.model.ChapterContent
import com.example.model.FormulaItem
import com.example.model.McqQuestion
import com.example.model.StudentProfile
import com.example.model.SubjectItem
import com.example.model.TestDefinition
import com.example.model.TimetableSession
import com.example.model.VerificationStatus
import com.example.model.VideoLessonItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class StudyRepository(
    private val dao: StudyDao,
    private val prefs: StudentPreferences
) {
    val studentProfile: Flow<StudentProfile> = prefs.profileFlow
    val isOnboarded: Flow<Boolean> = prefs.isOnboardedFlow
    val chapterProgress: Flow<List<ChapterProgressEntity>> = dao.observeChapterProgress()
    val testResults: Flow<List<TestResultEntity>> = dao.observeTestResults()

    val subjects: Flow<List<SubjectItem>> = prefs.disabledSubjectIdsFlow.map { disabled ->
        UpBoardCatalog.subjects.map { it.copy(isPublished = it.id !in disabled) }
    }

    val allChapters: Flow<List<ChapterContent>> = combine(
        dao.observeCustomChapters(),
        dao.observeCustomMcqs(),
        prefs.unpublishedChapterIdsFlow
    ) { customChapters, customMcqs, unpublishedIds ->
        val mcqsByChapter = customMcqs.groupBy { it.chapterId }.mapValues { (_, list) ->
            list.map {
                McqQuestion(
                    id = "custom_mcq_${it.id}",
                    chapterId = it.chapterId,
                    subjectId = it.subjectId,
                    classNumber = it.classNumber,
                    question = it.question,
                    options = listOf(it.optionA, it.optionB, it.optionC, it.optionD),
                    correctIndex = it.correctIndex.coerceIn(0, 3),
                    explanationHi = it.explanationHi,
                    isDemo = false
                )
            }
        }

        val baseMerged = UpBoardCatalog.builtInChapters.map { ch ->
            val extraMcqs = mcqsByChapter[ch.id].orEmpty()
            ch.copy(
                mcqs = ch.mcqs + extraMcqs,
                isPublished = ch.id !in unpublishedIds
            )
        }

        val customMapped = customChapters.map { cc ->
            ChapterContent(
                id = cc.id,
                subjectId = cc.subjectId,
                classNumber = cc.classNumber,
                chapterNumber = cc.chapterNumber,
                titleHi = cc.titleHi,
                titleEn = cc.titleEn,
                syllabusReference = "एडमिन द्वारा जोड़ा गया अध्याय (सत्यापन आवश्यक)",
                verificationStatus = VerificationStatus.NEEDS_VERIFICATION,
                isContentReady = true,
                isPublished = cc.isPublished && cc.id !in unpublishedIds,
                introduction = cc.introduction,
                simpleHindiNotes = cc.notesBody.lines().filter { it.isNotBlank() },
                quickRevisionPoints = cc.revisionSummary.lines().filter { it.isNotBlank() },
                mcqs = mcqsByChapter[cc.id].orEmpty(),
                isDemo = false
            )
        }

        baseMerged + customMapped
    }

    val tests: Flow<List<TestDefinition>> = allChapters.map { chapters ->
        UpBoardCatalog.buildTests(chapters.filter { it.isPublished })
    }

    val formulas: List<FormulaItem> = UpBoardCatalog.formulas

    val videos: Flow<List<VideoLessonItem>> = dao.observeCustomVideos().map { customVideos ->
        val mapped = customVideos.map { cv ->
            VideoLessonItem(
                id = "custom_vid_${cv.id}",
                classNumber = cv.classNumber,
                subjectId = cv.subjectId,
                subjectNameHi = cv.subjectNameHi,
                chapterId = cv.chapterId,
                chapterTitleHi = cv.chapterTitleHi,
                titleHi = cv.titleHi,
                descriptionHi = cv.descriptionHi,
                durationText = cv.durationText.ifBlank { null },
                youtubeUrl = cv.youtubeUrl.ifBlank { null },
                isPublished = cv.isPublished
            )
        }
        mapped + UpBoardCatalog.defaultVideos
    }

    val timetableSessions: Flow<List<TimetableSession>> = dao.observeAllTimetableSessions().map { list ->
        list.map {
            TimetableSession(
                id = it.id,
                dayOfWeek = it.dayOfWeek,
                timeSlot = it.timeSlot,
                subjectName = it.subjectName,
                topic = it.topic,
                isBreak = it.isBreak,
                isCompleted = it.isCompleted,
                isDemo = it.isDemo
            )
        }
    }

    val announcements: Flow<List<AnnouncementItem>> = dao.observeAnnouncements().map { list ->
        list.map {
            AnnouncementItem(
                id = it.id,
                titleHi = it.titleHi,
                messageHi = it.messageHi,
                tagHi = it.tagHi,
                timestampMillis = it.timestampMillis,
                isPublished = it.isPublished
            )
        }
    }

    suspend fun seedInitialDemoDataIfEmpty() {
        if (dao.getTimetableCount() == 0) {
            dao.insertAllTimetableSessions(
                UpBoardCatalog.defaultTimetable.map {
                    TimetableSessionEntity(
                        dayOfWeek = it.dayOfWeek,
                        timeSlot = it.timeSlot,
                        subjectName = it.subjectName,
                        topic = it.topic,
                        isBreak = it.isBreak,
                        isCompleted = it.isCompleted,
                        isDemo = true
                    )
                }
            )
        }
        if (dao.getAnnouncementsCount() == 0) {
            dao.insertAllAnnouncements(
                UpBoardCatalog.defaultAnnouncements.map {
                    AnnouncementEntity(
                        titleHi = it.titleHi,
                        messageHi = it.messageHi,
                        tagHi = it.tagHi,
                        timestampMillis = it.timestampMillis,
                        isPublished = it.isPublished
                    )
                }
            )
        }
    }

    suspend fun saveProfile(profile: StudentProfile) = prefs.saveProfile(profile)
    suspend fun setAdminRole(enabled: Boolean) = prefs.setAdminRole(enabled)
    suspend fun resetProfileToDemo() = prefs.resetProfileToDemo()

    suspend fun markChapterOpened(chapterId: String) {
        val existing = dao.getChapterProgress(chapterId)
        dao.upsertChapterProgress(
            existing?.copy(lastOpenedMillis = System.currentTimeMillis())
                ?: ChapterProgressEntity(chapterId = chapterId)
        )
    }

    suspend fun toggleChapterCompleted(chapterId: String) {
        val existing = dao.getChapterProgress(chapterId)
        dao.upsertChapterProgress(
            existing?.copy(isCompleted = !existing.isCompleted, lastOpenedMillis = System.currentTimeMillis())
                ?: ChapterProgressEntity(chapterId = chapterId, isCompleted = true)
        )
    }

    suspend fun toggleChapterBookmarked(chapterId: String) {
        val existing = dao.getChapterProgress(chapterId)
        dao.upsertChapterProgress(
            existing?.copy(isBookmarked = !existing.isBookmarked, lastOpenedMillis = System.currentTimeMillis())
                ?: ChapterProgressEntity(chapterId = chapterId, isBookmarked = true)
        )
    }

    suspend fun upsertTimetableSession(session: TimetableSession) {
        val entity = TimetableSessionEntity(
            id = session.id,
            dayOfWeek = session.dayOfWeek,
            timeSlot = session.timeSlot,
            subjectName = session.subjectName,
            topic = session.topic,
            isBreak = session.isBreak,
            isCompleted = session.isCompleted,
            isDemo = session.isDemo
        )
        if (session.id == 0L) dao.insertTimetableSession(entity) else dao.updateTimetableSession(entity)
    }

    suspend fun deleteTimetableSession(id: Long) = dao.deleteTimetableSessionById(id)

    suspend fun saveTestResult(
        testId: String,
        testTitle: String,
        categoryName: String,
        totalQuestions: Int,
        correctCount: Int,
        timeSpentSeconds: Int
    ) {
        dao.insertTestResult(
            TestResultEntity(
                testId = testId,
                testTitle = testTitle,
                categoryName = categoryName,
                totalQuestions = totalQuestions,
                correctCount = correctCount,
                timeSpentSeconds = timeSpentSeconds
            )
        )
    }

    // Admin actions
    suspend fun addCustomChapter(
        subjectId: String,
        classNumber: Int,
        chapterNumber: Int,
        titleHi: String,
        titleEn: String,
        introduction: String,
        notesBody: String,
        revisionSummary: String
    ) {
        dao.upsertCustomChapter(
            CustomChapterEntity(
                id = "custom_ch_${System.currentTimeMillis()}",
                subjectId = subjectId,
                classNumber = classNumber,
                chapterNumber = chapterNumber,
                titleHi = titleHi,
                titleEn = titleEn,
                introduction = introduction,
                notesBody = notesBody,
                revisionSummary = revisionSummary
            )
        )
    }

    suspend fun deleteCustomChapter(id: String) = dao.deleteCustomChapter(id)
    suspend fun toggleChapterPublished(chapterId: String) = prefs.toggleChapterPublished(chapterId)
    suspend fun toggleSubjectVisibility(subjectId: String) = prefs.toggleSubjectVisibility(subjectId)

    suspend fun addCustomMcq(
        chapterId: String,
        subjectId: String,
        classNumber: Int,
        question: String,
        options: List<String>,
        correctIndex: Int,
        explanationHi: String
    ) {
        if (options.size < 4) return
        dao.insertCustomMcq(
            CustomMcqEntity(
                chapterId = chapterId,
                subjectId = subjectId,
                classNumber = classNumber,
                question = question,
                optionA = options[0],
                optionB = options[1],
                optionC = options[2],
                optionD = options[3],
                correctIndex = correctIndex.coerceIn(0, 3),
                explanationHi = explanationHi
            )
        )
    }

    suspend fun addCustomVideo(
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
        dao.insertCustomVideo(
            CustomVideoEntity(
                classNumber = classNumber,
                subjectId = subjectId,
                subjectNameHi = subjectNameHi,
                chapterId = chapterId,
                chapterTitleHi = chapterTitleHi,
                titleHi = titleHi,
                descriptionHi = descriptionHi,
                durationText = durationText,
                youtubeUrl = youtubeUrl
            )
        )
    }

    suspend fun addAnnouncement(titleHi: String, messageHi: String, tagHi: String) {
        dao.insertAnnouncement(
            AnnouncementEntity(
                titleHi = titleHi,
                messageHi = messageHi,
                tagHi = tagHi
            )
        )
    }

    suspend fun deleteAnnouncement(id: Long) = dao.deleteAnnouncement(id)
}
