package nl.berendeev.game.tetris

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

val segmentOnColor = Color(0xFFFFD700)
val segmentOffColor = Color(0xFF555555)


val digitSegments = mapOf(
    '0' to listOf(true, true, true, true, true, true, false),
    '1' to listOf(false, true, true, false, false, false, false),
    '2' to listOf(true, true, false, true, true, false, true),
    '3' to listOf(true, true, true, true, false, false, true),
    '4' to listOf(false, true, true, false, false, true, true),
    '5' to listOf(true, false, true, true, false, true, true),
    '6' to listOf(true, false, true, true, true, true, true),
    '7' to listOf(true, true, true, false, false, false, false),
    '8' to listOf(true, true, true, true, true, true, true),
    '9' to listOf(true, true, true, true, false, true, true)
)

@Composable
fun SevenSegmentDigit(
    digit: Char,
    modifier: Modifier = Modifier,
    segmentWidth: Dp = 10.dp,
    segmentHeight: Dp = 30.dp,
    segmentGap: Dp = 4.dp,
) {
    Spacer(modifier = modifier
        .width(segmentWidth*2.5f)
        .height(segmentHeight * 3)
        .drawWithCache {
        onDrawBehind {
            drawSevenSegment(digit, segmentWidth.toPx(), segmentHeight.toPx(), segmentGap.toPx())
        }
    }
    )
}


fun DrawScope.drawSevenSegment(digit: Char, w: Float, h: Float, gap: Float) {
    val segments = digitSegments[digit]!!
    val positions = listOf(
        // A
        Offset(gap, 0f) to Size(w, gap),
        // B
        Offset(w + gap, gap) to Size(gap, h),
        // C
        Offset(w + gap, h + 2 * gap) to Size(gap, h),
        // D
        Offset(gap, 2 * h + 2 * gap) to Size(w, gap),
        // E
        Offset(0f, h + 2 * gap) to Size(gap, h),
        // F
        Offset(0f, gap) to Size(gap, h),
        // G
        Offset(gap, h + gap) to Size(w, gap)
    )

    for (i in segments.indices) {
        drawRect(
            color = if (segments[i]) segmentOnColor else segmentOffColor,
            topLeft = positions[i].first,
            size = positions[i].second
        )
    }
}