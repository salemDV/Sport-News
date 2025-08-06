package com.example.sportnews

import android.app.Application
import androidx.work.Constraints
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import com.example.sportnews.Worker.NewsWorker
import com.example.sportnews.data.AppContainer
import com.example.sportnews.data.DefaultAppContainer
import java.util.concurrent.TimeUnit

class NewsApplication: Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)

        // جدولة العمل عند بدء التطبيق
        container.newsApiWorker.scheduleApiRequest()
    }
}


