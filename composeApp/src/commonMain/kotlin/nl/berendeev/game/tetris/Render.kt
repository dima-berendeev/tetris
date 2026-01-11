package nl.berendeev.game.tetris

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.DrawScope
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.time.Duration.Companion.milliseconds

private const val gapK = 0.1f

fun calculateBlockSize(capSize: Size): Size {
    val blockWidth = capSize.width / (gapK * Cap.WIDTH + gapK + Cap.WIDTH)
    return Size(blockWidth, blockWidth)
}

fun blockGeometry(capSize:Size): BlockGeometry {
    val blockSize = calculateBlockSize(capSize)
    val blockGeometry = BlockGeometry(
        size = blockSize,
        gap = blockSize.width * gapK,
        borderRadius = blockSize.width * 0.1f,
        border = blockSize.width * 0.1f
    )
    return blockGeometry
}

data class BlockGeometry(
    val size:Size,
    val gap: Float,
    val border: Float,
    val borderRadius: Float,
)

fun calculateBlockOffset(x: Int, y: Int, geometry:BlockGeometry): Offset {
    return Offset(
        x * (geometry.size.width + geometry.gap)+geometry.gap,
        y * (geometry.size.height + geometry.gap)+geometry.gap
    )
}

fun DrawScope.renderGame(game: Game, blockGeometry: BlockGeometry) {
    drawSettled(game, blockGeometry)
    drawTetromino(game, blockGeometry)
}

private fun DrawScope.drawTetromino(game: Game, blockGeometry: BlockGeometry) {
    game.tetrominoAsCapBlocks.forEach {
        val tetrominoStyle = game.tetrominoType.toBlockType().toStyle()
        tetrominoStyle?.let { style -> drawBlock(
            calculateBlockOffset(it.x, it.y, blockGeometry),
            blockGeometry,
            style
        ) }
    }
}

fun DrawScope.drawSettled(game: Game, blockGeometry: BlockGeometry) {
    for (y in 0..<Cap.HEIGHT) {
        for (x in 0..<Cap.WIDTH) {
            val blockType = game.cap[x, y]
            blockType.toStyle()?.let { style ->
                drawBlock(calculateBlockOffset(x, y, blockGeometry), blockGeometry, style)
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
        BlockType.Empty -> null
    }


fun DrawScope.drawBlock(
    offset: Offset,
    geometry: BlockGeometry,
    style: TetrominoStyle,
) {
    drawRoundRect(
        cornerRadius = CornerRadius(geometry.borderRadius+geometry.border, geometry.borderRadius+geometry.border),
        topLeft = offset,
        size = geometry.size,
        color = style.borderColor,
    )

    drawRoundRect(
        cornerRadius = CornerRadius(geometry.borderRadius, geometry.borderRadius),
        color = style.baseColor,
        topLeft = Offset(offset.x + geometry.border, offset.y + geometry.border),
        size = Size(geometry.size.width - 2 * geometry.border, geometry.size.height - 2 * geometry.border)
    )
}


@Preview(widthDp = 100)
@Composable
fun BlockPreview() {
    MaterialTheme {
        Canvas(
            modifier = Modifier
                .aspectRatio(Cap.WIDTH / Cap.HEIGHT.toFloat())
        ) {
            drawBlock(Offset.Zero, blockGeometry(Size(100f, 100f)), TetrisTheme.T)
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
            tetrominoAsCapBlocks = emptySet(),
            fallInterval = 500.milliseconds
        ).updateTetrominoAsCapBlocks()
    }

    MaterialTheme {
        Spacer(
            modifier = Modifier
                .aspectRatio(Cap.WIDTH / Cap.HEIGHT.toFloat())
                .drawWithCache {
                    val blockGeometry = blockGeometry(size)
                    onDrawBehind {
                        renderGame(game, blockGeometry)
                    }
                }
        )
    }
}

