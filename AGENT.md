# AI Agent Steering Document (Merge Three POC)

This document provides architectural guidance, coding conventions, and project standards for AI coding assistants working in this repository.

---

## Project Overview
- **Name**: Merge Three POC
- **Type**: Native Android 2D Merge-3 puzzle game.
- **Tech Stack**: Kotlin, Jetpack Compose (Material 3), ViewModel, StateFlow, Coroutines.

---

## Architecture & Code Structure

```text
com.jhaisten.mergethreepoc/
├── game/
│   ├── model/         # Immutable domain models (ItemTier, GridCell, GameState, Position)
│   ├── viewmodel/     # StateFlow & UDF game logic (MergeGameViewModel)
│   └── ui/            # Compose UI components (MergeGameScreen, GameBoard, GameTile, HeaderSection)
└── MainActivity.kt    # Entry point hosting ViewModel & screen
```

### Key Design Principles:
1. **Unidirectional Data Flow (UDF)**:
   - UI observes immutable `GameState` via `StateFlow` (`uiState`).
   - User interactions dispatch actions to `MergeGameViewModel` (e.g., `spawnItem()`, `selectOrMove()`, `resetBoard()`).
2. **Immutability**:
   - Domain and state models (`GameState`, `GridCell`, `ItemInstance`, `Position`) must remain immutable (`data class` with `val`).
3. **Jetpack Compose Best Practices**:
   - Keep composables stateless where possible and hoist state to ViewModels.
   - Use `animateFloatAsState` with spring physics for fluid tile spawn/merge transitions.

---

## Testing Guidelines
- **Unit Tests**:
   - Located in `app/src/test/java/...`
   - Test ViewModel logic, match-3 evaluation, tier upgrades, and energy state.
- **Compose UI Tests**:
   - Located in `app/src/androidTest/java/...`
   - Test UI component rendering and interactions using `createComposeRule()`.

---

## Git & CI Standards
- **Commits**: GPG-signed or SSH-signed commits.
- **CI/CD Pipeline**: GitHub Actions (`.github/workflows/android-ci.yml`) runs unit tests, Android Lint, and debug APK compilation on every push and PR.
