package com.example.sportnews.network

import com.example.sportnews.data.NewsApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

object NewsServiceLocator {
    lateinit var newsApiService: NewsApiService
}

interface NewsApiService {
    @GET("top-headlines")
    suspend fun getNews(
        @Query("q") query: String,
       // @Query("country") country: String,
        @Query("apiKey") apiKey: String
    ): NewsApiResponse
}