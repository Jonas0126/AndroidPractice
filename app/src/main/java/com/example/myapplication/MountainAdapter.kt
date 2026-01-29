package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MountainAdapter(
    private val items: List<MountainItem>,
    private val onClick: (MountainItem) -> Unit
) : RecyclerView.Adapter<MountainAdapter.TileViewHolder>() {
    class TileViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tile_title)

        /**
         * 綁定單一 item 資料與點擊事件。
         */
        fun bind(item: MountainItem, onClick: (MountainItem) -> Unit) {
            name.text = item.name
            itemView.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TileViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_grid_tile, parent, false)
        return TileViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TileViewHolder,
        position: Int
    ) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount(): Int = items.size

}
