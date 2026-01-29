package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment

class TWMapFragment : Fragment(R.layout.tw_fragment) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupMap(view)
    }

    private fun setupMap(view: View) {
        val mapView = view.findViewById<com.example.myapplication.feature.map.TaiwanMapView>(R.id.taiwanMapView)
        val paths = com.example.myapplication.feature.map.DrawableVectorParser.parseNamedPathsFromDrawable(
            requireContext(),
            R.drawable.tw
        )
        mapView.setShapes(paths)
        mapView.onCountyClick = { countyName ->
            Toast.makeText(requireContext(), "點到：$countyName", Toast.LENGTH_SHORT).show()
            navigateToMountains(countyName)
        }
    }

    /**
     * 切換到縣市的山列表頁。
     */
    private fun navigateToMountains(countyName: String) {
        parentFragmentManager.beginTransaction()
            .replace(R.id.tab_a_container, MountainListFragment.newInstance(countyName))
            .addToBackStack(null)
            .commit()
    }
}
