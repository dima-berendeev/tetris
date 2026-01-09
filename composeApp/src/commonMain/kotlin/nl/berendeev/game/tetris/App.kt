package nl.berendeev.game.tetris

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.onKeyEvent
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.time.Duration.Companion.milliseconds
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
@Composable
@Preview
fun App() {
    MaterialTheme {
        var game by remember {
            mutableStateOf(createNewGame())
        }
        val focusRequester = remember { FocusRequester() }
        Canvas(
            modifier = Modifier
                .aspectRatio(Cap.WIDTH / Cap.HEIGHT.toFloat())
                .focusRequester(focusRequester)
                .focusable()
                .onKeyEvent { event: KeyEvent ->
                    game = handleKeyEvent(game, event)
                    true
                }
                .fillMaxSize()
        ) {
            renderGame(game)
        }

        LaunchedEffect(Unit) {
            focusRequester.requestFocus()
            while (true) {
                ensureActive()
                delay(500.milliseconds)
                game = handleTick(game).also {
                    println(it)
                }
            }
        }
    }
}
