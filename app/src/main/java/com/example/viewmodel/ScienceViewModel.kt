package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundFeedbackManager
import com.example.data.ProgressRepository
import com.example.model.AppLanguage
import com.example.model.StudentProgress
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class XpPopup(
    val id: Long,
    val amount: Int,
    val isFirstTry: Boolean,
    val streakCount: Int
)

class ScienceViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = ProgressRepository(application.applicationContext)
    private val soundManager = SoundFeedbackManager()

    val progress: StateFlow<StudentProgress> = repository.progressFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = StudentProgress()
    )

    private val _xpPopup = MutableStateFlow<XpPopup?>(null)
    val xpPopup: StateFlow<XpPopup?> = _xpPopup.asStateFlow()

    fun toggleLanguage() {
        viewModelScope.launch {
            val next = if (progress.value.language == AppLanguage.EN) AppLanguage.SI else AppLanguage.EN
            repository.setLanguage(next)
            repository.unlockLanguageBadge()
        }
    }

    fun toggleSound() {
        viewModelScope.launch {
            repository.setSoundEnabled(!progress.value.soundEnabled)
        }
    }

    fun updateStudentName(newName: String) {
        viewModelScope.launch {
            repository.updateStudentName(newName)
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetAll()
        }
    }

    fun awardCorrect(isFirstTry: Boolean) {
        viewModelScope.launch {
            val current = progress.value
            val nextStreak = if (isFirstTry) current.streak + 1 else current.streak
            val bonus = if (isFirstTry && nextStreak >= 3) 3 else 0
            val xpEarned = if (isFirstTry) 10 + bonus else 4

            repository.recordAnswer(
                xpDelta = xpEarned,
                isFirstTryCorrect = isFirstTry,
                incrementStreak = isFirstTry
            )
            soundManager.playCorrect(current.soundEnabled, nextStreak)

            val popup = XpPopup(
                id = System.nanoTime(),
                amount = xpEarned,
                isFirstTry = isFirstTry,
                streakCount = nextStreak
            )
            _xpPopup.value = popup
            delay(1400)
            if (_xpPopup.value?.id == popup.id) {
                _xpPopup.value = null
            }
        }
    }

    fun recordWrongAttempt() {
        viewModelScope.launch {
            val current = progress.value
            repository.recordAnswer(
                xpDelta = 0,
                isFirstTryCorrect = false,
                incrementStreak = false
            )
            soundManager.playTryAgain(current.soundEnabled)
        }
    }

    fun completeActivity(activityId: String, moduleId: Int? = null, accuracyPercent: Int = 100) {
        viewModelScope.launch {
            val stars = when {
                accuracyPercent >= 85 -> 3
                accuracyPercent >= 50 -> 2
                else -> 1
            }
            repository.markActivityCompleted(activityId, moduleId, stars)
            soundManager.playCelebration(progress.value.soundEnabled)
        }
    }
}
