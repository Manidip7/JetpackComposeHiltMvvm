package com.example.testuiproject.domain.repository

import com.example.hiltusingjetpack.utils.NetworkResult
import com.example.testuiproject.domain.model.Tweet
import kotlinx.coroutines.flow.StateFlow

interface TweetRepository {

    val tweets: StateFlow<NetworkResult<List<Tweet>>>

    suspend fun getTweets(category: String)
}