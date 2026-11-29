package com.example.utils

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Musical PCM sound effects generator producing warm, bouncy Duolingo-inspired chimes,
 * pops, error thuds, and celebration arpeggios without external audio asset bloat.
 */
object SoundFxManager {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private const val SAMPLE_RATE = 22050

    fun playSuccess(enabled: Boolean) {
        if (!enabled) return
        // Bright ascending chime: C5 -> E5 -> G5
        playNotes(
            listOf(
                Note(523.25, 85, 0.34f),
                Note(659.25, 90, 0.36f),
                Note(783.99, 175, 0.40f)
            )
        )
    }

    fun playWrong(enabled: Boolean) {
        if (!enabled) return
        // Soft descending two-note bonk: E4 -> C4
        playNotes(
            listOf(
                Note(311.13, 110, 0.30f),
                Note(233.08, 190, 0.30f)
            )
        )
    }

    fun playLevelUp(enabled: Boolean) {
        if (!enabled) return
        // Joyful 4-note fanfare: C5 -> E5 -> G5 -> C6
        playNotes(
            listOf(
                Note(523.25, 80, 0.34f),
                Note(659.25, 80, 0.36f),
                Note(783.99, 90, 0.38f),
                Note(1046.50, 240, 0.42f)
            )
        )
    }

    fun playTap(enabled: Boolean) {
        if (!enabled) return
        // Crisp light bubble pop
        playNotes(listOf(Note(680.0, 38, 0.20f)))
    }

    fun playExitWarning(enabled: Boolean) {
        if (!enabled) return
        // Gentle two-note nudge
        playNotes(
            listOf(
                Note(440.0, 70, 0.22f),
                Note(392.0, 120, 0.22f)
            )
        )
    }

    private data class Note(
        val freqHz: Double,
        val durationMs: Int,
        val volume: Float
    )

    private fun playNotes(notes: List<Note>) {
        scope.launch {
            var track: AudioTrack? = null
            try {
                val totalSamples = notes.sumOf { (SAMPLE_RATE * it.durationMs) / 1000 }
                if (totalSamples <= 0) return@launch
                val pcm = ShortArray(totalSamples)
                var offset = 0
                for (note in notes) {
                    val count = (SAMPLE_RATE * note.durationMs) / 1000
                    for (i in 0 until count) {
                        val t = i.toDouble() / SAMPLE_RATE
                        val attack = (i / (SAMPLE_RATE * 0.008)).coerceIn(0.0, 1.0)
                        val decay = exp(-4.8 * (i.toDouble() / count.coerceAtLeast(1)))
                        val fundamental = sin(2.0 * PI * note.freqHz * t)
                        val overtone = 0.25 * sin(2.0 * PI * (note.freqHz * 2.0) * t)
                        val sample = ((fundamental + overtone) * attack * decay * note.volume * Short.MAX_VALUE)
                            .toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                            .toShort()
                        if (offset + i < pcm.size) {
                            pcm[offset + i] = sample
                        }
                    }
                    offset += count
                }

                val minBuf = AudioTrack.getMinBufferSize(
                    SAMPLE_RATE,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT
                ).coerceAtLeast(pcm.size * 2)

                track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(SAMPLE_RATE)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(minBuf)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(pcm, 0, pcm.size)
                track.play()
                val totalMs = notes.sumOf { it.durationMs }.toLong()
                kotlinx.coroutines.delay(totalMs + 60L)
            } catch (_: Exception) {
                // Safe no-op on audio-restricted devices
            } finally {
                try {
                    track?.stop()
                    track?.release()
                } catch (_: Exception) {
                }
            }
        }
    }
}
