package com.example.myapplication

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment


/**
 * Tab A：模擬位置與時間的 Fragment。
 * 繼承 Fragment 以取得完整生命週期。
 */
class BlankFragment1 : Fragment(R.layout.fragment_blank1) {
    /*
     * Fragment 生命週期速記：
     * onCreate -> onCreateView -> onViewCreated -> onStart -> onResume
     * onPause -> onStop -> onDestroyView -> onDestroy
     * 因為畫面已經被建立，所以用 onViewCreated 來綁定 View。
     */

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        showMapFragmentIfNeeded()
    }

    /**
     * 只在第一次建立時把 TWMapFragment 放進容器，避免重複替換。
     * 這裡使用 childFragmentManager，代表 Fragment 內嵌 Fragment。
     */
    private fun showMapFragmentIfNeeded() {
        if (childFragmentManager.findFragmentById(R.id.tab_a_container) != null) return
        childFragmentManager.beginTransaction()
            .replace(R.id.tab_a_container, TWMapFragment())
            .commit()
    }
}
