package com.qayyem.app.util

import java.util.Locale

/**
 * تنسيق الأرقام والتواريخ. كل الأرقام لاتينية (4.9 مش ٤.٩) زي التصميم.
 */
object Formats {

    private val MONTHS = listOf(
        "يناير", "فبراير", "مارس", "أبريل", "مايو", "يونيو",
        "يوليو", "أغسطس", "سبتمبر", "أكتوبر", "نوفمبر", "ديسمبر"
    )

    /** التقييم دايمًا رقم واحد بعد العلامة: 4.9 */
    fun rating(value: Float): String = String.format(Locale.US, "%.1f", value)

    /** "منذ 4 ساعات" تحت اسم صاحب التقييم. */
    fun relative(timestamp: Long): String {
        val diff = (System.currentTimeMillis() - timestamp).coerceAtLeast(0L)
        val minutes = diff / 60_000L
        val hours = diff / 3_600_000L
        val days = diff / 86_400_000L
        return when {
            minutes < 60 -> "منذ $minutes دقيقة"
            hours < 24 -> "منذ $hours ساعة"
            days == 1L -> "منذ يوم"
            days < 11 -> "منذ $days أيام"
            else -> "منذ $days يوم"
        }
    }

    /** "15 نوفمبر 2026" */
    fun date(timestamp: Long): String {
        val calendar = java.util.Calendar.getInstance()
        calendar.timeInMillis = timestamp
        val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)
        val month = MONTHS[calendar.get(java.util.Calendar.MONTH)]
        val year = calendar.get(java.util.Calendar.YEAR)
        return "$day $month $year"
    }
}
