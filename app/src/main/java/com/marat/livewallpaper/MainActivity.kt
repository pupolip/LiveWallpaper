package com.marat.livewallpaper

import android.app.WallpaperManager
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import com.marat.livewallpaper.wallpaper.LiveWallpaperService

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val intent = Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER).apply {
            putExtra(
                WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,
                android.content.ComponentName(
                    this@MainActivity,
                    LiveWallpaperService::class.java
                )
            )
        }

        startActivity(intent)
        finish()
    }
}