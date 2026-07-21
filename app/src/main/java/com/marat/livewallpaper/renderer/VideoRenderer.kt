package com.marat.livewallpaper.renderer

import android.content.Context
import android.media.MediaPlayer
import android.util.Log
import android.view.SurfaceHolder
import com.marat.livewallpaper.R

class VideoRenderer(
    private val context: Context,
    private val holder: SurfaceHolder
) {

    private var mediaPlayer: MediaPlayer? = null

    fun prepare() {

        Log.d("VIDEO", "prepare()")

        val afd = context.resources.openRawResourceFd(R.raw.flybirds)

        mediaPlayer = MediaPlayer()

        mediaPlayer?.apply {

            Log.d("VIDEO", "MediaPlayer created")

            setDataSource(
                afd.fileDescriptor,
                afd.startOffset,
                afd.length
            )

            afd.close()

            Log.d("VIDEO", "DataSource OK")

            setSurface(holder.surface)

            Log.d("VIDEO", "Surface attached")

            isLooping = true

            setOnPreparedListener {

                Log.d("VIDEO", "Prepared")

            }

            setOnCompletionListener {

                Log.d("VIDEO", "Completed")

            }

            setOnVideoSizeChangedListener { _, w, h ->

                Log.d("VIDEO", "Video size $w x $h")

            }

            setOnErrorListener { _, what, extra ->

                Log.e(
                    "VIDEO",
                    "Error what=$what extra=$extra"
                )

                false
            }

            prepare()

            Log.d("VIDEO", "prepare() finished")

        }

    }

    fun start() {

        Log.d("VIDEO", "start()")

        mediaPlayer?.start()

    }

    fun pause() {

        Log.d("VIDEO", "pause()")

        mediaPlayer?.pause()

    }

    fun release() {

        Log.d("VIDEO", "release()")

        mediaPlayer?.release()

        mediaPlayer = null

    }

}