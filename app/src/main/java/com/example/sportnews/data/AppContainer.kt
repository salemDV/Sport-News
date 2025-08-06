package com.example.sportnews.data

import android.content.Context
import com.example.sportnews.network.NewsApiService
import com.example.sportnews.network.NewsApiWorker
import com.example.sportnews.network.NewsServiceLocator
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface AppContainer {
    val newsRepository: NewsDataRepository
    //
    val newsApiWorker: NewsApiWorker

}

class DefaultAppContainer(context: Context) : AppContainer {
private val BASE_URL = "https://newsapi.org/v2/"

    val retrofit : Retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(BASE_URL)
        .build()

    private val retrofitService: NewsApiService by lazy {
        retrofit.create(NewsApiService::class.java)

    }

    override val newsRepository: NewsDataRepository by lazy {
        NetworkNewsRepository(retrofitService)
    }

//
    override val newsApiWorker: NewsApiWorker = WorkManagerApiRepository(context)
    //
init {
    NewsServiceLocator.newsApiService = retrofitService

}


}
