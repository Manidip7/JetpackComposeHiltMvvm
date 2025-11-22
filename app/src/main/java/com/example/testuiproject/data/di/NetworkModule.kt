package com.example.hiltusingjetpack.di

import com.example.hiltusingjetpack.api.TweetsyAPI
import com.example.testuiproject.data.repositoryImpi.TweetRepositoryImpl
import com.example.testuiproject.domain.repository.TweetRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://api.jsonbin.io/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideTweetsyAPI(retrofit: Retrofit): TweetsyAPI =
        retrofit.create(TweetsyAPI::class.java)

    @Provides
    @Singleton
    fun provideTweetRepository(api: TweetsyAPI): TweetRepository =
        TweetRepositoryImpl(api)
}
