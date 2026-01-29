package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator


/**
 * 主畫面 Activity（從 AndroidManifest 啟動）。
 * 繼承 AppCompatActivity 以取得完整的生命週期與 ActionBar 支援。
 */
class MainActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var tabLayout: TabLayout

    /**
     * Activity 建立時呼叫：載入版面並把 UI 元件接起來。
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        setupInsets()
        setupPager()
    }

    /**
     * 設定系統欄位的內距，避免內容被狀態列/導覽列遮住。
     * 這是 UI 層面的初始化，不影響資料邏輯。
     */
    private fun setupInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * 設定 ViewPager 與 TabLayout：
     * - ViewPager 綁定 Adapter
     * - TabLayoutMediator 負責 tab 標題與頁面同步
     */
    private fun setupPager() {
        viewPager = findViewById(R.id.pager)
        tabLayout = findViewById(R.id.tab_layout)
        viewPager.adapter = MyPagerAdapter(this)
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Tab A"
                1 -> "Tab B"
                else -> ""
            }
        }.attach()
    }

}
