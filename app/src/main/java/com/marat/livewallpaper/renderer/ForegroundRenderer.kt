package com.marat.livewallpaper.renderer
import android.graphics.Bitmap
import android.content.Context
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Rect

import com.marat.livewallpaper.R
import com.marat.livewallpaper.scene.SceneState

class ForegroundRenderer (context: Context) {

    private val PARALLAX = 1.5f
    private val dstRect = Rect()
    private val bird: Bitmap =  BitmapFactory.decodeResource(context.resources,R.drawable.birds)
    private val sky1: Bitmap =  BitmapFactory.decodeResource(context.resources,R.drawable.sky1)
    private val sky2: Bitmap =  BitmapFactory.decodeResource(context.resources,R.drawable.sky2)
    private val sky3: Bitmap =  BitmapFactory.decodeResource(context.resources,R.drawable.sky3)
    private val sky4: Bitmap =  BitmapFactory.decodeResource(context.resources,R.drawable.sky4)

    fun calculateOffset(scaledWidth: Int, canvas: Canvas, sceneState: SceneState): Int {
        var maxOffset = scaledWidth - canvas.width
        if (scaledWidth < canvas.width) {
            maxOffset = 0
        }
        return (-sceneState.wallpaperOffset * maxOffset).toInt()
    }
    fun render(canvas: Canvas, sceneState: SceneState) {
        var scale = canvas.height.toFloat() / sky3.height
        var scaledWidth = (sky3.width * scale).toInt()
        var x = (calculateOffset(scaledWidth, canvas,sceneState) * 0.75f).toInt()
        dstRect.set(x,0,x + scaledWidth,canvas.height)
        canvas.drawBitmap(
            sky3,
            null,
            dstRect,
            null
        )


        scale = canvas.height.toFloat() / sky2.height
        scaledWidth = (sky2.width * scale).toInt()
        x = (calculateOffset(scaledWidth, canvas,sceneState) * 1.15).toInt()
        dstRect.set(x,0,x + scaledWidth,canvas.height)
        canvas.drawBitmap(
            sky2,
            null,
            dstRect,
            null
        )

        scale = canvas.height.toFloat() / bird.height
        scaledWidth = (bird.width * scale).toInt()
        x = (calculateOffset(scaledWidth, canvas,sceneState) * 1.45f).toInt()
        dstRect.set(x,0,x + scaledWidth,canvas.height)
        canvas.drawBitmap(
            bird,
            null,
            dstRect,
            null
        )

        scale = canvas.height.toFloat() / sky4.height
        scaledWidth = (sky4.width * scale).toInt()
        x = (calculateOffset(scaledWidth, canvas,sceneState) * 1.85f).toInt()
        dstRect.set(x,0,x + scaledWidth,canvas.height)
        canvas.drawBitmap(
            sky4,
            null,
            dstRect,
            null
        )

        scale = canvas.height.toFloat() / sky1.height
        scaledWidth = (sky1.width * scale).toInt()
        x = (calculateOffset(scaledWidth, canvas,sceneState) * 2.0f).toInt()
        dstRect.set(x,0,x + scaledWidth,canvas.height)
        canvas.drawBitmap(
            sky1,
            null,
            dstRect,
            null
        )



    }
}