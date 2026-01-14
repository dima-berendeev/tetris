package nl.berendeev.game.tetris

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun SevenSegmentDigit(
    digit: Int,
    modifier: Modifier = Modifier.width(10.dp).height(20.dp),
) {
    Spacer(
        modifier = modifier
            .padding(2.dp)
            .drawWithCache {
                onDrawBehind {
                    val segmentThickness= size.width/5
                    val segmentWidth= size.width - 2 * segmentThickness
                    val segmentHeight = (size.height - 3 * segmentThickness) / 2
                    drawSevenSegment(digit, segmentWidth, segmentHeight, segmentThickness)
                }
            }
    )
}

val digitForms = listOf(
    listOf(true, true, true, true, true, true, false),
    listOf(false, true, true, false, false, false, false),
    listOf(true, true, false, true, true, false, true),
    listOf(true, true, true, true, false, false, true),
    listOf(false, true, true, false, false, true, true),
    listOf(true, false, true, true, false, true, true),
    listOf(true, false, true, true, true, true, true),
    listOf(true, true, true, false, false, false, false),
    listOf(true, true, true, true, true, true, true),
    listOf(true, true, true, true, false, true, true)
)

val segmentDrawers = listOf(
    DrawScope::drawSegmentA,
    DrawScope::drawSegmentB,
    DrawScope::drawSegmentC,
    DrawScope::drawSegmentD,
    DrawScope::drawSegmentE,
    DrawScope::drawSegmentF,
    DrawScope::drawSegmentG,
)

fun DrawScope.drawSegmentA(w: Float, h: Float, gap: Float, color: Color){
    drawRoundRect(color = color, topLeft = Offset(gap, 0f), size = Size(w, gap))
}

fun DrawScope.drawSegmentB(w: Float, h: Float, gap: Float, color: Color){
    drawRect(color = color, topLeft = Offset(w + gap, gap), size = Size(gap, h))
}

fun DrawScope.drawSegmentC(w: Float, h: Float, gap: Float, color: Color){
    drawRect(color = color, topLeft = Offset(w + gap, h + 2 * gap), size = Size(gap, h))
}

fun DrawScope.drawSegmentD(w: Float, h: Float, gap: Float, color: Color){
    drawRect(color = color, topLeft = Offset(gap, 2 * h + 2 * gap), size = Size(w, gap))
}

fun DrawScope.drawSegmentE(w: Float, h: Float, gap: Float, color: Color){
    drawRect(color = color, topLeft = Offset(0f, h + 2 * gap), size = Size(gap, h))
}

fun DrawScope.drawSegmentF(w: Float, h: Float, gap: Float, color: Color){
    drawRect(color = color, topLeft = Offset(0f, gap), size = Size(gap, h))
}

fun DrawScope.drawSegmentG(w: Float, h: Float, gap: Float, color: Color){
    drawRect(color = color, topLeft = Offset(gap, h + gap), size = Size(w, gap))
}

fun DrawScope.drawSevenSegment(digit: Int, w: Float, h: Float, gap: Float) {
    val digitForm = digitForms[digit]
    digitForm.forEachIndexed { segmentIndex,segmentEnabled->
        val color = if(segmentEnabled) TetrisTheme.segmentOnColor else TetrisTheme.segmentOffColor
        val drawer = segmentDrawers[segmentIndex]
        drawer(w,h,gap,color)
    }
}

@Preview
@Composable
fun DigitPreview(){
    Column(modifier = Modifier.background(TetrisTheme.EmptyCellColor)){
        Row{
            SevenSegmentDigit(0)
            SevenSegmentDigit(1)
            SevenSegmentDigit(2)
        }
        Row{
            SevenSegmentDigit(3)
            SevenSegmentDigit(4)
            SevenSegmentDigit(5)
        }

        Row{
            SevenSegmentDigit(7)
            SevenSegmentDigit(8)
            SevenSegmentDigit(9)
        }
    }
}
