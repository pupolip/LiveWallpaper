package com.marat.livewallpaper.scene

import com.marat.livewallpaper.data.TimeProvider

class SceneManager( private val timeProvider : TimeProvider) {
    var wallpaperOffset: Float = 0f // сделать позднее приватным и добавить апдейтер для доступа к полю
    fun getCurrentState(): SceneState {

        val time = timeProvider.getCurrentTime()

        return SceneState(timeOfDay = timeProvider.getTimeOfDay(),hour = time.hour,
            minute = time.minute,
            second = time.second,
            wallpaperOffset = wallpaperOffset)

    }
}