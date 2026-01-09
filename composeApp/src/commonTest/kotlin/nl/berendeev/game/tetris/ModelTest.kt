package nl.berendeev.game.tetris

import kotlin.test.Test
import kotlin.test.assertEquals

class CapTest {

    @Test
    fun testSet() {
        val actualCap = Cap.Empty.set(5,5, BlockType.T)
        assertEquals(
            expected = BlockType.T,
            actualCap[5, 5],
        )
    }
}