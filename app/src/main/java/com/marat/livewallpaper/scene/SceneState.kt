package com.marat.livewallpaper.scene

data class SceneState (
    val timeOfDay : TimeOfDay,
    val hour: Int,
    val minute: Int,
    val second: Int,
    val wallpaperOffset: Float = 0f)
