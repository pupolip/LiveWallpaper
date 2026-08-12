package com.marat.livewallpaper.wallpaper;

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.marat.livewallpaper.R
import com.marat.livewallpaper.renderer.ImageLayer
import java.util.UUID


class LayerAdapter(private val layers: MutableList<ImageLayer> = mutableListOf<ImageLayer>()) : RecyclerView.Adapter<LayerAdapter.LayerViewHolder>(){
    var onLayerClick: ((ImageLayer) -> Unit)? = null
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LayerViewHolder {
        val view: View = LayoutInflater.from(parent.getContext()).inflate(R.layout.layer_layout, parent, false)
        return LayerViewHolder(view)
    }

    override fun onBindViewHolder(holder: LayerViewHolder, position: Int) {
        holder.bind(layers[position])
        val layer = layers[position]
        holder.itemView.setOnClickListener {
            onLayerClick?.invoke(layer)
        }
    }

    override fun getItemCount(): Int {
        return layers.size
    }
    fun getSelectedLayer(id: UUID): ImageLayer? {
        return layers.find { it.id == id }
    }
    fun submitList(newLayers: List<ImageLayer>) {
        layers.clear()
        layers.addAll(newLayers)
        notifyDataSetChanged()
    }

class LayerViewHolder(view: View) : RecyclerView.ViewHolder(view){
    var tvDate: TextView = itemView.findViewById<android.widget.TextView?>(R.id.textLayerName)
    var boundLayer: ImageLayer? = null
    fun bind(layer: ImageLayer) {
        this.boundLayer = layer
        tvDate.text = layer.id.toString()
    }
}



}