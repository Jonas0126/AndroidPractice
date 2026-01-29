package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment

class MountainDetailFragment : Fragment(R.layout.fragment_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bindArgs(view)
        setupBack(view)
    }

    /**
     * 讀取 arguments 並顯示到 UI。
     */
    private fun bindArgs(view: View) {
        val name = requireArguments().getString(ARG_NAME).orEmpty()
        val description = requireArguments().getString(ARG_DESC).orEmpty()
        view.findViewById<TextView>(R.id.detail_title).text = name
        view.findViewById<TextView>(R.id.detail_body).text = description
    }

    /**
     * 設定返回按鈕行為。
     */
    private fun setupBack(view: View) {
        view.findViewById<View>(R.id.detail_back).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    companion object {
        private const val ARG_NAME = "arg_name"
        private const val ARG_DESC = "arg_desc"

        fun newInstance(item: MountainItem): MountainDetailFragment {
            return MountainDetailFragment().apply {
                arguments = bundleOf(
                    ARG_NAME to item.name,
                    ARG_DESC to item.description
                )
            }
        }
    }
}
