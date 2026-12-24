/*
 * ملف جاهز موحّد بواسطة الغراب من مشروع مفتوح المصدر: https://github.com/laurentyhuel/SpinWheelCompose
 * الرخصة: Apache-2.0 (نسختها في licenses/laurentyhuel-spinwheelcompose-LICENSE.txt)
 * الملف الأصلي: app/src/main/java/com/lyh/spintest/util/ColorUtil.kt — عُدّل بتوحيد الحزمة إلى com.mdskun.dinnerdecider.crowdonors.donor1 وترويسة المصدر والربط في سجلّ المانحين فقط.
 */
package com.mdskun.dinnerdecider.crowdonors.donor1import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

fun String.toColor(): Color {
    return if (this.length == 6) {
        val r = this.substring(0, 2).toInt(16)
        val g = this.substring(2, 4).toInt(16)
        val b = this.substring(4, 6).toInt(16)
        Color(r, g, b)
    } else {
        Color.White
    }
}

fun List<Color>.toBrush(endY: Float): Brush =
    if (this.size == 1) {
        Brush.verticalGradient(colors = this)
    } else {
        val colorStops = this.mapIndexed { index, color ->
            val stop = if (index == 0) 0f else (index.toFloat() + 1f) / this.size.toFloat()
            Pair(stop, color)
        }.toTypedArray()
        Brush.verticalGradient(
            colorStops = colorStops,
            endY = endY,
        )
    }