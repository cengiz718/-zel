package com.bilgebahce.core.data.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Plays short feedback sounds bundled in assets/sounds (correct, wrong, done).
 * Assets are copied to the cache first, because SoundPool needs a file path
 * and compressed assets cannot be opened as file descriptors.
 */
@Singleton
class SoundPlayer @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val pool: SoundPool = SoundPool.Builder()
        .setMaxStreams(2)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
        )
        .build()

    private val soundIds = mutableMapOf<String, Int>()

    init {
        listOf("correct", "wrong", "done").forEach { name ->
            runCatching {
                val target = File(context.cacheDir, "$name.wav")
                context.assets.open("sounds/$name.wav").use { input ->
                    target.outputStream().use { output -> input.copyTo(output) }
                }
                soundIds[name] = pool.load(target.absolutePath, 1)
            }
        }
    }

    fun play(name: String) {
        soundIds[name]?.let { pool.play(it, 1f, 1f, 1, 0, 1f) }
    }
}
