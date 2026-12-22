package com.jhaisten.mergethreepoc.game.model

/**
 * Represents a single cell position on the grid.
 */
data class Position(
    val row: Int,
    val col: Int
)

/**
 * An item instance residing in a grid cell.
 */
data class ItemInstance(
    val id: String,
    val tier: ItemTier,
    val isNewOrMerged: Boolean = false
)

/**
 * Immutable grid cell model holding position, item, and selection state.
 */
data class GridCell(
    val position: Position,
    val item: ItemInstance? = null,
    val isSelected: Boolean = false
) {
    val isEmpty: Boolean get() = item == null
}
