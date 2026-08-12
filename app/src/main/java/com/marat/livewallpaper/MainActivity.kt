package com.marat.livewallpaper

import android.app.WallpaperManager
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.marat.livewallpaper.renderer.ImageLayer
import com.marat.livewallpaper.scene.SceneRepository
import com.marat.livewallpaper.wallpaper.LayerAdapter
import com.marat.livewallpaper.wallpaper.LiveWallpaperService
import org.json.JSONObject
import java.io.File

class MainActivity : ComponentActivity() {

    private lateinit var adapter: LayerAdapter

    private var choosePicture: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerLayers)

        choosePicture = findViewById(R.id.buttonChoose)

        choosePicture?.setOnClickListener {
            openFilePicker()
        }

        adapter = LayerAdapter()

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        adapter.onLayerClick = { layer ->

            val intent = Intent(
                this,
                WallpaperSetActivity::class.java
            )

            intent.putExtra(
                "layer_id",
                layer.id.toString()
            )

            startActivity(intent)
        }

        adapter.submitList(SceneRepository.scene.layers)
    }

    private val pickImageLauncher =
        registerForActivityResult(
            ActivityResultContracts.OpenDocument()
        ) { uri ->

            if (uri != null) {

                contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
                val layer = ImageLayer(this, uri)

                SceneRepository.scene.clearLayers()
                SceneRepository.scene.addLayer(layer)
                SceneRepository.saveLayer(this, layer)

                adapter.submitList(SceneRepository.scene.layers)

                wallpaperStart.launch(openMenuWallpaper())
            }
        }

    private val wallpaperStart =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) {
            // Возвращаемся из меню установки обоев
        }

    private fun openFilePicker() {
        pickImageLauncher.launch(arrayOf("image/*"))
    }

    private fun openMenuWallpaper(): Intent {
        return Intent(
            WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER
        ).apply {
            putExtra(
                WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,
                android.content.ComponentName(
                    this@MainActivity,
                    LiveWallpaperService::class.java
                )
            )
        }
    }
}