package com.example.myapplication

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment

/**
 * 用程式碼建立 TextView 的簡單 Fragment（不用 XML）。
 * 適合學習如何以程式動態建立畫面。
 */
class SimpleFragment : Fragment() {
    /*
     * Fragment 生命週期速記：
     * onCreate -> onCreateView -> onViewCreated -> onStart -> onResume
     * onPause -> onStop -> onDestroyView -> onDestroy
     * 因為用程式建立 View，所以覆寫 onCreateView。
     */

    /**
     * 建立畫面時呼叫：這裡直接用程式建立 TextView。
     */
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val textView = TextView(requireContext())
        textView.text = requireArguments().getString("text")
        textView.gravity = Gravity.CENTER
        textView.textSize = 24f
        return textView
    }

    companion object {
        /**
         * 建立 Fragment 的工廠方法，並帶入文字參數。
         */
        fun newInstance(text: String): SimpleFragment {
            val fragment = SimpleFragment()
            fragment.arguments = bundleOf("text" to text)
            return fragment
        }
    }
}
