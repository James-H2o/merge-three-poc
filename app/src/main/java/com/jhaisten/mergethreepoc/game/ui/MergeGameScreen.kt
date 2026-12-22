package com.jhaisten.mergethreepoc.game.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.jhaisten.mergethreepoc.game.viewmodel.MergeGameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MergeGameScreen(
    viewModel: MergeGameViewModel,
    modifier: Modifier = Modifier
) {
    val gameState by viewModel.uiState.collectAsState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Merge Three POC",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header stats & generator
            HeaderSection(
                gameState = gameState,
                onSpawnClick = { viewModel.spawnItem() },
                onResetClick = { viewModel.resetBoard() }
            )

            // 6x6 Game Grid Board
            GameBoard(
                gameState = gameState,
                onCellClick = { row, col -> viewModel.selectOrMove(row, col) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
