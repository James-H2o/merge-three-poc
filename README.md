# Merge Three POC

A native Kotlin & Jetpack Compose 2D **Merge-3** genre game Proof-of-Concept for Android.

## Overview

Merge Three POC demonstrates a complete, interactive 2D merge-3 game engine built with modern Android development standards:
* **Jetpack Compose UI**: Declarative 2D grid board with item tier badges, selection highlights, and fluid scale-bounce animations.
* **StateFlow & ViewModel**: Unidirectional Data Flow (UDF) game loop handling grid state, item selection, energy depletion, score tracking, and automatic contiguous match evaluation.
* **Merge-3 Engine**: Automatically detects horizontal and vertical contiguous matches of size $\ge 3$, merges them into a higher-tier item, and cascades combo scoring.

---

## Game Rules & Mechanics

1. **6x6 Grid Board**: Cells hold item tiles from Tier 1 (Leaf) to Tier 6 (Star Gem), or remain empty.
2. **Item Generator**: Tapping the "Spawn Item" button consumes 1 Energy and spawns a new Tier 1 or Tier 2 item in a random empty cell.
3. **Move & Selection**: Tap an item cell to select it, then tap an adjacent cell to move or swap items.
4. **Merge-3 Logic**: When 3 or more matching adjacent items align horizontally or vertically, they consolidate into a single item of the next tier at the target cell.
5. **Scoring & Combos**: Merging awards points scaled by item tier, and cascading merges trigger combo multipliers!

---

## Item Tiers

| Tier | Name | Symbol | Points Awarded |
| :--- | :--- | :---: | :---: |
| Level 1 | Seedling / Leaf | 🍃 | 10 pts |
| Level 2 | Sprout / Flower | 🌸 | 30 pts |
| Level 3 | Tree / Plant | 🌳 | 90 pts |
| Level 4 | Crystal Gem | 💎 | 270 pts |
| Level 5 | Royal Crown | 👑 | 810 pts |
| Level 6 | Star Gem | ⭐ | 2430 pts |

---

## Project Architecture

```text
com.jhaisten.mergethreepoc/
├── game/
│   ├── model/
│   │   ├── ItemTier.kt       # Tier definitions, colors, emojis, and point logic
│   │   ├── GridCell.kt       # Position & cell state model
│   │   └── GameState.kt      # Board matrix, score, energy, and selection state
│   ├── viewmodel/
│   │   └── MergeGameViewModel.kt  # StateFlow game engine & merge-3 evaluation
│   └── ui/
│       ├── GameTile.kt       # Tile item UI with animated scale transitions
│       ├── GameBoard.kt      # 6x6 grid layout and touch gesture container
│       ├── HeaderSection.kt  # Score, high score, energy bar, and generator controls
│       └── MergeGameScreen.kt# Main game screen composable
└── MainActivity.kt           # Host activity launching MergeGameScreen
```

---

## Building and Testing

### Build Debug APK
```bash
./gradlew assembleDebug
```

### Run Unit Tests
```bash
./gradlew test
```

### Run Compose UI Tests
```bash
./gradlew connectedAndroidTest
```
