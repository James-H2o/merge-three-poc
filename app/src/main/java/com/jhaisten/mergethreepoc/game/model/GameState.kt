package com.jhaisten.mergethreepoc.game.model

/**
 * Immutable state representing the entire 2D Merge-3 game session.
 */
data class GameState(
    val rows: Int = 6,
    val cols: Int = 6,
    val board: List<GridCell> = emptyList(),
    val score: Int = 0,
    val highScore: Int = 0,
    val energy: Int = 20,
    val maxEnergy: Int = 20,
    val selectedPosition: Position? = null,
    val comboMultiplier: Int = 1,
    val statusMessage: String = "Tap 'Spawn Item' or tap tiles to select and merge!"
) {
    fun getCell(row: Int, col: Int): GridCell? {
        return board.find { it.position.row == row && it.position.col == col }
    }
}
