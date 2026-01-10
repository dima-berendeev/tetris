package nl.berendeev.game.tetris

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.DrawScope
import org.jetbrains.compose.ui.tooling.preview.Preview

fun DrawScope.renderGame(game: Game) {
    drawSettled(game)
    drawTetromino(game)
}

private fun DrawScope.drawTetromino(game: Game) {
    game.tetrominoAsCapBlocks.forEach {
        val tetrominoStyle = game.tetrominoType.toBlockType().toStyle()
        tetrominoStyle?.let { style -> drawBlock(calculateBlockOffset(it.x, it.y, size), calculateBlockSize(size), style) }
    }
}

private const val gapK = 0.1f

fun calculateBlockSize(capSize: Size): Size {
    val blockWidth = capSize.width / (gapK * Cap.WIDTH + gapK + Cap.WIDTH)
    return Size(blockWidth, blockWidth)
}

fun calculateBlockOffset(x: Int, y: Int, capSize: Size): Offset {
    val blockSize = calculateBlockSize(capSize)
    val gapPx = blockSize.width * gapK
    return Offset(
        x * (blockSize.width + gapPx)+gapPx,
        y * (blockSize.height + gapPx)+gapPx
    )
}

fun DrawScope.drawSettled(game: Game) {
    for (y in 0..<Cap.HEIGHT) {
        for (x in 0..<Cap.WIDTH) {
            val blockType = game.cap[x, y]
            blockType.toStyle()?.let { style ->
                drawBlock(calculateBlockOffset(x, y, size), calculateBlockSize(size), style)
            }
        }
    }
}

fun BlockType.toStyle(): TetrominoStyle? =
    when (this) {
        BlockType.T -> TetrisTheme.T
        BlockType.S -> TetrisTheme.S
        BlockType.Z -> TetrisTheme.Z
        BlockType.J -> TetrisTheme.J
        BlockType.L -> TetrisTheme.L
        BlockType.I -> TetrisTheme.I
        BlockType.O -> TetrisTheme.O
        BlockType.Clearing -> null
        BlockType.Empty -> null
    }


fun DrawScope.drawBlock(
    offset: Offset,
    size: Size,
    style: TetrominoStyle,
) {
    drawRect(
        topLeft = offset,
        size = size,
        color = style.borderColor,
    )
    val borderPx = size.width * 0.1f

    drawRect(
        color = style.baseColor,
        topLeft = Offset(offset.x + borderPx, offset.y + borderPx),
        size = Size(size.width - 2 * borderPx, size.height - 2 * borderPx)
    )
}


@Preview
@Composable
fun BlockPreview() {
    MaterialTheme {
        Canvas(
            modifier = Modifier
                .aspectRatio(Cap.WIDTH / Cap.HEIGHT.toFloat())
        ) {
            drawBlock(Offset.Zero, Size(100f, 100f), TetrisTheme.T)
        }
    }
}


@Preview
@Composable
fun RenderPreview() {
    val game = remember {
        val cap = Cap.Empty
            .set(0, Cap.HEIGHT-1, BlockType.S)
            .set(3, Cap.HEIGHT-1, BlockType.T)
            .set(1, Cap.HEIGHT-2, BlockType.I)
            .set(1, Cap.HEIGHT-1, BlockType.J)
        Game(
            cap = cap,
            orientation = Orientation.Up,
            tetrominoLeftTop = Posn(5, 0),
            tetrominoType = TetrominoType.T,
            tetrominoAsCapBlocks = emptySet()
        ).updateTetrominoAsCapBlocks()
    }

    MaterialTheme {
        Canvas(
            modifier = Modifier
                .aspectRatio(Cap.WIDTH / Cap.HEIGHT.toFloat())
        ) {
            renderGame(game)
        }
    }
}

