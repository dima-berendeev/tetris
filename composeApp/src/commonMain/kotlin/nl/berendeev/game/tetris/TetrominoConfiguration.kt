package nl.berendeev.game.tetris

fun TetrominoType.toGeometry(): TetrominoGeometry =
    when (this) {
        TetrominoType.T -> TetrominoGeometry(
            pivot = PosnF(1f, 1f),
            setOf(
                Posn(0, 1),
                Posn(1, 1),
                Posn(2, 1),
                Posn(1, 0),
            ),
        )
        TetrominoType.O -> TetrominoGeometry(
            pivot = PosnF(0.5f, 0.5f),
            setOf(
                Posn(0, 0),
                Posn(1, 0),
                Posn(0, 1),
                Posn(1, 1),
            ),
        )

        TetrominoType.I -> TetrominoGeometry(
            pivot = PosnF(1.5f, 1.5f),
            setOf(
                Posn(0, 1),
                Posn(1, 1),
                Posn(2, 1),
                Posn(3, 1),
            ),
        )

        TetrominoType.S -> TetrominoGeometry(
            pivot = PosnF(1f, 1f),
            setOf(
                Posn(1, 0),
                Posn(2, 0),
                Posn(0, 1),
                Posn(1, 1),
            ),
        )

        TetrominoType.Z -> TetrominoGeometry(
            pivot = PosnF(1f, 1f),
            setOf(
                Posn(0, 0),
                Posn(1, 0),
                Posn(1, 1),
                Posn(2, 1),
            ),
        )

        TetrominoType.J -> TetrominoGeometry(
            pivot = PosnF(1f, 1f),
            setOf(
                Posn(0, 0),
                Posn(0, 1),
                Posn(1, 1),
                Posn(2, 1),
            ),
        )

        TetrominoType.L -> TetrominoGeometry(
            pivot = PosnF(1f, 1f),
            setOf(
                Posn(2, 0),
                Posn(0, 1),
                Posn(1, 1),
                Posn(2, 1),
            ),
        )
    }
