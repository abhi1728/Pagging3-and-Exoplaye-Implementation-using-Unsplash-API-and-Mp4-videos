package com.example.feedpage

import android.content.Context
import androidx.media3.exoplayer.ExoPlayer

object PlayerManager {

    private var exoPlayer: ExoPlayer? = null

    val player: ExoPlayer
        get() = exoPlayer!!

    fun initialize(context: Context) {
        if (exoPlayer == null) {
            exoPlayer = ExoPlayer.Builder(context.applicationContext).build()
        }
    }

    fun release() {
        exoPlayer?.release()
        exoPlayer = null
    }
}