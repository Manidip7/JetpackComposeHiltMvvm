package com.example.hiltusingjetpack.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hiltusingjetpack.model.Tweet
import com.example.hiltusingjetpack.repository.TweetRepository
import com.example.hiltusingjetpack.utils.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: TweetRepository
) : ViewModel() {

    val tweets: StateFlow<NetworkResult<List<Tweet>>>
        get() = repository.tweets

    init {
        viewModelScope.launch {
            repository.getTweets("android")
        }
    }

}