package com.example.testuiproject.presentation.globalComponents

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.wear.compose.material.LocalTextStyle

@Composable
fun AppText(
    modifier: Modifier = Modifier, text: String, style: TextStyle = LocalTextStyle.current.copy(
        color = Color.Black,
        fontWeight = FontWeight.Normal
    )
) {
    Text(
        text = text, modifier = modifier, style = style
    )
}