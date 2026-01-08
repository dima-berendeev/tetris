package nl.berendeev.game.tetris

import kotlin.test.Test
import kotlin.test.assertEquals

class ComposeAppCommonTest {

    @Test
    fun rotatePosnCw() {
        assertEquals(Posn(2,0), rotatePosnCw(Posn(0,0), PosnF(1f,1f)))
        assertEquals(Posn(1,1), rotatePosnCw(Posn(1,1), PosnF(1f,1f)))
    }
}