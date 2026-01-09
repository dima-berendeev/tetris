package nl.berendeev.game.tetris

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope

fun DrawScope.renderGame(game: Game) {
    for(y in 0..<Cap.HEIGHT){
        for(x in 0..<Cap.WIDTH){
            val posn = Posn(x,y)
            val blockType = if (posn in game.tetrominoAsCapBlocks){
                game.tetrominoType.toBlockType()
            } else{
                game.cap[x, y]
            }
            drawBlock(posn,blockType)
        }
    }
}

fun BlockType.toBaseColor(): Color{
    return when(this){
        BlockType.T -> TetrisColors.T
        BlockType.S -> TetrisColors.S
        BlockType.Z -> TetrisColors.Z
        BlockType.J -> TetrisColors.J
        BlockType.L -> TetrisColors.L
        BlockType.I -> TetrisColors.I
        BlockType.O -> TetrisColors.O
        BlockType.Clearing -> TODO()
        BlockType.Empty -> TetrisColors.EmptyCell
    }
}

fun DrawScope.drawBlock(
    posn: Posn,
    blockType: BlockType
) {
    val s = 100f
    drawRect(blockType.toBaseColor(), topLeft = Offset(s*posn.x, s*posn.y), size = Size(s,s))
}


