package com.example.testuiproject.presentation.screens.chatui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testuiproject.R
import com.example.testuiproject.presentation.globalComponents.AppIcon


@Composable
fun ChatHeader(modifier: Modifier = Modifier) {
    val text = buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                color = Color.Black,
                fontSize = 16.sp
            )
        ) {
            append("Hello")
        }
        append(" ")
        withStyle(
            style = SpanStyle(
                color = Color.Black,
                fontSize = 16.sp
            )
        ) {
            append("David")
        }

    }
    Row(
        modifier = modifier.padding(horizontal = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppIcon(icon = R.drawable.ic_launcher_background, modifier = Modifier.size(46.dp).clip(
                RoundedCornerShape(30.dp)
            ))
            Text(text)
        }
        Box {
            AppIcon(icon = R.drawable.ic_launcher_background, modifier = Modifier.size(24.dp))
            Spacer(
                modifier = Modifier
                    .size(8.dp)
                    .background(color = Color.Red, CircleShape)
                    .align(Alignment.TopEnd)
            )
        }
    }


}