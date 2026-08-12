package com.marat.livewallpaper

import android.os.Bundle
import android.util.Log
import android.widget.SeekBar
import androidx.activity.ComponentActivity
import com.marat.livewallpaper.scene.SceneRepository
import org.json.JSONObject
import java.io.File

class WallpaperSetActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wallpaper_set)

        val seekBar = findViewById<SeekBar>(R.id.seekBar)
        val layerId = intent.getStringExtra("layer_id")
        val layer = SceneRepository.scene.layers
            .find { it.id.toString() == layerId }
            ?: return

        seekBar.progress = (layer.parallax * 100).toInt()

        seekBar.setOnSeekBarChangeListener(
            object : SeekBar.OnSeekBarChangeListener {

                override fun onProgressChanged(
                    seekBar: SeekBar,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    layer.parallax = progress / 100f
                    SceneRepository.saveLayer(this@WallpaperSetActivity, layer)

                }

                override fun onStartTrackingTouch(seekBar: SeekBar) {
                }

                override fun onStopTrackingTouch(seekBar: SeekBar) {
                }
            }
        )
    }
}