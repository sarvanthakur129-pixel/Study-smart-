package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyDao {

    // Timetable
    @Query("SELECT * FROM timetable_sessions ORDER BY dayOfWeek ASC, id ASC")
    fun observeAllTimetableSessions(): Flow<List<TimetableSessionEntity>>

    @Query("SELECT COUNT(*) FROM timetable_sessions")
    suspend fun getTimetableCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTimetableSession(session: TimetableSessionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllTimetableSessions(sessions: List<TimetableSessionEntity>)

    @Update
    suspend fun updateTimetableSession(session: TimetableSessionEntity)

    @Query("DELETE FROM timetable_sessions WHERE id = :id")
    suspend fun deleteTimetableSessionById(id: Long)

    // Test results
    @Query("SELECT * FROM test_results ORDER BY completedAtMillis DESC")
    fun observeTestResults(): Flow<List<TestResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTestResult(result: TestResultEntity)

    // Chapter progress & bookmarks
    @Query("SELECT * FROM chapter_progress ORDER BY lastOpenedMillis DESC")
    fun observeChapterProgress(): Flow<List<ChapterProgressEntity>>

    @Query("SELECT * FROM chapter_progress WHERE chapterId = :chapterId LIMIT 1")
    suspend fun getChapterProgress(chapterId: String): ChapterProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChapterProgress(progress: ChapterProgressEntity)

    // Admin Custom Chapters
    @Query("SELECT * FROM custom_chapters ORDER BY classNumber ASC, chapterNumber ASC")
    fun observeCustomChapters(): Flow<List<CustomChapterEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCustomChapter(chapter: CustomChapterEntity)

    @Query("DELETE FROM custom_chapters WHERE id = :id")
    suspend fun deleteCustomChapter(id: String)

    // Admin Custom MCQs
    @Query("SELECT * FROM custom_mcqs ORDER BY id DESC")
    fun observeCustomMcqs(): Flow<List<CustomMcqEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomMcq(mcq: CustomMcqEntity)

    @Query("DELETE FROM custom_mcqs WHERE id = :id")
    suspend fun deleteCustomMcq(id: Long)

    // Admin Custom Videos
    @Query("SELECT * FROM custom_videos ORDER BY id DESC")
    fun observeCustomVideos(): Flow<List<CustomVideoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomVideo(video: CustomVideoEntity)

    @Query("DELETE FROM custom_videos WHERE id = :id")
    suspend fun deleteCustomVideo(id: Long)

    // Announcements
    @Query("SELECT * FROM announcements ORDER BY timestampMillis DESC")
    fun observeAnnouncements(): Flow<List<AnnouncementEntity>>

    @Query("SELECT COUNT(*) FROM announcements")
    suspend fun getAnnouncementsCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnnouncement(item: AnnouncementEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllAnnouncements(items: List<AnnouncementEntity>)

    @Query("DELETE FROM announcements WHERE id = :id")
    suspend fun deleteAnnouncement(id: Long)
}
