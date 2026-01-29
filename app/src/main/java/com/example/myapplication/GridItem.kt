package com.example.myapplication

/**
 * Grid 單一格子的資料模型。
 * spanSize 決定此格子在 GridLayoutManager 中要佔幾個欄位。
 */
data class GridItem(
    val title: String,
    val description: String,
    val spanSize: Int
)
