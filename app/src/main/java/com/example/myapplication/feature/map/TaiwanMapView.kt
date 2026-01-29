package com.example.myapplication.feature.map

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Region
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import androidx.core.graphics.toColorInt

/**
 * 台灣地圖的自訂 View：
 * - 接收一組 Path（各縣市/區域輪廓）
 * - 自動縮放置中
 * - 支援點擊命中回呼
 */
class TaiwanMapView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    data class Shape(
        val name: String,
        val path: Path,
        val region: Region
    )

    // 點到某個縣市就回傳 name
    var onCountyClick: ((String) -> Unit)? = null

    private var shapes: List<Shape> = emptyList()
    private var selectedName: String? = null

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = "#6F9C76".toColorInt()
    }

    private val selectedPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = "#FF9800".toColorInt()
    }

    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 2f
        color = Color.WHITE
    }

    private val drawMatrix = Matrix()
    private val inverseMatrix = Matrix()

    private val allBounds = RectF()
    private val tmpBounds = RectF()

    /**
     * 設定要繪製的地圖區塊。
     * 內部會建立 Region 供命中測試使用。
     */
    fun setShapes(namedPaths: List<DrawableVectorParser.NamedPath>) {
        if (namedPaths.isEmpty()) {
            shapes = emptyList()
            selectedName = null
            invalidate()
            return
        }

        updateBoundsFromPaths(namedPaths.map { it.path })
        val clip = buildClipRegion()
        shapes = buildShapes(namedPaths, clip)

        selectedName = null
        invalidate()
    }

    /**
     * View 的繪製入口。
     * 會先計算縮放矩陣，再依序畫出區塊。
     */
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (shapes.isEmpty()) return

        updateBoundsFromShapes()
        if (!updateMatrices()) return

        for (s in shapes) {
            val drawPath = Path(s.path)
            drawPath.transform(drawMatrix)

            val paint = if (selectedName == s.name) selectedPaint else fillPaint
            canvas.drawPath(drawPath, paint)
            canvas.drawPath(drawPath, strokePaint)
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action != MotionEvent.ACTION_DOWN) return true
        if (shapes.isEmpty()) return true

        // 把螢幕座標轉回原始座標（對應原始 Path）
        val pts = floatArrayOf(event.x, event.y)
        inverseMatrix.mapPoints(pts)

        val x = pts[0].toInt()
        val y = pts[1].toInt()

        val hit = shapes.firstOrNull { it.region.contains(x, y) }
        if (hit != null) {
            selectedName = hit.name
            invalidate()
            onCountyClick?.invoke(hit.name)
        }

        return true
    }

    /**
     * 把 NamedPath 轉成可命中的 Shape（含 Region）。
     */
    private fun buildShapes(
        namedPaths: List<DrawableVectorParser.NamedPath>,
        clip: Region
    ): List<Shape> {
        return namedPaths.map { np ->
            val region = Region()
            region.setPath(np.path, clip)
            Shape(np.name, np.path, region)
        }
    }

    /**
     * 計算一組 Path 的總 bounds。
     */
    private fun updateBoundsFromPaths(paths: List<Path>) {
        var first = true
        for (path in paths) {
            path.computeBounds(tmpBounds, true)
            if (first) {
                allBounds.set(tmpBounds)
                first = false
            } else {
                allBounds.union(tmpBounds)
            }
        }
    }

    /**
     * 由 shapes 取得總 bounds。
     */
    private fun updateBoundsFromShapes() {
        updateBoundsFromPaths(shapes.map { it.path })
    }

    /**
     * 建立 Region 的裁切範圍。
     */
    private fun buildClipRegion(): Region {
        return Region(
            allBounds.left.toInt(),
            allBounds.top.toInt(),
            allBounds.right.toInt(),
            allBounds.bottom.toInt()
        )
    }

    /**
     * 計算縮放與平移矩陣。
     * 回傳 false 表示 bounds 無效，無法繪製。
     */
    private fun updateMatrices(): Boolean {
        if (allBounds.width() <= 0f || allBounds.height() <= 0f) return false
        val scaleX = width / allBounds.width()
        val scaleY = height / allBounds.height()
        val scale = minOf(scaleX, scaleY) * 0.98f

        drawMatrix.reset()
        drawMatrix.postTranslate(-allBounds.left, -allBounds.top)
        drawMatrix.postScale(scale, scale)

        val dx = (width - allBounds.width() * scale) / 2f
        val dy = (height - allBounds.height() * scale) / 2f
        drawMatrix.postTranslate(dx, dy)

        drawMatrix.invert(inverseMatrix)
        return true
    }
}
