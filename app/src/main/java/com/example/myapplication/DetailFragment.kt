package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment

/**
 * 詳情頁 Fragment：顯示被點擊格子的資訊。
 */
class DetailFragment : Fragment(R.layout.fragment_detail) {
    /*
     * Fragment 生命週期速記：
     * onCreate -> onCreateView -> onViewCreated -> onStart -> onResume
     * onPause -> onStop -> onDestroyView -> onDestroy
     * 這裡在 onViewCreated 讀取參數並設定 UI。
     */

    /**
     * 畫面建立後呼叫：讀取 arguments 並更新畫面文字。
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bindArgs(view)
        setupBack(view)
    }

    private fun bindArgs(view: View) {
        val title = requireArguments().getString(ARG_TITLE).orEmpty()
        val body = requireArguments().getString(ARG_BODY).orEmpty()
        view.findViewById<TextView>(R.id.detail_title).text = title
        view.findViewById<TextView>(R.id.detail_body).text = body
    }

    /**
     * 設定返回按鈕行為：回到上一個 Fragment。
     */
    private fun setupBack(view: View) {
        view.findViewById<View>(R.id.detail_back).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    companion object {
        // arguments 的 key（用來讀寫 Bundle）。
        private const val ARG_TITLE = "arg_title"
        private const val ARG_BODY = "arg_body"

        /**
         * 建立 Fragment 的工廠方法（把資料包進 arguments）。
         */
        fun newInstance(item: GridItem): DetailFragment {
            val fragment = DetailFragment()
            fragment.arguments = bundleOf(
                ARG_TITLE to item.title,
                ARG_BODY to item.description
            )
            return fragment
        }
    }
}
