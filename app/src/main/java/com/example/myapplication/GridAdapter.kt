package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * RecyclerView Adapter：把 GridItem 資料轉成畫面上的格子。
 */
class GridAdapter(
    private val items: List<GridItem>,
    private val onClick: (GridItem) -> Unit
) : RecyclerView.Adapter<GridAdapter.TileViewHolder>() {

    /**
     * ViewHolder 只負責拿到 item 內的元件參考。
     */
    class TileViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tile_title)

        /**
         * 綁定資料與點擊事件。
         * ViewHolder 內部負責更新自身 UI。
         */
        fun bind(item: GridItem, onClick: (GridItem) -> Unit) {
            title.text = item.title
            itemView.setOnClickListener { onClick(item) }
        }
    }

    /**
     * 建立新的 item 視圖（滑到新的位置時會需要）。
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TileViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_grid_tile, parent, false)
        return TileViewHolder(view)
    }

    /**
     * 把資料綁定到已經建立好的 ViewHolder 上。
     */
    override fun onBindViewHolder(holder: TileViewHolder, position: Int) {
        val item = items[position]
        holder.bind(item, onClick)
    }

    /**
     * 回傳資料數量。
     */
    override fun getItemCount(): Int = items.size
}
