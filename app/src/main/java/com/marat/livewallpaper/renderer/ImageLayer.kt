package com.marat.livewallpaper.renderer

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.net.Uri
import android.util.Log
import androidx.core.graphics.createBitmap
import com.marat.livewallpaper.R
import com.marat.livewallpaper.scene.SceneState
import java.util.UUID

class ImageLayer(
    private val context: Context,
    val uri: Uri,
    val id: UUID = UUID.randomUUID(),
    var parallax: Float = 0.75f,
    var visible: Boolean = true,
    var alpha: Float = 1f
) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    var scale = 0.0f
    var scaledWidth = 0
    var x = 0

    private val dstRect = Rect()

    var bitmap: Bitmap

    init {
        val decodedBitmap = context.contentResolver.openInputStream(uri).use {
            BitmapFactory.decodeStream(it)
                ?: error("Не удалось загрузить изображение")
        }

        bitmap = convertToSrgb(decodedBitmap)

        if (bitmap !== decodedBitmap) {
            decodedBitmap.recycle()
        }
//        bitmap =
//    BitmapFactory.decodeResource(
//        context.resources,
//        R.drawable.backtower
//    )
        bitmap.prepareToDraw()
    }

    private fun loadBitmap(): Bitmap {

        val bounds = BitmapFactory.Options().apply {
            inJustDecodeBounds = true
        }

        context.contentResolver.openInputStream(uri).use { stream ->
            BitmapFactory.decodeStream(stream, null, bounds)
        }

        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) {
            throw IllegalArgumentException(
                "Не удалось определить размеры изображения: $uri"
            )
        }

        val displayMetrics = context.resources.displayMetrics

        val targetWidth = displayMetrics.widthPixels
        val targetHeight = displayMetrics.heightPixels

        val sampleSize = calculateInSampleSize(
            imageWidth = bounds.outWidth,
            imageHeight = bounds.outHeight,
            reqWidth = targetWidth,
            reqHeight = targetHeight
        )

        /*
         * Второй проход:
         * декодируем уже уменьшенный Bitmap.
         */
        val options = BitmapFactory.Options().apply {
            inSampleSize = sampleSize
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }

        return context.contentResolver.openInputStream(uri).use { stream ->
            BitmapFactory.decodeStream(stream, null, options)
                ?: throw IllegalArgumentException(
                    "Не удалось декодировать изображение: $uri"
                )
        }
    }

    private fun calculateInSampleSize(
        imageWidth: Int,
        imageHeight: Int,
        reqWidth: Int,
        reqHeight: Int
    ): Int {

        var sampleSize = 1

        while (
            imageWidth / (sampleSize * 2) >= reqWidth ||
            imageHeight / (sampleSize * 2) >= reqHeight
        ) {
            sampleSize *= 2
        }

        return sampleSize
    }

    private fun convertToSrgb(source: Bitmap): Bitmap {

        val sourceColorSpace = source.colorSpace
        val srgbColorSpace =
            android.graphics.ColorSpace.get(
                android.graphics.ColorSpace.Named.SRGB
            )

        /*
         * Если Bitmap уже sRGB — ничего не делаем.
         */
        if (sourceColorSpace == srgbColorSpace) {
            return source
        }

        /*
         * Создаём новый Bitmap с явно заданным sRGB color space.
         */
        val converted =
            createBitmap(source.width, source.height, Bitmap.Config.ARGB_8888, true, srgbColorSpace)

        /*
         * Рисуем исходный Display P3 Bitmap
         * на Canvas, принадлежащий sRGB Bitmap.
         *
         * Android выполняет преобразование цветового пространства
         * при таком рендеринге.
         */
        val canvas = Canvas(converted)

        val conversionPaint = Paint(
            Paint.ANTI_ALIAS_FLAG or
                    Paint.FILTER_BITMAP_FLAG
        )

        canvas.drawBitmap(
            source,
            0f,
            0f,
            conversionPaint
        )

        canvas.setBitmap(null)

        return converted
    }

    fun calculateOffset(
        scaledWidth: Int,
        canvas: Canvas,
        sceneState: SceneState
    ): Int {

        var maxOffset = scaledWidth - canvas.width

        if (scaledWidth < canvas.width) {
            maxOffset = 0
        }

        return (
                -sceneState.wallpaperOffset *
                        maxOffset *
                        parallax
                ).toInt()
    }

    fun render(
        canvas: Canvas,
        sceneState: SceneState
    ) {

        scale = canvas.height.toFloat() / bitmap.height

        scaledWidth = (bitmap.width * scale).toInt()

        x = calculateOffset(
            scaledWidth,
            canvas,
            sceneState
        )

        dstRect.set(
            x,
            0,
            x + scaledWidth,
            canvas.height
        )

        paint.alpha = (alpha * 255).toInt()

        canvas.drawBitmap(
            bitmap,
            null,
            dstRect,
            paint
        )
    }
}