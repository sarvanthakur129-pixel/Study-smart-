package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "timetable_sessions")
data class TimetableSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val dayOfWeek: Int,
    val timeSlot: String,
    val subjectName: String,
    val topic: String,
    val isBreak: Boolean,
    val isCompleted: Boolean,
    val isDemo: Boolean = true
)

@Entity(tableName = "test_results")
data class TestResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val testId: String,
    val testTitle: String,
    val categoryName: String,
    val totalQuestions: Int,
    val correctCount: Int,
    val timeSpentSeconds: Int,
    val completedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "chapter_progress")
data class ChapterProgressEntity(
    @PrimaryKey val chapterId: String,
    val isCompleted: Boolean = false,
    val isBookmarked: Boolean = false,
    val lastOpenedMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_chapters")
data class CustomChapterEntity(
    @PrimaryKey val id: String,
    val subjectId: String,
    val classNumber: Int,
    val chapterNumber: Int,
    val titleHi: String,
    val titleEn: String,
    val introduction: String,
    val notesBody: String,
    val revisionSummary: String,
    val isPublished: Boolean = true,
    val createdAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_mcqs")
data class CustomMcqEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val chapterId: String,
    val subjectId: String,
    val classNumber: Int,
    val question: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctIndex: Int,
    val explanationHi: String
)

@Entity(tableName = "custom_videos")
data class CustomVideoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val classNumber: Int,
    val subjectId: String,
    val subjectNameHi: String,
    val chapterId: String,
    val chapterTitleHi: String,
    val titleHi: String,
    val descriptionHi: String,
    val durationText: String,
    val youtubeUrl: String,
    val isPublished: Boolean = true
)

@Entity(tableName = "announcements")
data class AnnouncementEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val titleHi: String,
    val messageHi: String,
    val tagHi: String,
    val timestampMillis: Long = System.currentTimeMillis(),
    val isPublished: Boolean = true
)
