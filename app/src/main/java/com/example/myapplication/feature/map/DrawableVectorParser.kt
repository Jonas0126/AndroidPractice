package com.example.myapplication.feature.map

import android.content.Context
import android.graphics.Path
import android.graphics.RectF
import androidx.core.graphics.PathParser
import org.xmlpull.v1.XmlPullParser

object DrawableVectorParser {

    data class NamedPath(
        val name: String,
        val path: Path
    )

    fun parseNamedPathsFromDrawable(context: Context, drawableResId: Int): List<NamedPath> {
        val parser = context.resources.getXml(drawableResId)
        val result = mutableListOf<NamedPath>()
        val bounds = RectF()

        while (true) {
            val event = parser.next()
            if (event == XmlPullParser.END_DOCUMENT) break

            if (event == XmlPullParser.START_TAG && parser.name == "path") {
                val name = getAttributeValue(parser, "name") ?: continue
                val pathData = getAttributeValue(parser, "pathData") ?: continue

                val path = parsePath(pathData) ?: continue

                // 過濾掉超小點（你原檔有很多 0 半徑點）
                path.computeBounds(bounds, true)
                if (bounds.width() < 1f && bounds.height() < 1f) continue

                result.add(NamedPath(name, path))
            }
        }

        return result
    }

    /**
     * 將 pathData 字串轉成 Path。
     * 解析失敗時回傳 null。
     */
    private fun parsePath(pathData: String): Path? {
        return try {
            PathParser.createPathFromPathData(pathData)
        } catch (_: Exception) {
            null
        }
    }

    /**
     * 從 XmlPullParser 讀取指定屬性的值。
     */
    private fun getAttributeValue(parser: XmlPullParser, localName: String): String? {
        for (i in 0 until parser.attributeCount) {
            if (parser.getAttributeName(i) == localName) {
                return parser.getAttributeValue(i)
            }
        }
        return null
    }
}
