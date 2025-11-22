package com.example.testuiproject


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.testuiproject.presentation.screens.chatui.ui.ChatUiScreen
import com.example.testuiproject.presentation.ui.theme.TestuiProjectTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(-1, -1),
            navigationBarStyle = SystemBarStyle.auto(-1, -1)
        )
        setContent {
            TestuiProjectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ChatUiScreen(modifier = Modifier
                        .background(Color.White)
                        .padding(innerPadding))
                }
            }
        }
    }
}

