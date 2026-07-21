package com.marat.livewallpaper.renderer

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.Log
import com.marat.livewallpaper.scene.SceneState


class SimpleSceneRenderer(context: Context) : SceneRenderer  {

    private val backRenderer = BackgroundRenderer(context)
    private val foreRenderer = ForegroundRenderer(context)
    override fun render(canvas: Canvas, sceneState: SceneState) {

        backRenderer.render(canvas,sceneState)
        foreRenderer.render(canvas,sceneState)
        Log.d("Проверка вызова ", "ВЫзов")

    }

}