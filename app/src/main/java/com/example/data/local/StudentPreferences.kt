package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.StudentProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "study_smart_prefs")

class StudentPreferences(private val context: Context) {

    private object Keys {
        val STUDENT_NAME = stringPreferencesKey("student_name")
        val CLASS_NUMBER = intPreferencesKey("class_number")
        val STREAM_ID = stringPreferencesKey("stream_id")
        val SELECTED_SUBJECTS = stringSetPreferencesKey("selected_subjects")
        val ADMIN_ROLE_ENABLED = booleanPreferencesKey("admin_role_enabled")
        val ONBOARDED = booleanPreferencesKey("onboarded")
        val PUBLISHED_OVERRIDES = stringSetPreferencesKey("unpublished_chapter_ids")
        val DISABLED_SUBJECT_IDS = stringSetPreferencesKey("disabled_subject_ids")
    }

    val profileFlow: Flow<StudentProfile> = context.dataStore.data.map { prefs ->
        val classNum = prefs[Keys.CLASS_NUMBER] ?: 9
        val streamId = prefs[Keys.STREAM_ID] ?: if (classNum <= 10) "general" else "science"
        val defaultSubjects = defaultSubjectSelection(classNum, streamId)
        val savedSubjects = prefs[Keys.SELECTED_SUBJECTS]
        StudentProfile(
            name = prefs[Keys.STUDENT_NAME] ?: "आरव शर्मा (डेमो)",
            boardName = "UP Board (UPMSP)",
            classNumber = classNum,
            streamId = streamId,
            selectedSubjectIds = if (savedSubjects.isNullOrEmpty()) defaultSubjects else savedSubjects,
            isAdminRoleEnabled = prefs[Keys.ADMIN_ROLE_ENABLED] ?: false
        )
    }

    val isOnboardedFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[Keys.ONBOARDED] ?: false
    }

    val unpublishedChapterIdsFlow: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[Keys.PUBLISHED_OVERRIDES] ?: emptySet()
    }

    val disabledSubjectIdsFlow: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[Keys.DISABLED_SUBJECT_IDS] ?: emptySet()
    }

    suspend fun saveProfile(profile: StudentProfile) {
        context.dataStore.edit { prefs ->
            prefs[Keys.STUDENT_NAME] = profile.name
            prefs[Keys.CLASS_NUMBER] = profile.classNumber
            prefs[Keys.STREAM_ID] = profile.streamId
            prefs[Keys.SELECTED_SUBJECTS] = profile.selectedSubjectIds
            prefs[Keys.ADMIN_ROLE_ENABLED] = profile.isAdminRoleEnabled
            prefs[Keys.ONBOARDED] = true
        }
    }

    suspend fun setOnboarded(onboarded: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.ONBOARDED] = onboarded
        }
    }

    suspend fun setAdminRole(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.ADMIN_ROLE_ENABLED] = enabled
        }
    }

    suspend fun toggleChapterPublished(chapterId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.PUBLISHED_OVERRIDES] ?: emptySet()
            prefs[Keys.PUBLISHED_OVERRIDES] = if (chapterId in current) current - chapterId else current + chapterId
        }
    }

    suspend fun toggleSubjectVisibility(subjectId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.DISABLED_SUBJECT_IDS] ?: emptySet()
            prefs[Keys.DISABLED_SUBJECT_IDS] = if (subjectId in current) current - subjectId else current + subjectId
        }
    }

    suspend fun resetProfileToDemo() {
        context.dataStore.edit { prefs ->
            prefs.clear()
        }
    }

    companion object {
        fun defaultSubjectSelection(classNumber: Int, streamId: String): Set<String> {
            return when (classNumber) {
                9 -> setOf("c9_hindi", "c9_english", "c9_math", "c9_science", "c9_sst", "c9_sanskrit")
                10 -> setOf("c10_hindi", "c10_english", "c10_math", "c10_science", "c10_sst")
                11 -> when (streamId) {
                    "science" -> setOf("c11_sci_hindi", "c11_sci_english", "c11_sci_physics", "c11_sci_chem", "c11_sci_math")
                    "arts" -> setOf("c11_art_hindi", "c11_art_english", "c11_art_history", "c11_art_geo", "c11_art_pol")
                    else -> setOf("c11_com_hindi", "c11_com_english", "c11_com_acc", "c11_com_bst", "c11_com_eco")
                }
                else -> when (streamId) {
                    "science" -> setOf("c12_sci_hindi", "c12_sci_english", "c12_sci_physics", "c12_sci_chem", "c12_sci_math")
                    "arts" -> setOf("c12_art_hindi", "c12_art_english", "c12_art_history", "c12_art_geo", "c12_art_pol")
                    else -> setOf("c12_com_hindi", "c12_com_english", "c12_com_acc", "c12_com_bst", "c12_com_eco")
                }
            }
        }
    }
}
