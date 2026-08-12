package com.marat.livewallpaper.renderer

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.Log
import com.marat.livewallpaper.scene.SceneState
import com.marat.livewallpaper.scene.Scene


class SimpleSceneRenderer(val scene: Scene) : SceneRenderer  {

    override fun render(canvas: Canvas, sceneState: SceneState) {
        scene.layers.forEach {
            it.render(canvas,sceneState)
        }

    }

}