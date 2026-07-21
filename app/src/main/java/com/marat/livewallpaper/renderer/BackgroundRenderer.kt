package com.marat.livewallpaper.renderer

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import com.marat.livewallpaper.scene.SceneState
import android.graphics.*
import android.util.Log
import androidx.compose.ui.geometry.Offset
import com.marat.livewallpaper.provider.BackgroundProvider
class BackgroundRenderer(context: Context) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val backgroundProvider = BackgroundProvider(context)
    private val PARALLAX = 0.75f
    private val dstRect = Rect()


    fun calculateOffset(scaledWidth: Int, canvas: Canvas, sceneState: SceneState): Int {
        var maxOffset = scaledWidth - canvas.width
        if (scaledWidth < canvas.width) {
            maxOffset = 0
        }
        return (-sceneState.wallpaperOffset * maxOffset * PARALLAX).toInt()
    }

    fun render(canvas: Canvas, sceneState: SceneState) {
        val bitmap =  backgroundProvider.getBackground(sceneState)
        val scale = canvas.height.toFloat() / bitmap.height
        val scaledWidth = (bitmap.width * scale).toInt()
        val x = calculateOffset(scaledWidth, canvas,sceneState)
        dstRect.set(x,0,x+scaledWidth,canvas.height)
        canvas.drawBitmap(
            bitmap,
            null,
            dstRect,
            null
        )
        Log.d("SIZE", "Bitmap: ${bitmap.width}x${bitmap.height}, Canvas: ${canvas.width}x${canvas.height}"
        )

        Log.d("Проверка рендлдера", "Проверка рендера")

    }

}