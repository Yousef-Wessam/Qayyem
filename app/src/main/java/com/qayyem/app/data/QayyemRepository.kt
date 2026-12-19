package com.qayyem.app.data

import androidx.compose.runtime.mutableStateListOf

/**
 * المكان الوحيد اللي فيه البيانات: قايمتين في الذاكرة (أماكن وتقييمات) وقايمة المفضلة.
 *
 * مفيش قاعدة بيانات ومفيش حفظ على الجهاز: أول ما التطبيق يتقفل البيانات بتضيع،
 * وأول ما يفتح تاني بيتملى من [SeedData]. القوايم دي من نوع Compose بيلاحظ التغيير
 * فيها، فأي شاشة بتقرا منها بتتحدث لوحدها لما نضيف مكان أو تقييم.
 */
class QayyemRepository {

    val places = mutableStateListOf<Place>()
    val reviews = mutableStateListOf<Review>()
    val favorites = mutableStateListOf<Long>()

    private var nextPlaceId = 1L
    private var nextReviewId = 1L

    init {
        seed()
    }

    /** بيضيف مكان جديد ويرجع رقمه. */
    fun addPlace(place: Place): Long {
        val id = nextPlaceId++
        places.add(place.copy(id = id))
        return id
    }

    /** بيضيف تقييم ويحدّث متوسط تقييم المكان وعدد التقييمات. */
    fun addReview(review: Review): Long {
        val id = nextReviewId++
        reviews.add(review.copy(id = id))
        updateRating(review.placeId, review.rating)
        return id
    }

    fun toggleFavorite(placeId: Long) {
        if (!favorites.remove(placeId)) {
            favorites.add(placeId)
        }
    }

    fun isFavorite(placeId: Long): Boolean = favorites.contains(placeId)

    private fun updateRating(placeId: Long, rating: Float) {
        val index = places.indexOfFirst { it.id == placeId }
        if (index < 0) return
        val place = places[index]
        val newCount = place.ratingCount + 1
        val newTotal = place.ratingAvg * place.ratingCount + rating
        places[index] = place.copy(ratingAvg = newTotal / newCount, ratingCount = newCount)
    }

    /** بيملى البيانات التجريبية: 37 مكان و67 تقييم على الست مدن. */
    private fun seed() {
        val now = System.currentTimeMillis()
        var placeId = 1L
        var reviewId = 1L

        SeedData.PLACES.forEachIndexed { index, seed ->
            places.add(
                Place(
                    id = placeId,
                    name = seed.name,
                    type = seed.type,
                    city = seed.city,
                    address = seed.address,
                    mapsUrl = seed.mapsUrl,
                    tags = seed.tags,
                    cover = seed.cover,
                    ratingAvg = seed.ratingAvg,
                    ratingCount = seed.ratingCount,
                    createdBy = SeedData.SEED_AUTHOR_EMAIL,
                    createdAt = now - (index + 1) * 3_600_000L
                )
            )
            seed.reviews.forEachIndexed { reviewIndex, review ->
                reviews.add(
                    Review(
                        id = reviewId++,
                        placeId = placeId,
                        userName = review.userName,
                        userEmail = review.userEmail,
                        rating = review.rating,
                        text = review.text,
                        createdAt = now - (review.daysAgo * 86_400_000L) - reviewIndex * 60_000L
                    )
                )
            }
            placeId++
        }

        nextPlaceId = placeId
        nextReviewId = reviewId
    }
}
