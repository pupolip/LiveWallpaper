package com.marat.livewallpaper.scene

import android.content.Context
import com.marat.livewallpaper.renderer.ImageLayer
import org.json.JSONObject
import java.io.File

object SceneRepository {

    val scene = Scene()
    fun saveLayer(context: Context, layer: ImageLayer) {
        val jsonObject = JSONObject()
            .put("id", layer.id.toString())
            .put("uri", layer.uri.toString())
            .put("parallax", layer.parallax)

        File(context.filesDir, "uri.json")
            .writeText(jsonObject.toString(2), Charsets.UTF_8)
    }
}