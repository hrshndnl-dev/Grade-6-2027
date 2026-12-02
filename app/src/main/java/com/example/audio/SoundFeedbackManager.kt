package com.example.audio

import android.media.AudioManager
import android.media.ToneGenerator
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SoundFeedbackManager {
    private val scope = CoroutineScope(Dispatchers.Default)

    fun playCorrect(enabled: Boolean, streak: Int = 1) {
        if (!enabled) return
        scope.launch {
            try {
                val toneGen = ToneGenerator(AudioManager.STREAM_MUSIC, 60)
                val tone = if (streak >= 3) ToneGenerator.TONE_PROP_BEEP2 else ToneGenerator.TONE_PROP_ACK
                toneGen.startTone(tone, 140)
                Thread.sleep(160)
                toneGen.release()
            } catch (_: Throwable) {
                // Ignore if audio hardware is unavailable
            }
        }
    }

    fun playTryAgain(enabled: Boolean) {
        if (!enabled) return
        scope.launch {
            try {
                val toneGen = ToneGenerator(AudioManager.STREAM_MUSIC, 45)
                toneGen.startTone(ToneGenerator.TONE_PROP_NACK, 120)
                Thread.sleep(140)
                toneGen.release()
            } catch (_: Throwable) {
                // Ignore if audio hardware is unavailable
            }
        }
    }

    fun playCelebration(enabled: Boolean) {
        if (!enabled) return
        scope.launch {
            try {
                val toneGen = ToneGenerator(AudioManager.STREAM_MUSIC, 65)
                toneGen.startTone(ToneGenerator.TONE_PROP_BEEP, 110)
                Thread.sleep(120)
                toneGen.startTone(ToneGenerator.TONE_PROP_BEEP2, 180)
                Thread.sleep(200)
                toneGen.release()
            } catch (_: Throwable) {
                // Ignore if audio hardware is unavailable
            }
        }
    }
}
