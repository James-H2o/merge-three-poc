package com.jhaisten.mergethreepoc.game.viewmodel

import androidx.lifecycle.ViewModel
import com.jhaisten.mergethreepoc.game.model.GameState
import com.jhaisten.mergethreepoc.game.model.GridCell
import com.jhaisten.mergethreepoc.game.model.ItemInstance
import com.jhaisten.mergethreepoc.game.model.ItemTier
import com.jhaisten.mergethreepoc.game.model.Position
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID
import kotlin.random.Random

class MergeGameViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GameState())
    val uiState: StateFlow<GameState> = _uiState.asStateFlow()

    init {
        initializeBoard()
    }

    /**
     * Initializes a 6x6 board with 4 initial Level 1 items.
     */
    fun initializeBoard(rows: Int = 6, cols: Int = 6) {
        val initialCells = mutableListOf<GridCell>()
        for (r in 0 until rows) {
            for (c in 0 until cols) {
                initialCells.add(GridCell(position = Position(r, c)))
            }
        }

        var state = GameState(rows = rows, cols = cols, board = initialCells)
        _uiState.value = state

        // Spawn 4 initial starting items
        repeat(4) {
            spawnInitialItem()
        }
    }

    private fun spawnInitialItem() {
        val currentState = _uiState.value
        val emptyCells = currentState.board.filter { it.isEmpty }
        if (emptyCells.isNotEmpty()) {
            val targetCell = emptyCells.random()
            val newItem = ItemInstance(
                id = UUID.randomUUID().toString(),
                tier = ItemTier.TIER_1
            )
            val updatedBoard = currentState.board.map { cell ->
                if (cell.position == targetCell.position) cell.copy(item = newItem) else cell
            }
            _uiState.value = currentState.copy(board = updatedBoard)
        }
    }

    /**
     * Spawns a new item in a random empty cell if energy > 0.
     */
    fun spawnItem() {
        val currentState = _uiState.value
        if (currentState.energy <= 0) {
            _uiState.value = currentState.copy(
                statusMessage = "Out of energy! Refill energy to continue spawning."
            )
            return
        }

        val emptyCells = currentState.board.filter { it.isEmpty }
        if (emptyCells.isEmpty()) {
            _uiState.value = currentState.copy(
                statusMessage = "Board is full! Move items to trigger a merge."
            )
            return
        }

        val targetCell = emptyCells.random()
        val randomTier = if (Random.nextFloat() < 0.85f) ItemTier.TIER_1 else ItemTier.TIER_2
        val newItem = ItemInstance(
            id = UUID.randomUUID().toString(),
            tier = randomTier,
            isNewOrMerged = true
        )

        val updatedBoard = currentState.board.map { cell ->
            if (cell.position == targetCell.position) cell.copy(item = newItem) else cell
        }

        _uiState.value = currentState.copy(
            board = updatedBoard,
            energy = currentState.energy - 1,
            statusMessage = "Spawned ${randomTier.symbol} ${randomTier.displayName}!"
        )

        evaluateMerges()
    }

    /**
     * Handles tapping on a grid cell to select or move/swap.
     */
    fun selectOrMove(row: Int, col: Int) {
        val currentState = _uiState.value
        val targetPos = Position(row, col)
        val selectedPos = currentState.selectedPosition

        if (selectedPos == null) {
            // Select cell if it contains an item
            val targetCell = currentState.getCell(row, col)
            if (targetCell?.item != null) {
                val updatedBoard = currentState.board.map { cell ->
                    cell.copy(isSelected = cell.position == targetPos)
                }
                _uiState.value = currentState.copy(
                    board = updatedBoard,
                    selectedPosition = targetPos,
                    statusMessage = "Selected ${targetCell.item.tier.displayName} at (${row + 1}, ${col + 1})"
                )
            }
        } else if (selectedPos == targetPos) {
            // Deselect cell
            clearSelection()
        } else {
            // Move item from selectedPos to targetPos
            val selectedCell = currentState.getCell(selectedPos.row, selectedPos.col)
            val targetCell = currentState.getCell(row, col)

            if (selectedCell?.item != null) {
                val updatedBoard = currentState.board.map { cell ->
                    when (cell.position) {
                        targetPos -> cell.copy(item = selectedCell.item, isSelected = false)
                        selectedPos -> cell.copy(item = targetCell?.item, isSelected = false)
                        else -> cell.copy(isSelected = false)
                    }
                }

                _uiState.value = currentState.copy(
                    board = updatedBoard,
                    selectedPosition = null
                )

                evaluateMerges()
            } else {
                clearSelection()
            }
        }
    }

    private fun clearSelection() {
        val currentState = _uiState.value
        val updatedBoard = currentState.board.map { it.copy(isSelected = false) }
        _uiState.value = currentState.copy(
            board = updatedBoard,
            selectedPosition = null
        )
    }

    /**
     * Scans grid for contiguous matches of 3+ identical tier items and merges them.
     */
    fun evaluateMerges() {
        var mergedAny = false
        var currentState = _uiState.value
        val rows = currentState.rows
        val cols = currentState.cols
        val board = currentState.board.toMutableList()

        // Find matches
        val matchedPositions = mutableSetOf<Position>()
        val mergeTargets = mutableMapOf<Position, ItemTier>() // Target pos -> upgraded tier

        // Check horizontal matches
        for (r in 0 until rows) {
            var c = 0
            while (c < cols) {
                val startItem = board.find { it.position.row == r && it.position.col == c }?.item
                if (startItem != null) {
                    var matchLen = 1
                    while (c + matchLen < cols) {
                        val nextItem = board.find { it.position.row == r && it.position.col == c + matchLen }?.item
                        if (nextItem != null && nextItem.tier == startItem.tier) {
                            matchLen++
                        } else {
                            break
                        }
                    }
                    if (matchLen >= 3) {
                        mergedAny = true
                        val nextTier = startItem.tier.nextTier() ?: startItem.tier
                        val targetPosition = Position(r, c + matchLen - 1)
                        mergeTargets[targetPosition] = nextTier

                        for (i in 0 until matchLen) {
                            matchedPositions.add(Position(r, c + i))
                        }
                    }
                    c += matchLen
                } else {
                    c++
                }
            }
        }

        // Check vertical matches
        for (c in 0 until cols) {
            var r = 0
            while (r < rows) {
                val startItem = board.find { it.position.row == r && it.position.col == c }?.item
                if (startItem != null) {
                    var matchLen = 1
                    while (r + matchLen < rows) {
                        val nextItem = board.find { it.position.row == r + matchLen && it.position.col == c }?.item
                        if (nextItem != null && nextItem.tier == startItem.tier) {
                            matchLen++
                        } else {
                            break
                        }
                    }
                    if (matchLen >= 3) {
                        mergedAny = true
                        val nextTier = startItem.tier.nextTier() ?: startItem.tier
                        val targetPosition = Position(r + matchLen - 1, c)
                        mergeTargets[targetPosition] = nextTier

                        for (i in 0 until matchLen) {
                            matchedPositions.add(Position(r + i, c))
                        }
                    }
                    r += matchLen
                } else {
                    r++
                }
            }
        }

        if (mergedAny) {
            var addedScore = 0
            val updatedBoard = board.map { cell ->
                when {
                    mergeTargets.containsKey(cell.position) -> {
                        val upgradedTier = mergeTargets[cell.position]!!
                        addedScore += upgradedTier.points * currentState.comboMultiplier
                        cell.copy(
                            item = ItemInstance(
                                id = UUID.randomUUID().toString(),
                                tier = upgradedTier,
                                isNewOrMerged = true
                            )
                        )
                    }
                    matchedPositions.contains(cell.position) -> {
                        cell.copy(item = null)
                    }
                    else -> cell
                }
            }

            val newScore = currentState.score + addedScore
            val newHighScore = maxOf(currentState.highScore, newScore)
            val newCombo = currentState.comboMultiplier + 1

            _uiState.value = currentState.copy(
                board = updatedBoard,
                score = newScore,
                highScore = newHighScore,
                comboMultiplier = newCombo,
                statusMessage = "Merged! +$addedScore pts (Combo x$newCombo)"
            )

            // Cascade evaluate extra merges if any
            evaluateMerges()
        } else {
            // Reset combo multiplier when no more merges occur
            if (currentState.comboMultiplier > 1) {
                _uiState.value = currentState.copy(comboMultiplier = 1)
            }
        }
    }

    /**
     * Refills generator energy to max.
     */
    fun refillEnergy() {
        val currentState = _uiState.value
        _uiState.value = currentState.copy(
            energy = currentState.maxEnergy,
            statusMessage = "Energy refilled to ${currentState.maxEnergy}!"
        )
    }

    /**
     * Resets board, score, and energy to starting state.
     */
    fun resetBoard() {
        val currentState = _uiState.value
        val emptyBoard = currentState.board.map { it.copy(item = null, isSelected = false) }
        _uiState.value = currentState.copy(
            board = emptyBoard,
            score = 0,
            energy = currentState.maxEnergy,
            selectedPosition = null,
            comboMultiplier = 1,
            statusMessage = "Game reset! Tap 'Spawn Item' to start."
        )
        repeat(4) {
            spawnInitialItem()
        }
    }
}
