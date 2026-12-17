package com.mk.dashboard.widgets.builtin

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mk.dashboard.core.format.headingLabel
import com.mk.dashboard.ui.theme.DashColors
import com.mk.dashboard.widgets.WidgetScope
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.roundToInt

/** GPS course-over-ground compass. It intentionally does not use the phone's magnetic sensors. */
@Composable
internal fun CompassWidget(scope: WidgetScope) {
    val heading = scope.live.headingDeg
    if (heading == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("GPS HEADING --", style = clusterStyle(11f, FontWeight.SemiBold, DashColors.TextSecondary))
        }
        return
    }
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val radius = size.minDimension * 0.38f
            val center = androidx.compose.ui.geometry.Offset(size.width / 2f, size.height / 2f)
            drawCircle(DashColors.Outline, radius, center, style = Stroke(2.dp.toPx()))
            for (i in 0 until 4) {
                val angle = Math.toRadians((i * 90 - 90).toDouble())
                drawLine(Color.White.copy(alpha = 0.65f),
                    androidx.compose.ui.geometry.Offset(center.x + cos(angle).toFloat() * radius * 0.78f, center.y + sin(angle).toFloat() * radius * 0.78f),
                    androidx.compose.ui.geometry.Offset(center.x + cos(angle).toFloat() * radius * 0.94f, center.y + sin(angle).toFloat() * radius * 0.94f), 2.dp.toPx())
            }
            val a = Math.toRadians((heading - 90f).toDouble())
            drawLine(DashColors.Danger, center, androidx.compose.ui.geometry.Offset(center.x + cos(a).toFloat() * radius * 0.72f, center.y + sin(a).toFloat() * radius * 0.72f), 3.dp.toPx())
            drawCircle(DashColors.TextPrimary, 4.dp.toPx(), center)
        }
        Text("${headingLabel(heading)}  ${heading.roundToInt()}°", modifier = Modifier.align(Alignment.BottomCenter),
            style = clusterStyle((scope.size.height.value * 0.22f).coerceIn(10f, 22f), FontWeight.Bold, DashColors.TextPrimary))
    }
}
