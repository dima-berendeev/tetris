package nl.berendeev.game.tetris

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.milliseconds

class LogicTest {

    @Test
    fun rotatePosnCw() {
        assertEquals(
            expected = Posn(2, 0),
            actual = rotatePosnCw(Posn(0, 0), PosnF(1f, 1f))
        )
        assertEquals(
            expected = Posn(1, 1),
            actual = rotatePosnCw(Posn(1, 1), PosnF(1f, 1f))
        )
    }

    @Test
    fun orientTRight() {
        val tGeometry = TetrominoType.T.toGeometry()
        assertEquals(
            expected = setOf(
                Posn(1, 0),
                Posn(1, 1),
                Posn(1, 2),
                Posn(2, 1),
            ),
            actual = orientAllPosn(tGeometry.positions, tGeometry.pivot, Orientation.Right)
        )
    }

    @Test
    fun orientTDown() {
        val tGeometry = TetrominoType.T.toGeometry()
        assertEquals(
            expected = setOf(
                Posn(0, 1),
                Posn(1, 1),
                Posn(2, 1),
                Posn(1, 2)
            ),
            actual = orientAllPosn(tGeometry.positions, tGeometry.pivot, Orientation.Down)
        )
    }

    @Test
    fun orientTLeft() {
        val tGeometry = TetrominoType.T.toGeometry()
        assertEquals(
            expected = setOf(
                Posn(0, 1),
                Posn(1, 0),
                Posn(1, 1),
                Posn(1, 2)
            ),
            actual = orientAllPosn(tGeometry.positions, tGeometry.pivot, Orientation.Left)
        )
    }

    @Test
    fun testRotateTetrominoInGame() {
        val originalGame = Game(Cap.Empty, Orientation.Up, Posn(5, 5), TetrominoType.T, emptySet(), 500.milliseconds, 0)
        val actualGame = rotateGameCw(originalGame)
        assertEquals(
            expected = Orientation.Right,
            actual = actualGame.orientation
        )
        assertEquals(
            expected = setOf(Posn(6,5), Posn(6,6),Posn(6,7),Posn(7,6)),
            actual = actualGame.tetrominoAsCapBlocks
        )
    }
}