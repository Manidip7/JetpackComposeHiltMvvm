package com.example.testuiproject.data.mapper

import com.example.hiltusingjetpack.model.TweetDto
import com.example.testuiproject.domain.model.Tweet

fun TweetDto.toDomainTweet(): Tweet {
    return (Tweet(category, text))
}