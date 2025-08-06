package com.example.sportnews.data

import com.example.sportnews.network.NewsApiService

interface NewsDataRepository{
    suspend fun getSport():List<DataNews>
}

private val apiKey = "4cdefb0de4e04cff9abfd2f5865daec2"

class NetworkNewsRepository(val newsApiService: NewsApiService):NewsDataRepository{
    override suspend fun getSport(): List<DataNews> {
        val response = newsApiService.getNews(
            query = "cup",
           // country = "us",
            apiKey =  apiKey
        )
        return response.articles


    }


}