package com.example.testuiproject.presentation.screens.chatui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview
fun ChatLine(
    modifier: Modifier = Modifier,
) {
    Spacer(
        modifier = modifier
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(Color.Cyan, Color.Blue)
                )
            )
            .fillMaxWidth()
            .height(0.7.dp)
    )
}