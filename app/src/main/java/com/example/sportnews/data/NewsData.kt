package com.example.sportnews.data

import kotlinx.serialization.Serializable

// يمثل الاستجابة الكاملة من API عند طلب الأخبار
@Serializable
data class NewsApiResponse(
    val status: String,             // حالة الطلب (مثلاً: "ok" أو "error")
    val totalResults: Int,          // عدد الأخبار المتوفرة في الطلب
    val articles: List<DataNews>     // قائمة المقالات التي تم إرجاعها
)

// يمثل مصدر الخبر (مثل BBC أو CNN)
@Serializable
data class Source(
    val id: String?,         // معرف المصدر (قد يكون null)
    val name: String?        // اسم المصدر (مثلاً: BBC News)
)

// يمثل مقالًا إخباريًا واحدًا
@Serializable
data class DataNews(
    val source: Source?,         // مصدر المقال (كائن من نوع Source)
    val author: String?,         // اسم الكاتب (قد يكون null)
    val title: String?,          // عنوان المقال
    val description: String?,    // وصف مختصر للمقال
    val url: String?,            // رابط المقال الكامل على الإنترنت
    val urlToImage: String?,     // رابط لصورة المقال (للواجهة)
    val publishedAt: String?,    // تاريخ النشر (بصيغة ISO مثل 2025-06-13T12:00:00Z)
    val content: String?         // محتوى المقال (أحيانًا غير كامل)
)
