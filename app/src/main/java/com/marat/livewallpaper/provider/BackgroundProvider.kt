package com.marat.livewallpaper.provider

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import com.marat.livewallpaper.R
import com.marat.livewallpaper.scene.SceneState
import com.marat.livewallpaper.scene.TimeOfDay

class BackgroundProvider(context: Context) {

    /*
        Загружаем изображения один раз.
        В дальнейшем они будут просто переиспользоваться.
     */

    private val morning: Bitmap =
        BitmapFactory.decodeResource(
            context.resources,
            R.drawable.backtower
        )

    private val day: Bitmap =
        BitmapFactory.decodeResource(
            context.resources,
            R.drawable.backtower
        )

    private val evening: Bitmap =
        BitmapFactory.decodeResource(
            context.resources,
            R.drawable.backtower
        )
    private val lateevening: Bitmap =
        BitmapFactory.decodeResource(
            context.resources,
            R.drawable.backtower
        )

    private val night: Bitmap =
        BitmapFactory.decodeResource(
            context.resources,
            R.drawable.backtower
        )

    fun getBackground(sceneState: SceneState): Bitmap {

        return when (sceneState.timeOfDay) {


             TimeOfDay.MORNING -> morning

            TimeOfDay.DAY -> day

            TimeOfDay.EVENING -> evening

            TimeOfDay.LATEEVENING -> lateevening

            TimeOfDay.NIGHT -> night

        }
    }

}