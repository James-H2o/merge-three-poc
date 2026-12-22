package com.jhaisten.mergethreepoc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.jhaisten.mergethreepoc.game.ui.MergeGameScreen
import com.jhaisten.mergethreepoc.game.viewmodel.MergeGameViewModel
import com.jhaisten.mergethreepoc.ui.theme.MergeThreePOCTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MergeGameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MergeThreePOCTheme {
                MergeGameScreen(viewModel = viewModel)
            }
        }
    }
}
