package com.example.hiltusingjetpack.repository

import com.example.hiltusingjetpack.api.TweetsyAPI
import com.example.hiltusingjetpack.model.Tweet
import com.example.hiltusingjetpack.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class TweetRepository @Inject constructor(private val tweetsyAPI: TweetsyAPI) {

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>>
        get() = _categories


    private val _tweets = MutableStateFlow<NetworkResult<List<Tweet>>>(NetworkResult.Loading())
    val tweets: StateFlow<NetworkResult<List<Tweet>>>
        get() = _tweets


    suspend fun getCategories(){
        val response = tweetsyAPI.getCategories()
        if (response.isSuccessful && response.body() != null){
            _categories.emit(response.body()!!)
        }
    }

    suspend fun getTweets(category: String) {
        _tweets.emit(NetworkResult.Loading())

        try {
            val response = tweetsyAPI.getTweets("tweets[?(@.category==\"$category\")]")

            if (response.isSuccessful && response.body() != null) {
                _tweets.emit(NetworkResult.Success(response.body()!!))
            } else {
                _tweets.emit(NetworkResult.Error("Something went wrong"))
            }

        } catch (e: Exception) {
            _tweets.emit(NetworkResult.Error(e.message ?: "Unknown Error"))
        }
    }


}