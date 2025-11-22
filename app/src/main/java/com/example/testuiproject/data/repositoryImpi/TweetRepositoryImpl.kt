package com.example.testuiproject.data.repositoryImpi

import android.util.Log
import com.example.hiltusingjetpack.api.TweetsyAPI
import com.example.hiltusingjetpack.utils.NetworkResult
import com.example.testuiproject.data.mapper.toDomainTweet
import com.example.testuiproject.domain.model.Tweet
import com.example.testuiproject.domain.repository.TweetRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class TweetRepositoryImpl @Inject constructor(
    private val api: TweetsyAPI
) : TweetRepository {

    private val _tweets =
        MutableStateFlow<NetworkResult<List<Tweet>>>(NetworkResult.Loading())

    override val tweets: StateFlow<NetworkResult<List<Tweet>>>
        get() = _tweets

    override suspend fun getTweets(category: String) {
        _tweets.emit(NetworkResult.Loading())

        try {
            val response = api.getTweets("tweets[?(@.category==\"$category\")]")
            Log.d("TAGkl", response.toString())


            if (response.isSuccessful && response.body() != null) {

                val domainList = response.body()!!.map { it.toDomainTweet() }

                _tweets.emit(NetworkResult.Success(domainList))

            } else {
                _tweets.emit(NetworkResult.Error("Something went wrong"))
            }

        } catch (e: Exception) {
            _tweets.emit(NetworkResult.Error(e.message ?: "Unknown Error"))
            Log.d("TAfdgG", e.message.toString())
        }
    }
}