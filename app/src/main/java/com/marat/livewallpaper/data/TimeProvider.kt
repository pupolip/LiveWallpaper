package com.marat.livewallpaper.data

import com.marat.livewallpaper.scene.TimeOfDay
import java.time.LocalTime

class TimeProvider {

    fun getTimeOfDay(): TimeOfDay{
        val hour = LocalTime.now().hour
        return when(hour){
            in 6..10-> TimeOfDay.MORNING
            in 11..17 -> TimeOfDay.DAY
            in 18..21 -> TimeOfDay.EVENING
            in 22..24 -> TimeOfDay.LATEEVENING
            else -> TimeOfDay.NIGHT

        }
    }
    fun getMinute(): TimeOfDay{
        val minute = LocalTime.now().minute
        return when(minute){
            in 6..10-> TimeOfDay.MORNING
            in 11..17 -> TimeOfDay.DAY
            in 18..21 -> TimeOfDay.EVENING
            in 22..29 -> TimeOfDay.LATEEVENING
            else -> TimeOfDay.NIGHT

        }
    }
    fun getCurrentTime(): LocalTime{
        val hour = LocalTime.now().hour
        val minute = LocalTime.now().minute
        val second = LocalTime.now().second
        return (LocalTime.now())
    }



}