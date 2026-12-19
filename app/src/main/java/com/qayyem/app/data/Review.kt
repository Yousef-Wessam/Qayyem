package com.qayyem.app.data

/** تقييم واحد كتبه مستخدم على مكان. في الذاكرة بس. */
data class Review(
    val id: Long = 0L,
    val placeId: Long,
    val userName: String,
    val userEmail: String,
    val rating: Float,
    val text: String,
    val createdAt: Long = System.currentTimeMillis()
)
