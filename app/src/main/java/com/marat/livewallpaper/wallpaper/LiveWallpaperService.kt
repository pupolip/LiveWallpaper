package com.marat.livewallpaper.wallpaper

import android.service.wallpaper.WallpaperService
import android.util.Log
import android.view.SurfaceHolder
import com.marat.livewallpaper.data.TimeProvider
import com.marat.livewallpaper.renderer.SimpleSceneRenderer
import com.marat.livewallpaper.scene.SceneManager
import android.os.Looper
import android.os.Handler
import com.marat.livewallpaper.renderer.VideoRenderer
import com.marat.livewallpaper.scene.SceneState
class LiveWallpaperService : WallpaperService() {

    override fun onCreateEngine(): Engine {
        Log.d("LiveWallpaper", "onCreateEngine")
        return LiveWallpaperEngine()
    }
    private inner class LiveWallpaperEngine : Engine() {

        override fun onSurfaceCreated(holder: SurfaceHolder) {
            super.onSurfaceCreated(holder)
//            videoRenderer = VideoRenderer(this@LiveWallpaperService,holder)
//            videoRenderer?.prepare()
        }

        private val sceneManager = SceneManager(TimeProvider())
        private val renderer = SimpleSceneRenderer(this@LiveWallpaperService)
        private var videoRenderer : VideoRenderer? = null
        private var visible = false

        private val handler = Handler(Looper.getMainLooper())

        private val drawRunnable = object : Runnable { // спецом не делаю лямбду, чтобы лучше понимать, что там происходит. Лямбда канает только если у интерфейса один метод
            override fun run() {
                drawFrame()
            }
        }
        private fun drawFrame() {
            val canvas = surfaceHolder.lockCanvas()
            if (canvas!=null){
                try {
                    renderer.render(canvas,sceneManager.getCurrentState())// сценМенеджер просто создает объект типа СценСтейт и присваивает там все нужные поля через метод
                }
                finally {
                    surfaceHolder.unlockCanvasAndPost(canvas)
                }
            }
        }

        override fun onVisibilityChanged(visible: Boolean)
        {


            this.visible = visible

            if (visible) {
                //videoRenderer?.start()

                drawFrame()
            }

            else {
                handler.removeCallbacks(drawRunnable)
                //videoRenderer?.pause()

            }

        }

        override fun onDestroy() {
            super.onDestroy()

            videoRenderer?.release()
        }

        override fun onOffsetsChanged(xOffset: Float,
            yOffset: Float,
            xOffsetStep: Float,
            yOffsetStep: Float,
            xPixelOffset: Int,
            yPixelOffset: Int) {
            super.onOffsetsChanged(xOffset, yOffset, xOffsetStep, yOffsetStep, xPixelOffset, yPixelOffset)
            sceneManager.wallpaperOffset = xOffset
            drawFrame()

            Log.d("OFFSET", "$xOffset")

        }

    }
}