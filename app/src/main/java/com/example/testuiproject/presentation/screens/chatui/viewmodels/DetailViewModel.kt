package com.example.testuiproject.presentation.screens.chatui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hiltusingjetpack.utils.NetworkResult
import com.example.testuiproject.domain.model.Tweet
import com.example.testuiproject.domain.repository.TweetRepository
import com.example.testuiproject.domain.usecase.GetTweetsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val getTweetsUseCase: GetTweetsUseCase,
    private val repository: TweetRepository
) : ViewModel() {

    val tweets: StateFlow<NetworkResult<List<Tweet>>>
        get() = repository.tweets

    init {
        viewModelScope.launch {
            getTweetsUseCase("android")
        }
    }
}