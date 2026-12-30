package com.clawd.pet

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.concurrent.thread
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

object Sfx {
    private const val RATE = 22050
    @Volatile private var lastMs = 0L

    private fun n(f0: Double, f1: Double, ms: Int) = Triple(f0, f1, ms)

    fun play(code: Int) {
        val now = System.currentTimeMillis()
        if (now - lastMs < 85) return
        lastMs = now

        val notes: List<Triple<Double, Double, Int>> = when (code) {
            // Jump / Hop / Dance
            0 -> when (Random.nextInt(3)) {
                0 -> listOf(n(360.0, 820.0, 110))
                1 -> listOf(n(523.0, 523.0, 55), n(659.0, 784.0, 95))
                else -> listOf(n(440.0, 660.0, 65), n(660.0, 988.0, 75))
            }
            // Impact / Annoyed / Dizzy / Grab
            1 -> when (Random.nextInt(3)) {
                0 -> listOf(n(320.0, 150.0, 90), n(200.0, 95.0, 110))
                1 -> listOf(n(420.0, 220.0, 65), n(380.0, 180.0, 65), n(300.0, 120.0, 90))
                else -> listOf(n(240.0, 480.0, 55), n(480.0, 180.0, 100))
            }
            // Podium Speech Fanfare!
            2 -> when (Random.nextInt(2)) {
                0 -> listOf(n(523.0, 523.0, 80), n(659.0, 659.0, 80), n(784.0, 784.0, 80), n(1046.0, 1046.0, 220))
                else -> listOf(n(392.0, 392.0, 75), n(523.0, 523.0, 75), n(659.0, 659.0, 75), n(784.0, 988.0, 210))
            }
            // Pet / Heart sparkle
            4 -> when (Random.nextInt(3)) {
                0 -> listOf(n(659.0, 880.0, 65), n(988.0, 1175.0, 85))
                1 -> listOf(n(587.0, 784.0, 70), n(880.0, 1046.0, 80))
                else -> listOf(n(784.0, 1046.0, 65))
            }
            // Tap / Bite / Pop / Coin
            else -> when (Random.nextInt(4)) {
                0 -> listOf(n(520.0, 680.0, 55))
                1 -> listOf(n(988.0, 988.0, 45), n(1319.0, 1319.0, 90)) // coin ding
                2 -> listOf(n(620.0, 860.0, 60))
                else -> listOf(n(440.0, 580.0, 45), n(580.0, 460.0, 50))
            }
        }

        thread(isDaemon = true) {
            try {
                var total = 0
                for ((_, _, ms) in notes) total += RATE * ms / 1000
                val pcm = ShortArray(total)
                var pos = 0
                var phase = 0.0
                for ((f0, f1, ms) in notes) {
                    val count = RATE * ms / 1000
                    for (i in 0 until count) {
                        val t = i.toDouble() / count
                        val freq = f0 + (f1 - f0) * t
                        phase += 2.0 * PI * freq / RATE
                        val env = when {
                            i < count * 0.08 -> i / (count * 0.08)
                            i > count * 0.72 -> (count - i) / (count * 0.28)
                            else -> 1.0
                        }.coerceIn(0.0, 1.0)
                        val s = sin(phase)
                        // Punchy retro chiptune blend
                        val sq = if (s >= 0) 0.85 else -0.85
                        val wave = 0.55 * s + 0.45 * sq
                        pcm[pos++] = (wave * env * 24000).toInt().coerceIn(-32767, 32767).toShort()
                    }
                }
                val attrs = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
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
                Thread.sleep((total * 1000L / RATE) + 60L)
                track.release()
            } catch (_: Exception) {
            }
        }
    }
}
