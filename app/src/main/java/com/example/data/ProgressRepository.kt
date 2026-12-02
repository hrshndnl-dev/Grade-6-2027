package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.StudentProgress
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.scienceDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "science_quest_progress"
)

class ProgressRepository(private val context: Context) {

    private object Keys {
        val STUDENT_NAME = stringPreferencesKey("student_name")
        val TOTAL_XP = intPreferencesKey("total_xp")
        val STREAK = intPreferencesKey("streak")
        val BEST_STREAK = intPreferencesKey("best_streak")
        val LANGUAGE = stringPreferencesKey("language")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val COMPLETED_ACTIVITIES = stringSetPreferencesKey("completed_activities")
        val MODULE_1_STARS = intPreferencesKey("module_1_stars")
        val MODULE_2_STARS = intPreferencesKey("module_2_stars")
        val MODULE_3_STARS = intPreferencesKey("module_3_stars")
        val EARNED_BADGES = stringSetPreferencesKey("earned_badges")
        val FIRST_TRY_CORRECT = intPreferencesKey("first_try_correct")
        val TOTAL_ANSWERED = intPreferencesKey("total_answered")
    }

    val progressFlow: Flow<StudentProgress> = context.scienceDataStore.data.map { prefs ->
        val langCode = prefs[Keys.LANGUAGE] ?: AppLanguage.EN.name
        StudentProgress(
            studentName = prefs[Keys.STUDENT_NAME] ?: "Young Scientist",
            totalXp = prefs[Keys.TOTAL_XP] ?: 0,
            streak = prefs[Keys.STREAK] ?: 0,
            bestStreak = prefs[Keys.BEST_STREAK] ?: 0,
            language = if (langCode == AppLanguage.SI.name) AppLanguage.SI else AppLanguage.EN,
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            completedActivities = prefs[Keys.COMPLETED_ACTIVITIES] ?: emptySet(),
            module1Stars = prefs[Keys.MODULE_1_STARS] ?: 0,
            module2Stars = prefs[Keys.MODULE_2_STARS] ?: 0,
            module3Stars = prefs[Keys.MODULE_3_STARS] ?: 0,
            earnedBadges = prefs[Keys.EARNED_BADGES] ?: emptySet(),
            firstTryCorrect = prefs[Keys.FIRST_TRY_CORRECT] ?: 0,
            totalAnswered = prefs[Keys.TOTAL_ANSWERED] ?: 0
        )
    }

    suspend fun updateStudentName(name: String) {
        val cleaned = name.trim().ifEmpty { "Young Scientist" }
        context.scienceDataStore.edit { it[Keys.STUDENT_NAME] = cleaned }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.scienceDataStore.edit { it[Keys.LANGUAGE] = language.name }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.scienceDataStore.edit { it[Keys.SOUND_ENABLED] = enabled }
    }

    suspend fun recordAnswer(xpDelta: Int, isFirstTryCorrect: Boolean, incrementStreak: Boolean) {
        context.scienceDataStore.edit { prefs ->
            val newXp = (prefs[Keys.TOTAL_XP] ?: 0) + xpDelta
            val currentStreak = prefs[Keys.STREAK] ?: 0
            val newStreak = if (incrementStreak) currentStreak + 1 else 0
            val best = maxOf(prefs[Keys.BEST_STREAK] ?: 0, newStreak)
            val firstTry = (prefs[Keys.FIRST_TRY_CORRECT] ?: 0) + if (isFirstTryCorrect) 1 else 0
            val answered = (prefs[Keys.TOTAL_ANSWERED] ?: 0) + 1

            prefs[Keys.TOTAL_XP] = newXp
            prefs[Keys.STREAK] = newStreak
            prefs[Keys.BEST_STREAK] = best
            prefs[Keys.FIRST_TRY_CORRECT] = firstTry
            prefs[Keys.TOTAL_ANSWERED] = answered

            val badges = (prefs[Keys.EARNED_BADGES] ?: emptySet()).toMutableSet()
            if (newXp >= 50) badges.add("badge_first_spark")
            if (newStreak >= 5) badges.add("badge_streak_star")
            if (newXp >= 300) badges.add("badge_science_pro")
            prefs[Keys.EARNED_BADGES] = badges
        }
    }

    suspend fun markActivityCompleted(activityId: String, moduleId: Int? = null, starsEarned: Int? = null) {
        context.scienceDataStore.edit { prefs ->
            val current = (prefs[Keys.COMPLETED_ACTIVITIES] ?: emptySet()).toMutableSet()
            current.add(activityId)
            prefs[Keys.COMPLETED_ACTIVITIES] = current

            val badges = (prefs[Keys.EARNED_BADGES] ?: emptySet()).toMutableSet()
            if (moduleId == 1 && current.count { it.startsWith("m1_") } >= 3) {
                badges.add("badge_matter_explorer")
            }
            if (moduleId == 2 && current.count { it.startsWith("m2_") } >= 3) {
                badges.add("badge_volume_master")
            }
            if (moduleId == 3 && current.count { it.startsWith("m3_") } >= 2) {
                badges.add("badge_property_detective")
            }
            if (activityId == "quick_quiz") {
                badges.add("badge_quiz_champ")
            }
            prefs[Keys.EARNED_BADGES] = badges

            if (moduleId != null && starsEarned != null) {
                val key = when (moduleId) {
                    1 -> Keys.MODULE_1_STARS
                    2 -> Keys.MODULE_2_STARS
                    else -> Keys.MODULE_3_STARS
                }
                prefs[key] = maxOf(prefs[key] ?: 0, starsEarned.coerceIn(0, 3))
            }
        }
    }

    suspend fun unlockLanguageBadge() {
        context.scienceDataStore.edit { prefs ->
            val badges = (prefs[Keys.EARNED_BADGES] ?: emptySet()).toMutableSet()
            badges.add("badge_bilingual")
            prefs[Keys.EARNED_BADGES] = badges
        }
    }

    suspend fun resetAll() {
        context.scienceDataStore.edit { prefs ->
            val keepLang = prefs[Keys.LANGUAGE] ?: AppLanguage.EN.name
            val keepName = prefs[Keys.STUDENT_NAME] ?: "Young Scientist"
            prefs.clear()
            prefs[Keys.LANGUAGE] = keepLang
            prefs[Keys.STUDENT_NAME] = keepName
        }
    }
}
