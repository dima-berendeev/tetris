package nl.berendeev.game.tetris

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.key.*
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun App() {
    MaterialTheme {
        val store = remember {
            StateHolder(createNewGame())
        }
        val game by store.state.collectAsStateWithLifecycle()
        val fallInterval = game.fallInterval
        LaunchedEffect(fallInterval) {
            while (true) {
                ensureActive()
                delay(fallInterval)
                store.dispatch(Action.OnTick)
            }
        }

        val focusRequester = remember { FocusRequester() }
        LaunchedEffect(Unit) {
            focusRequester.requestFocus()
        }
        Screen(
            game = game,
            modifier = Modifier
                .focusRequester(focusRequester)
                .focusable()
                .onKeyEvent { event: KeyEvent ->
                    keyEventToAction(event)?.let {
                        store.dispatch(it)
                    }
                    true
                })
    }
}

@Composable
fun Screen(game: Game, modifier: Modifier = Modifier) {
    Row(modifier = modifier) {
        Cap(
            game,
            modifier = Modifier.fillMaxHeight()
        )

        Box(
            modifier = Modifier.fillMaxSize()
                .background(TetrisTheme.EmptyCellColor)
        ) {
            Row(modifier = Modifier
//                .align(Alignment.TopCenter)
                .padding(50.dp)){
                val stringScore = game.score.toString()
                val digit2 = stringScore.getOrNull(2)?:'0'

                SevenSegmentDigit(
                    digit = digit2,
                )
                val digit1 = stringScore.getOrNull(1)?:'0'
                SevenSegmentDigit(
                    digit = digit1,
                )
                val digit0 = stringScore[0]
                SevenSegmentDigit(
                    digit = digit0,
                )
            }

        }
    }
}


@Composable
private fun Cap(game: Game, modifier: Modifier = Modifier) {
    Spacer(
        modifier = modifier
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


fun keyEventToAction(keyEvent: KeyEvent): Action? {
    return when (keyEvent.type) {
        KeyEventType.KeyDown -> {
            when (keyEvent.key) {
                Key.DirectionLeft -> Action.LeftPressed
                Key.DirectionRight -> Action.RightPressed
                Key.DirectionUp -> Action.UpPressed
                Key.DirectionDown -> Action.DownPressed
                else -> null
            }
        }

        KeyEventType.KeyUp -> {
            when (keyEvent.key) {
                Key.DirectionDown -> Action.DownReleased
                else -> null
            }
        }

        else -> null
    }
}

@Preview(widthDp = 600, heightDp = 400)
@Composable
fun ScreenPreview() {
    val game = remember {
        val cap = Cap.Empty
            .set(0, Cap.HEIGHT - 1, BlockType.S)
            .set(3, Cap.HEIGHT - 1, BlockType.T)
            .set(1, Cap.HEIGHT - 2, BlockType.I)
            .set(1, Cap.HEIGHT - 1, BlockType.J)
        createNewGame(tetrominoType = TetrominoType.Z).copy(cap = cap, score = 105)
    }

    Screen(game)
}
