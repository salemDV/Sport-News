package com.example.sportnews.data

import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.sportnews.API_TAG
import com.example.sportnews.PERIODIC_API_CALL
import com.example.sportnews.Worker.NewsWorker
import com.example.sportnews.network.NewsApiWorker
import java.util.concurrent.TimeUnit
//
class WorkManagerApiRepository(private val context: Context) : NewsApiWorker {

    private val workManager = WorkManager.getInstance(context)

    override fun scheduleApiRequest() {
        //هذا هو القيد او شرط تنقيذ العمل
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()
        //هذا طلب العمل
        val request = PeriodicWorkRequestBuilder<NewsWorker>(15, TimeUnit.MINUTES)
            .setConstraints(constraints)
            .addTag(API_TAG)
            .build()
        //
        workManager.enqueueUniquePeriodicWork(
            PERIODIC_API_CALL,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }
}