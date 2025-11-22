package com.example.testuiproject.screens.chatui.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hiltusingjetpack.viewmodels.DetailViewModel
import com.example.testuiproject.screens.chatui.components.ChatHeader
import com.example.testuiproject.screens.chatui.components.ChatLine
import com.example.testuiproject.screens.chatui.components.ChatListItems
import com.example.testuiproject.screens.chatui.components.ChatRow
import com.example.testuiproject.screens.chatui.components.ChatSearchBar
import com.example.testuiproject.screens.chatui.components.chatStoryList

@Composable
fun ChatUiScreen(modifier: Modifier = Modifier){
    val viewModel: DetailViewModel = viewModel()
    val state = viewModel.tweets.collectAsState()

    ChatRow(
        modifier = modifier,
        header = {
            ChatHeader()
        },
        searchBar = {
            ChatSearchBar()
        },
        stories = {
            chatStoryList()
        },
        line = {
            ChatLine()
        },
        chats ={
            ChatListItems(state.value)
        }
    )
}