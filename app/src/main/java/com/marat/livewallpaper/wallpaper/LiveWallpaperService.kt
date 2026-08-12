package com.marat.livewallpaper.wallpaper

import android.net.Uri
import android.service.wallpaper.WallpaperService
import android.util.Log
import android.view.SurfaceHolder
import com.marat.livewallpaper.data.TimeProvider
import com.marat.livewallpaper.renderer.SimpleSceneRenderer
import com.marat.livewallpaper.scene.SceneManager
import android.os.Looper
import android.os.Handler
import com.marat.livewallpaper.renderer.ImageLayer
import com.marat.livewallpaper.renderer.VideoRenderer
import com.marat.livewallpaper.scene.Scene
import com.marat.livewallpaper.scene.SceneRepository
import org.json.JSONObject
import java.io.File
import java.util.UUID

class LiveWallpaperService : WallpaperService() {

    override fun onCreateEngine(): Engine {
        return LiveWallpaperEngine()
    }

    private inner class LiveWallpaperEngine : Engine() {

        private val engineId = System.identityHashCode(this)
        val file = File(this@LiveWallpaperService.filesDir, "uri.json")
        private val sceneManager = SceneManager(TimeProvider())
        val scene = SceneRepository.scene
        init {
            if (file.exists()) {

                val jsonString = file.readText(Charsets.UTF_8)
                val parsed = JSONObject(jsonString)
                val id = UUID.fromString(parsed.getString("id"))
                val uri = Uri.parse(parsed.getString("uri"))
                val parallax = parsed.optDouble("parallax", 0.75).toFloat()
                scene.clearLayers()
                scene.addLayer(ImageLayer(this@LiveWallpaperService,uri,id = id, parallax = parallax))
            }
        }
        private var renderer = SimpleSceneRenderer(scene)
        private var videoRenderer : VideoRenderer? = null
        private var visible = false
        private val handler = Handler(Looper.getMainLooper())

        override fun onSurfaceCreated(holder: SurfaceHolder) {
            super.onSurfaceCreated(holder)

//            videoRenderer = VideoRenderer(this@LiveWallpaperService,holder)
//            videoRenderer?.prepare()
        }

        private val drawRunnable = object : Runnable { // спецом не делаю лямбду, чтобы лучше понимать, что там происходит. Лямбда канает только если у интерфейса один метод
            override fun run() {
                drawFrame()
            }
        }

        private fun drawFrame() {

            val canvas = surfaceHolder.lockCanvas()
            if (canvas!=null){
                try {
                    renderer.render(canvas,sceneManager.getCurrentState()) // сценМенеджер просто создает объект типа СценСтейт и присваивает там все нужные поля через метод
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
                val jsonString = file.readText(Charsets.UTF_8)
                val parsed = JSONObject(jsonString)

                val id = UUID.fromString(parsed.getString("id"))
                val uri = Uri.parse(parsed.getString("uri"))
                val parallax = parsed.optDouble("parallax", 0.75).toFloat()

                val layer = scene.layers.find { it.id == id }

                if (layer != null) {
                    layer.parallax = parallax
                } else {
                    scene.addLayer(
                        ImageLayer(
                            this@LiveWallpaperService,
                            uri,
                            id = id,
                            parallax = parallax
                        )
                    )
                }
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

        }

    }
}