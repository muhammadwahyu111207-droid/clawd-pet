package com.clawd.pet

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.concurrent.thread
import kotlin.math.PI
import kotlin.math.sin

object Sfx {
    private const val RATE = 22050
    @Volatile private var lastMs = 0L

    fun play(code: Int) {
        val now = System.currentTimeMillis()
        if (now - lastMs < 90) return
        lastMs = now

        val notes: List<Triple<Double, Double, Int>> = when (code) {
            0 -> listOf(Triple(380.0, 760.0, 95)) // jump / boing
            1 -> listOf(Triple(260.0, 140.0, 85), Triple(180.0, 110.0, 85)) // bonk / annoyed
            4 -> listOf(Triple(660.0, 880.0, 60)) // pet / heart
            else -> listOf(Triple(520.0, 620.0, 50)) // tap / bite pop
        }

        thread(isDaemon = true) {
            try {
                var total = 0
                for ((_, _, ms) in notes) total += RATE * ms / 1000
                val pcm = ShortArray(total)
                var pos = 0
                var phase = 0.0
                for ((f0, f1, ms) in notes) {
                    val n = RATE * ms / 1000
                    for (i in 0 until n) {
                        val t = i.toDouble() / n
                        val freq = f0 + (f1 - f0) * t
                        phase += 2.0 * PI * freq / RATE
                        // Soft envelope to avoid clicks
                        val env = when {
                            i < n * 0.1 -> i / (n * 0.1)
                            i > n * 0.7 -> (n - i) / (n * 0.3)
                            else -> 1.0
                        }.coerceIn(0.0, 1.0)
                        // Retro warm blend (sine + hint of square)
                        val s = sin(phase)
                        val wave = 0.7 * s + 0.3 * (if (s >= 0) 0.6 else -0.6)
                        pcm[pos++] = (wave * env * 9000).toInt().coerceIn(-32767, 32767).toShort()
                    }
                }
                val attrs = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
                val fmt = AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(RATE)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
                val track = AudioTrack.Builder()
                    .setAudioAttributes(attrs)
                    .setAudioFormat(fmt)
                    .setBufferSizeInBytes(pcm.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()
                track.write(pcm, 0, pcm.size)
                track.play()
                Thread.sleep((total * 1000L / RATE) + 40L)
                track.release()
            } catch (_: Exception) {
            }
        }
    }
}
