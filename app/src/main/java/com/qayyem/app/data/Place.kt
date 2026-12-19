package com.qayyem.app.data

/**
 * مطعم أو كافيه. الأماكن عايشة في الذاكرة بس، وبترجع لنفس المحتوى كل مرة التطبيق يفتح.
 */
data class Place(
    val id: Long = 0L,
    val name: String,
    val type: String,
    val city: String,
    val address: String,
    val mapsUrl: String = "",
    val tags: List<String> = emptyList(),
    val cover: String = "",
    val ratingAvg: Float = 0f,
    val ratingCount: Int = 0,
    val createdBy: String = "",
    val createdAt: Long = System.currentTimeMillis()
) {
    companion object {
        const val TYPE_RESTAURANT = "مطعم"
        const val TYPE_CAFE = "كافيه"
    }
}
