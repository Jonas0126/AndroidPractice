package com.example.myapplication

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

/**
 * ViewPager2 的 Adapter：提供每個頁籤對應的 Fragment。
 * 繼承 FragmentStateAdapter 以自動管理 Fragment 生命週期。
 */
class MyPagerAdapter(activity: FragmentActivity)
    : FragmentStateAdapter(activity) {

    /**
     * ViewPager 需要知道總頁數。
     * 這裡固定兩頁：Tab A / Tab B。
     */
    override fun getItemCount(): Int = 2

    /**
     * 依照 position 建立頁面 Fragment。
     * position 由 ViewPager2 提供。
     */
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> BlankFragment1()
            1 -> BlankFragment2()
            else -> throw IllegalArgumentException()
        }
    }
}
