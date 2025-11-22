package com.example.testuiproject.presentation.screens.chatui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testuiproject.R
import com.example.testuiproject.presentation.globalComponents.AppIcon
import com.example.testuiproject.presentation.globalComponents.AppText

@Composable
fun ChatSearchBar(modifier: Modifier = Modifier) {
    var search by remember {
        mutableStateOf("")
    }
    BasicTextField(
        modifier = modifier.padding(horizontal = 24.dp),
        value = search,
        onValueChange = { search = it }
    ) {
        Row(
            modifier = Modifier
                .background(color = Color.Gray, shape = CircleShape)
                .padding(start = 16.dp)
                .fillMaxWidth()
                .height(48.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            AppIcon(icon = R.drawable.round_album_24, modifier = Modifier.size(22.dp))
            Box{
                if (search.isEmpty()){
                    AppText(text = "Search", style = TextStyle(
                        fontSize = 13.sp,
                        color = Color.LightGray
                    ))
                }
                it.invoke()
            }
        }
    }
}
