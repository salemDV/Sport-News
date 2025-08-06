package com.example.sportnews.Worker

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.sportnews.CHANNEL_ID
import com.example.sportnews.MainActivity
import com.example.sportnews.NOTIFICATION_ID
import com.example.sportnews.NOTIFICATION_TITLE
import com.example.sportnews.R
import com.example.sportnews.REQUEST_CODE
import com.example.sportnews.VERBOSE_NOTIFICATION_CHANNEL_DESCRIPTION
import com.example.sportnews.VERBOSE_NOTIFICATION_CHANNEL_NAME
import com.example.sportnews.network.NewsServiceLocator
import com.example.sportnews.ui.News.NewsUiState

private const val TAG = "NewsWorker"

//كلاس worler لارسل طلب التحديث اخبار الرياضة
// لازم يتم استدعاء هذه الكلاس في مستودع WorkManager لتنفيذ العمل
class NewsWorker(context: Context, workerParams: WorkerParameters) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            //متغير يحمل الطلب
            val service = NewsServiceLocator.newsApiService
            // تنفيذ الطلب
            val newsResponse = service.getNews(
                query = "sport",
                apiKey = "4cdefb0de4e04cff9abfd2f5865daec2"
            )

            //رسالةعن نجاح طلب التحديث
            val message = "اخبار جديدة، عددها: ${newsResponse.articles.size}"
            Log.d(TAG, message)

            // ✅ عرض إشعار باستخدام دالتك
            makeStatusNotification(message, applicationContext)

            Result.success()
        } catch (throwable: Throwable) {
            Log.e(TAG, "API request failed", throwable)

            // ✅ يمكنك إظهار إشعار في حالة الفشل أيضًا إن أردت
            makeStatusNotification("فشل في تحديث الأخبار ", applicationContext)

            Result.retry()
        }
    }
}

// كود انشاء الاشعارات
fun makeStatusNotification(message: String, context: Context) {




    // Make a channel if necessary
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        // Create the NotificationChannel, but only on API 26+ because
        // the NotificationChannel class is new and not in the support library
        val name = VERBOSE_NOTIFICATION_CHANNEL_NAME
        val description = VERBOSE_NOTIFICATION_CHANNEL_DESCRIPTION
        val importance = NotificationManager.IMPORTANCE_HIGH
        val channel = NotificationChannel(CHANNEL_ID, name, importance)
        channel.description = description

        // Add the channel
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager?

        notificationManager?.createNotificationChannel(channel)
    }
    val pendingIntent: PendingIntent = createPendingIntent(context)

    // Create the notification
    val builder = NotificationCompat.Builder(context, CHANNEL_ID)
        .setSmallIcon(R.drawable.group_5__1_)
        .setContentTitle(NOTIFICATION_TITLE)
        .setContentText(message)
        .setPriority(NotificationCompat.PRIORITY_HIGH)
        .setVibrate(LongArray(1))
        .setContentIntent(pendingIntent) // يجعل الإشعار قابلًا للنقر
        .setAutoCancel(true)            // يخفي الإشعار عند النقر

    // Show the notification
    NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, builder.build())
}

//نية فتح الشاشة الرئسية
@SuppressLint("ObsoleteSdkInt")
fun createPendingIntent(appContext: Context): PendingIntent {
    val intent = Intent(appContext, MainActivity::class.java).apply {
        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
    }

    // Flag to detect unsafe launches of intents for Android 12 and higher
    // to improve platform security
    var flags = PendingIntent.FLAG_UPDATE_CURRENT
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
        flags = flags or PendingIntent.FLAG_IMMUTABLE
    }

    return PendingIntent.getActivity(
        appContext,
        REQUEST_CODE,
        intent,
        flags
    )
}
