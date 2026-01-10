package nl.berendeev.game.tetris

import kotlinx.collections.immutable.persistentListOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LogicClearLinesTest {

    @Test
    fun isCompletedLine() {
       val line = persistentListOf(BlockType.T, BlockType.T)
        assertTrue(line.isCompletedLine())
    }

    @Test
    fun isNotCompletedLine() {
        val line = persistentListOf(BlockType.Empty, BlockType.T)
        assertFalse(line.isCompletedLine())
    }

    @Test
    fun deleteCompletedLines(){
        var cap = Cap.Empty
        for (x in 0..<Cap.WIDTH){
            cap = cap.set(x,0, BlockType.T)
        }
        val actualCap = cap.deleteCompletedLines()
        assertEquals(Cap.HEIGHT-1, actualCap.lines.size)
    }
}
