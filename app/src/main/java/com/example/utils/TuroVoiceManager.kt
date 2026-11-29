package com.example.utils

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

/**
 * Friendly on-device Text-to-Speech mascot voice for Turo.
 * Uses a bright, playful pitch and clear pace, with optional slow replay like Duolingo.
 */
object TuroVoiceManager {
    private var tts: TextToSpeech? = null
    private var isInitialized = false
    private var pendingText: String? = null
    private var pendingSlow: Boolean = false

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    fun speak(
        context: Context,
        text: String,
        enabled: Boolean,
        slow: Boolean = false
    ) {
        if (!enabled || text.isBlank()) {
            stop()
            return
        }
        val cleanText = text
            .replace("•", ",")
            .replace("❤️", "heart")
            .replace("💎", "gems")
            .trim()

        val engine = tts
        if (engine == null) {
            pendingText = cleanText
            pendingSlow = slow
            try {
                tts = TextToSpeech(context.applicationContext) { status ->
                    if (status == TextToSpeech.SUCCESS) {
                        tts?.let { instance ->
                            instance.language = Locale.US
                            instance.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                                override fun onStart(utteranceId: String?) {
                                    _isSpeaking.value = true
                                }

                                override fun onDone(utteranceId: String?) {
                                    _isSpeaking.value = false
                                }

                                @Deprecated("Deprecated in Java")
                                override fun onError(utteranceId: String?) {
                                    _isSpeaking.value = false
                                }

                                override fun onError(utteranceId: String?, errorCode: Int) {
                                    _isSpeaking.value = false
                                }
                            })
                            isInitialized = true
                            val queued = pendingText
                            val queuedSlow = pendingSlow
                            pendingText = null
                            if (!queued.isNullOrBlank()) {
                                speakInternal(instance, queued, queuedSlow)
                            }
                        }
                    } else {
                        isInitialized = false
                        _isSpeaking.value = false
                    }
                }
            } catch (_: Exception) {
                isInitialized = false
                _isSpeaking.value = false
            }
        } else if (isInitialized) {
            speakInternal(engine, cleanText, slow)
        } else {
            pendingText = cleanText
            pendingSlow = slow
        }
    }

    private fun speakInternal(engine: TextToSpeech, text: String, slow: Boolean) {
        try {
            engine.setPitch(1.16f)
            engine.setSpeechRate(if (slow) 0.76f else 1.04f)
            val params = Bundle()
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, params, UUID.randomUUID().toString())
        } catch (_: Exception) {
            _isSpeaking.value = false
        }
    }

    fun stop() {
        pendingText = null
        _isSpeaking.value = false
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
    }

    fun shutdown() {
        pendingText = null
        _isSpeaking.value = false
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {
        } finally {
            tts = null
            isInitialized = false
        }
    }
}
