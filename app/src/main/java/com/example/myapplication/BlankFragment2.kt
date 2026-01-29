package com.example.myapplication

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment

/**
 * Tab B 的宿主 Fragment：顯示格子列表並切換到詳情卡片。
 * 實作 GridFragment.Callback 以接收點擊事件。
 */
class BlankFragment2 : Fragment(R.layout.fragment_blank2), GridFragment.Callback {
    /*
     * Fragment 生命週期速記：
     * onCreate -> onCreateView -> onViewCreated -> onStart -> onResume
     * onPause -> onStop -> onDestroyView -> onDestroy
     * 這裡在 onViewCreated 把子 Fragment 放進容器。
     */

    /**
     * 畫面建立後呼叫：把 GridFragment 放到容器裡。
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        showGridIfNeeded()
        setupBackHandler()
    }

    /**
     * 格子被點擊時呼叫：切換成詳情卡片並加入返回堆疊。
     */
    override fun onGridItemSelected(item: GridItem) {
        navigateToDetail(item)
    }

    /**
     * 只在第一次建立時顯示 GridFragment。
     * 避免旋轉螢幕或重建時重複加入。
     */
    private fun showGridIfNeeded() {
        if (childFragmentManager.findFragmentById(R.id.tab_b_container) != null) return
        childFragmentManager.beginTransaction()
            .replace(R.id.tab_b_container, GridFragment())
            .commit()
    }

    /**
     * 攔截返回鍵：
     * - 若 childFragmentManager 有返回堆疊，先回到 Grid
     * - 否則交回給 Activity
     */
    private fun setupBackHandler() {
        requireActivity().onBackPressedDispatcher.addCallback(
            viewLifecycleOwner,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    if (!childFragmentManager.popBackStackImmediate()) {
                        isEnabled = false
                        requireActivity().onBackPressedDispatcher.onBackPressed()
                    }
                }
            }
        )
    }

    /**
     * 切換到 DetailFragment，並加入 child back stack。
     */
    private fun navigateToDetail(item: GridItem) {
        childFragmentManager.beginTransaction()
            .replace(R.id.tab_b_container, DetailFragment.newInstance(item))
            .addToBackStack(null)
            .commit()
    }
}
