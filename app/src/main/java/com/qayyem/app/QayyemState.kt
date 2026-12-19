package com.qayyem.app

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.qayyem.app.data.Place
import com.qayyem.app.data.QayyemRepository
import com.qayyem.app.data.Review

/** المستخدم اللي مسجل دخول دلوقتي. */
data class User(val name: String, val email: String, val isDemo: Boolean)

/** نتيجة أي عملية على الحساب (دخول، إنشاء، تغيير كلمة مرور). */
enum class AuthResult {
    SUCCESS,
    EMPTY_FIELDS,
    INVALID_EMAIL,
    EMAIL_EXISTS,
    INVALID_CREDENTIALS,
    SHORT_PASSWORD,
    MISMATCH,
    DEMO_ACCOUNT
}

/** فلتر قايمة التريند. */
enum class PlaceFilter { ALL, RESTAURANTS, CAFES }

/**
 * الحالة الواحدة اللي التطبيق كله بيشتغل عليها.
 *
 * فيها: المستخدم الحالي، المدينة المختارة، والحسابات المسجلة، وبتنادي على
 * [QayyemRepository] للقراءة والكتابة في الأماكن والتقييمات. مفيش ViewModel ومفيش
 * حفظ على الجهاز: الحسابات كمان في الذاكرة، فأول ما التطبيق يتقفل بيرجع لشاشة الدخول.
 */
class QayyemState {

    private val repository = QayyemRepository()

    /** الحسابات المسجلة في التشغيل الحالي: البريد -> (الاسم، كلمة المرور). */
    private val accounts = mutableMapOf<String, Account>()

    private data class Account(val name: String, val password: String)

    var user by mutableStateOf<User?>(null)
    var city by mutableStateOf(AppConstants.CITIES.first())

    // ---------- قراءة الأماكن والتقييمات ----------

    fun place(id: Long): Place? = repository.places.firstOrNull { it.id == id }

    /** أماكن المدينة المختارة من نوع معين، الأعلى تقييمًا الأول. */
    fun placesOfCity(type: String): List<Place> =
        repository.places
            .filter { it.city == city && it.type == type }
            .sortedByDescending { it.ratingAvg }

    /** ترتيب التريند: التقييم الأعلى الأول، ولو اتساوى بنعدّ التقييمات. */
    fun trending(filter: PlaceFilter): List<Place> =
        repository.places
            .filter { it.city == city }
            .filter {
                when (filter) {
                    PlaceFilter.ALL -> true
                    PlaceFilter.RESTAURANTS -> it.type == Place.TYPE_RESTAURANT
                    PlaceFilter.CAFES -> it.type == Place.TYPE_CAFE
                }
            }
            .sortedWith(compareByDescending<Place> { it.ratingAvg }.thenByDescending { it.ratingCount })

    /** البحث اللحظي: بالاسم أو العنوان، مع فلترة النوع والنجوم والوسوم. */
    fun search(text: String, tags: Set<String>, type: String?, minRating: Float): List<Place> {
        val query = text.trim()
        return repository.places
            .filter { it.city == city }
            .filter { place ->
                val matchesText = query.isBlank() ||
                    place.name.contains(query, ignoreCase = true) ||
                    place.address.contains(query, ignoreCase = true)
                val matchesTags = tags.isEmpty() || place.tags.any { tags.contains(it) }
                val matchesType = type == null || place.type == type
                place.ratingAvg >= minRating && matchesText && matchesTags && matchesType
            }
            .sortedByDescending { it.ratingAvg }
    }

    fun reviewsOf(placeId: Long): List<Review> =
        repository.reviews
            .filter { it.placeId == placeId }
            .sortedByDescending { it.createdAt }

    fun myReviews(): List<Review> =
        repository.reviews
            .filter { it.userEmail.equals(user?.email, ignoreCase = true) }
            .sortedByDescending { it.createdAt }

    fun myReviewCount(): Int = myReviews().size

    fun myPlaceCount(): Int =
        repository.places.count { it.createdBy.equals(user?.email, ignoreCase = true) }

    fun favoritePlaces(): List<Place> =
        repository.places.filter { repository.isFavorite(it.id) }

    fun isFavorite(placeId: Long): Boolean = repository.isFavorite(placeId)

    fun toggleFavorite(placeId: Long) = repository.toggleFavorite(placeId)

    // ---------- إضافة مكان وتقييم ----------

    fun addPlace(
        name: String,
        type: String,
        city: String,
        address: String,
        mapsUrl: String,
        tags: List<String>,
        cover: String
    ): Long = repository.addPlace(
        Place(
            name = name.trim(),
            type = type,
            city = city,
            address = address.trim(),
            mapsUrl = mapsUrl.trim(),
            tags = tags,
            cover = cover,
            createdBy = user?.email.orEmpty()
        )
    )

    fun addReview(placeId: Long, rating: Float, text: String): Long = repository.addReview(
        Review(
            placeId = placeId,
            userName = user?.name?.ifBlank { "مستخدم" } ?: "مستخدم",
            userEmail = user?.email.orEmpty(),
            rating = rating,
            text = text.trim()
        )
    )

    // ---------- الحساب ----------

    fun signUp(name: String, email: String, password: String, confirm: String): AuthResult {
        val cleanName = name.trim()
        val cleanEmail = email.trim().lowercase()
        if (cleanName.isEmpty() || cleanEmail.isEmpty() || password.isEmpty()) return AuthResult.EMPTY_FIELDS
        if (!isValidEmail(cleanEmail)) return AuthResult.INVALID_EMAIL
        if (password.length < 6) return AuthResult.SHORT_PASSWORD
        if (password != confirm) return AuthResult.MISMATCH
        if (accounts.containsKey(cleanEmail)) return AuthResult.EMAIL_EXISTS

        accounts[cleanEmail] = Account(cleanName, password)
        user = User(cleanName, cleanEmail, isDemo = false)
        return AuthResult.SUCCESS
    }

    fun login(email: String, password: String): AuthResult {
        val cleanEmail = email.trim().lowercase()
        if (cleanEmail.isEmpty() || password.isEmpty()) return AuthResult.EMPTY_FIELDS
        if (!isValidEmail(cleanEmail)) return AuthResult.INVALID_EMAIL
        val account = accounts[cleanEmail] ?: return AuthResult.INVALID_CREDENTIALS
        if (account.password != password) return AuthResult.INVALID_CREDENTIALS

        user = User(account.name, cleanEmail, isDemo = false)
        return AuthResult.SUCCESS
    }

    /** دخول سريع من غير حساب، للتجربة والعرض. */
    fun demoLogin(name: String) {
        user = User(name, AppConstants.DEMO_EMAIL, isDemo = true)
    }

    fun changePassword(current: String, newPassword: String, confirm: String): AuthResult {
        val currentUser = user ?: return AuthResult.INVALID_CREDENTIALS
        if (currentUser.isDemo) return AuthResult.DEMO_ACCOUNT
        val account = accounts[currentUser.email] ?: return AuthResult.INVALID_CREDENTIALS
        if (current.isEmpty() || newPassword.isEmpty() || confirm.isEmpty()) return AuthResult.EMPTY_FIELDS
        if (account.password != current) return AuthResult.INVALID_CREDENTIALS
        if (newPassword.length < 6) return AuthResult.SHORT_PASSWORD
        if (newPassword != confirm) return AuthResult.MISMATCH

        accounts[currentUser.email] = account.copy(password = newPassword)
        return AuthResult.SUCCESS
    }

    fun logout() {
        user = null
    }

    private fun isValidEmail(value: String): Boolean =
        Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$").matches(value)
}
