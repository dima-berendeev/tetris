package nl.berendeev.game.tetris

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun App() {
    MaterialTheme {
        var game by remember {
            mutableStateOf(createNewGame())
        }
        val focusRequester = remember { FocusRequester() }
        Box(
            modifier = Modifier.wrapContentSize()
                .focusRequester(focusRequester)
                .focusable()
                .onKeyEvent { event: KeyEvent ->
                    game = handleKeyEvent(game, event)
                    true
                }) {
            Cap(game)
        }

        LaunchedEffect(Unit) {
            focusRequester.requestFocus()
            while (true) {
                ensureActive()
                delay(500.milliseconds)
                game = handleTick(game).also {
                    println("After tick $it")
                }
            }
        }
    }
}

@Composable
private fun Cap(game: Game) {

    Spacer(
        modifier = Modifier
            .border(2.dp, color = TetrisTheme.CapBorderColor)
            .background(color = TetrisTheme.EmptyCellColor)
            .aspectRatio(Cap.WIDTH / Cap.HEIGHT.toFloat())
            .drawWithCache {
                val blockGeometry = blockGeometry(size)
                onDrawBehind {
                    renderGame(game, blockGeometry)
                }
            }
    )
}


@Preview
@Composable
fun CapPreview() {
    val game = remember {
        val cap = Cap.Empty
            .set(0, Cap.HEIGHT - 1, BlockType.S)
            .set(3, Cap.HEIGHT - 1, BlockType.T)
            .set(1, Cap.HEIGHT - 2, BlockType.I)
            .set(1, Cap.HEIGHT - 1, BlockType.J)
        Game(
            cap = cap,
            orientation = Orientation.Up,
            tetrominoLeftTop = Posn(5, 2),
            tetrominoType = TetrominoType.Z,
            tetrominoAsCapBlocks = emptySet()
        ).updateTetrominoAsCapBlocks()
    }

    Cap(game)
}
