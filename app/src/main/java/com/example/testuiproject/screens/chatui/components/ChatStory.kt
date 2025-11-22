package com.example.testuiproject.screens.chatui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.testuiproject.components.AppIcon
import com.example.testuiproject.screens.chatui.domain.Story
import com.example.testuiproject.screens.chatui.domain.stroyData

@Composable
fun ChatStoryRow(
    modifier: Modifier = Modifier,
    data: Story
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .size(60.dp)   // outer size including border
                .drawBehind {
                    drawCircle(
                        color = Color.Black,
                        style = Stroke(width = 3.dp.toPx()) // circle border
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            AppIcon(
                icon = data.icon,
                modifier = Modifier
                    .size(50.dp)  // icon size
                    .clip(CircleShape) // optional (makes icon circular)
            )
        }
    }
}

fun LazyListScope.chatStoryList(){
    items(stroyData, key = {it.id}){
        ChatStoryRow(data = it)
    }
}