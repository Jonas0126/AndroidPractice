package com.example.myapplication

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MountainListFragment : Fragment(R.layout.mountain_fragment) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val countyName = requireArguments().getString(ARG_NAME).orEmpty()

        val items = buildItems(countyName)
        setupRecycler(view, items)
        setupBack(view)
    }

    private fun buildItems(countyName: String): List<MountainItem> {
        return List(20) { index ->
            val number = index + 1
            MountainItem(
                name = "$countyName - Mountain $number",
                description = "Details for $countyName mountain $number"
            )
        }
    }

    /**
     * 建立 RecyclerView 與 Adapter，並處理 item 點擊。
     */
    private fun setupRecycler(view: View, items: List<MountainItem>) {
        val recycler = view.findViewById<RecyclerView>(R.id.mountain_recycler)
        recycler.layoutManager = GridLayoutManager(requireContext(), 1)
        recycler.adapter = MountainAdapter(items) { item ->
            parentFragmentManager.beginTransaction()
                .replace(R.id.tab_a_container, MountainDetailFragment.newInstance(item))
                .addToBackStack(null)
                .commit()
        }
    }

    /**
     * 設定返回按鈕行為。
     */
    private fun setupBack(view: View) {
        view.findViewById<View>(R.id.mountain_back).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    companion object {
        private const val ARG_NAME = "arg_name"

        fun newInstance(countyName: String): MountainListFragment {
            return MountainListFragment().apply {
                arguments = bundleOf(ARG_NAME to countyName)
            }
        }
    }
}
