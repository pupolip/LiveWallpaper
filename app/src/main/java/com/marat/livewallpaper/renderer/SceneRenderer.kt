package com.marat.livewallpaper.renderer

import android.graphics.Canvas
import com.marat.livewallpaper.scene.SceneState

interface SceneRenderer {
    fun render(
        canvas: Canvas,
        sceneState: SceneState
    )
}