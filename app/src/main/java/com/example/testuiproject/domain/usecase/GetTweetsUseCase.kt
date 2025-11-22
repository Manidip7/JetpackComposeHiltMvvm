package com.example.testuiproject.domain.usecase

import com.example.testuiproject.domain.repository.TweetRepository
import javax.inject.Inject

class GetTweetsUseCase @Inject constructor(
    private val repository: TweetRepository
) {

    suspend operator fun invoke(category: String) {
        repository.getTweets(category)
    }
}