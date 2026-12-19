package com.qayyem.app

import com.qayyem.app.data.Place
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * اختبارات بسيطة للحالة والبيانات. بتشتغل على الكمبيوتر من غير محاكي
 * (./gradlew testDebugUnitTest) وبتتأكد إن الحسابات والفلترة والتقييمات مظبوطة.
 */
class QayyemStateTest {

    private fun state() = QayyemState()

    @Test
    fun البيانات_التجريبية_فيها_37_مكان_و67_تقييم() {
        val state = state()
        var places = 0
        var reviews = 0
        AppConstants.CITIES.forEach { city ->
            state.city = city
            val inCity = state.search("", emptySet(), null, 0f)
            places += inCity.size
            inCity.forEach { place -> reviews += state.reviewsOf(place.id).size }
        }
        assertEquals(37, places)
        assertEquals(67, reviews)
    }

    @Test
    fun كل_مدينة_فيها_مطاعم_وكافيهات() {
        val state = state()
        AppConstants.CITIES.forEach { city ->
            state.city = city
            assertTrue(city, state.placesOfCity(Place.TYPE_RESTAURANT).isNotEmpty())
            assertTrue(city, state.placesOfCity(Place.TYPE_CAFE).isNotEmpty())
        }
    }

    @Test
    fun تقييم_جديد_بيحدث_المتوسط_والعدد() {
        val state = state()
        val place = state.placesOfCity(Place.TYPE_CAFE).first()
        val beforeAvg = place.ratingAvg
        val beforeCount = place.ratingCount

        state.demoLogin("مستخدم تجريبي")
        state.addReview(place.id, 3f, "تجربة عادية")

        val after = state.place(place.id)
        assertNotNull(after)
        assertEquals(beforeCount + 1, after!!.ratingCount)
        assertTrue(after.ratingAvg < beforeAvg)
    }

    @Test
    fun المكان_الجديد_بيظهر_في_مدينته_وبيتحسب_لصاحبه() {
        val state = state()
        state.demoLogin("مستخدم تجريبي")
        state.city = AppConstants.CITIES.first()
        val before = state.placesOfCity(Place.TYPE_RESTAURANT).size

        val id = state.addPlace(
            name = "مكان الاختبار",
            type = Place.TYPE_RESTAURANT,
            city = state.city,
            address = "شارع الاختبار",
            mapsUrl = "",
            tags = listOf("عائلي"),
            cover = "cover_1"
        )

        assertEquals(before + 1, state.placesOfCity(Place.TYPE_RESTAURANT).size)
        assertNotNull(state.place(id))
        assertEquals(1, state.myPlaceCount())
    }

    @Test
    fun البحث_بيفلتر_بالاسم_والوسوم_والنجوم() {
        val state = state()
        state.city = "المنصورة"

        val all = state.search("", emptySet(), null, 0f)
        assertTrue(all.isNotEmpty())

        val byName = state.search("كافيه", emptySet(), null, 0f)
        assertTrue(byName.all { it.name.contains("كافيه") || it.address.contains("كافيه") })

        val byTag = state.search("", setOf("مكان هادي"), null, 0f)
        assertTrue(byTag.all { it.tags.contains("مكان هادي") })

        val byRating = state.search("", emptySet(), null, 4.6f)
        assertTrue(byRating.all { it.ratingAvg >= 4.6f })

        val byType = state.search("", emptySet(), Place.TYPE_CAFE, 0f)
        assertTrue(byType.all { it.type == Place.TYPE_CAFE })
    }

    @Test
    fun انشاء_حساب_ودخول_وخروج_وتغيير_كلمة_المرور() {
        val state = state()

        assertEquals(AuthResult.EMPTY_FIELDS, state.signUp("", "a@b.com", "123456", "123456"))
        assertEquals(AuthResult.INVALID_EMAIL, state.signUp("يوسف", "wrong", "123456", "123456"))
        assertEquals(AuthResult.SHORT_PASSWORD, state.signUp("يوسف", "yousef@test.com", "123", "123"))
        assertEquals(AuthResult.MISMATCH, state.signUp("يوسف", "yousef@test.com", "123456", "654321"))
        assertEquals(AuthResult.SUCCESS, state.signUp("يوسف", "yousef@test.com", "123456", "123456"))
        assertEquals("يوسف", state.user?.name)
        assertEquals(AuthResult.EMAIL_EXISTS, state.signUp("يوسف", "yousef@test.com", "123456", "123456"))

        state.logout()
        assertNull(state.user)

        assertEquals(AuthResult.INVALID_CREDENTIALS, state.login("yousef@test.com", "غلط"))
        assertEquals(AuthResult.SUCCESS, state.login("yousef@test.com", "123456"))

        assertEquals(AuthResult.INVALID_CREDENTIALS, state.changePassword("غلط", "1234567", "1234567"))
        assertEquals(AuthResult.SUCCESS, state.changePassword("123456", "1234567", "1234567"))

        state.logout()
        assertEquals(AuthResult.SUCCESS, state.login("yousef@test.com", "1234567"))
    }

    @Test
    fun الدخول_السريع_بيبقى_حساب_تجربة_من_غير_كلمة_مرور() {
        val state = state()
        state.demoLogin("مستخدم تجريبي")

        assertEquals(AppConstants.DEMO_EMAIL, state.user?.email)
        assertEquals(true, state.user?.isDemo)
        assertEquals(AuthResult.DEMO_ACCOUNT, state.changePassword("123456", "1234567", "1234567"))
    }
}
