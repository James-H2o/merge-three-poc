package com.jhaisten.mergethreepoc.game.model

import androidx.compose.ui.graphics.Color

/**
 * Represents the item tiers/levels in the Merge-3 game.
 */
enum class ItemTier(
    val level: Int,
    val displayName: String,
    val symbol: String,
    val points: Int,
    val containerColor: Color,
    val contentColor: Color
) {
    TIER_1(
        level = 1,
        displayName = "Seedling",
        symbol = "🍃",
        points = 10,
        containerColor = Color(0xFFC8E6C9),
        contentColor = Color(0xFF1B5E20)
    ),
    TIER_2(
        level = 2,
        displayName = "Sprout",
        symbol = "🌸",
        points = 30,
        containerColor = Color(0xFFF8BBD0),
        contentColor = Color(0xFF880E4F)
    ),
    TIER_3(
        level = 3,
        displayName = "Tree",
        symbol = "🌳",
        points = 90,
        containerColor = Color(0xFFA5D6A7),
        contentColor = Color(0xFF2E7D32)
    ),
    TIER_4(
        level = 4,
        displayName = "Crystal",
        symbol = "💎",
        points = 270,
        containerColor = Color(0xFFB3E5FC),
        contentColor = Color(0xFF01579B)
    ),
    TIER_5(
        level = 5,
        displayName = "Crown",
        symbol = "👑",
        points = 810,
        containerColor = Color(0xFFFFF9C4),
        contentColor = Color(0xFFF57F17)
    ),
    TIER_6(
        level = 6,
        displayName = "Star Gem",
        symbol = "⭐",
        points = 2430,
        containerColor = Color(0xFFE1BEE7),
        contentColor = Color(0xFF4A148C)
    );

    /**
     * Returns the next higher tier after a merge, or null if already at max tier.
     */
    fun nextTier(): ItemTier? {
        val nextLevel = level + 1
        return entries.find { it.level == nextLevel }
    }

    companion object {
        fun fromLevel(level: Int): ItemTier? = entries.find { it.level == level }
    }
}
