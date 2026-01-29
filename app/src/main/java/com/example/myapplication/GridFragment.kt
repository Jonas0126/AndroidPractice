package com.example.myapplication

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

/**
 * 顯示格子列表的 Fragment。
 * 透過不同的 spanSize 讓格子大小不一致。
 */
class GridFragment : Fragment(R.layout.fragment_grid) {
    /*
     * Fragment 生命週期速記：
     * onCreate -> onCreateView -> onViewCreated -> onStart -> onResume
     * onPause -> onStop -> onDestroyView -> onDestroy
     * 這裡在 onViewCreated 設定 RecyclerView。
     */

    /**
     * 點擊回呼介面，由父 Fragment 實作。
     */
    interface Callback {
        fun onGridItemSelected(item: GridItem)
    }

    private var callback: Callback? = null

    // 示範資料，之後可替換成真實資料來源。
    private val items: List<GridItem> by lazy { buildItems() }

    /**
     * Fragment 綁定到 context 時呼叫：取得 parentFragment 作為回呼。
     */
    override fun onAttach(context: Context) {
        super.onAttach(context)
        callback = parentFragment as? Callback
    }

    /**
     * Fragment 解除綁定時呼叫：清空 callback 避免記憶體洩漏。
     */
    override fun onDetach() {
        super.onDetach()
        callback = null
    }

    /**
     * 畫面建立後呼叫：設定 RecyclerView 的版面與 Adapter。
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler(view)
    }

    private fun setupRecycler(view: View) {
        val recycler = view.findViewById<RecyclerView>(R.id.grid_recycler)
        val spanCount = 1
        val layoutManager = GridLayoutManager(requireContext(), spanCount)
        layoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                return items[position].spanSize.coerceAtMost(spanCount)
            }
        }

        recycler.layoutManager = layoutManager
        recycler.adapter = GridAdapter(items) { item ->
            callback?.onGridItemSelected(item)
        }
    }

    /**
     * 建立示範資料：
     * - 每 5 個 item 其中 1 個會佔 2 欄
     */
    private fun buildItems(): List<GridItem> {
        return List(100) { index ->
            val number = index + 1
            val spanSize = 1
            GridItem(
                title = "Cell $number",
                description = "Details for $number",
                spanSize = spanSize
            )
        }
    }
}
