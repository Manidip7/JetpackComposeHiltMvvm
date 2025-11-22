package com.example.testuiproject.presentation.screens.chatui.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.testuiproject.presentation.screens.chatui.components.ChatHeader
import com.example.testuiproject.presentation.screens.chatui.components.ChatLine
import com.example.testuiproject.presentation.screens.chatui.components.ChatListItems
import com.example.testuiproject.presentation.screens.chatui.components.ChatRow
import com.example.testuiproject.presentation.screens.chatui.components.ChatSearchBar
import com.example.testuiproject.presentation.screens.chatui.components.chatStoryList
import com.example.testuiproject.presentation.screens.chatui.viewmodels.DetailViewModel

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