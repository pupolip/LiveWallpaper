package com.marat.livewallpaper.scene

import com.marat.livewallpaper.renderer.ImageLayer

class Scene {
    private val _layers = mutableListOf<ImageLayer>()
    val layers:List <ImageLayer>
        get() = _layers

    fun getLayer(index: Int): ImageLayer {
        return layers[index]
    }
    fun addLayer(layer: ImageLayer) {
        _layers += layer
    }

    fun removeLayer(layer: ImageLayer) {
        _layers -= layer
    }

    fun clearLayers() {
        _layers.clear()
    }
}