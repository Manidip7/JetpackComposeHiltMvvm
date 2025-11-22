package com.example.testuiproject.presentation.screens.chatui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.hiltusingjetpack.utils.NetworkResult
import com.example.testuiproject.domain.model.Tweet


fun LazyListScope.ChatListItems(result: NetworkResult<List<Tweet>>) {

    when (result) {

        is NetworkResult.Loading -> {
            item {
                Box(
                    modifier = Modifier.fillParentMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Loading...", textAlign = TextAlign.Center)
                }
            }
        }

        is NetworkResult.Success -> {
            items(result.data ?: emptyList()) { tweet ->
                TweetListItem(tweet.text)
            }
        }

        is NetworkResult.Error -> {
            item {
                Text(
                    text = result.message ?: "Something went wrong",
                    color = Color.Red,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}


@Composable
fun TweetListItem(tweet: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        border = BorderStroke(1.dp, Color.Gray)
    ) {
        Text(
            text = tweet,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
