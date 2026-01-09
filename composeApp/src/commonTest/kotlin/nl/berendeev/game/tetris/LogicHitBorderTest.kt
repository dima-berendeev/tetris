package nl.berendeev.game.tetris

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LogicHitBorderTest {

    @Test
    fun testInCap() {
        val positions = setOf(Posn(0, 0))
        assertFalse(hitBorder(positions))
    }

    @Test
    fun testHitLeft() {
        val positions = setOf(Posn(-1, 0), Posn(1, 1))
        assertTrue(hitBorder(positions))
    }

    @Test
    fun testHitRight() {
        val positions = setOf(Posn(Cap.WIDTH,0), Posn(1, 1))
        assertTrue(hitBorder(positions))
    }

    @Test
    fun testHitBottom() {
        val positions = setOf(Posn(0,Cap.HEIGHT), Posn(1, 1))
        assertTrue(hitBorder(positions))
    }
}
