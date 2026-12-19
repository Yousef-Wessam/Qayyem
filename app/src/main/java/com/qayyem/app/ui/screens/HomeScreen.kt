package com.qayyem.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qayyem.app.QayyemState
import com.qayyem.app.R
import com.qayyem.app.data.Place
import com.qayyem.app.ui.components.CoverImage
import com.qayyem.app.ui.components.EmptyText
import com.qayyem.app.ui.components.HomePlaceCard
import com.qayyem.app.ui.components.PrimaryButton
import com.qayyem.app.ui.components.QayyemTopBar
import com.qayyem.app.ui.theme.Background
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.GreenOk
import com.qayyem.app.ui.theme.GreenSoft
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.Peach
import com.qayyem.app.ui.theme.White

/**
 * الشاشة الرئيسية: صورة كبيرة فوق فيها المدينة وزرار البحث، وبعدها اختيار
 * المطاعم أو الكافيهات، وقايمة أماكن المدينة المختارة.
 */
@Composable
fun HomeScreen(
    state: QayyemState,
    onPlaceClick: (Long) -> Unit,
    onSearch: () -> Unit,
    onTrending: () -> Unit,
    onNotifications: () -> Unit,
    onProfile: () -> Unit,
    onLogin: () -> Unit
) {
    // النوع المختار في الرئيسية: مطاعم أو كافيهات.
    var category by remember { mutableStateOf(Place.TYPE_RESTAURANT) }
    var showCitySheet by remember { mutableStateOf(false) }
    val places = state.placesOfCity(category)

    Column(modifier = Modifier.fillMaxSize().background(Background)) {
        QayyemTopBar(
            state = state,
            onNotifications = onNotifications,
            onProfile = onProfile,
            onLogin = onLogin
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp)
        ) {
            // ---------- الصورة الكبيرة ----------
            Box(modifier = Modifier.fillMaxWidth().height(286.dp)) {
                CoverImage(ref = "cover_9", modifier = Modifier.fillMaxSize())
                // تدرّج برتقالي فوق الصورة عشان النص الأبيض يبان
                Box(
                    modifier = Modifier.fillMaxSize().background(
                        Brush.verticalGradient(
                            listOf(Color(0x26F17128), Color(0xBFF17128), Color(0xF2F99541))
                        )
                    )
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(start = Dims.Gutter, end = Dims.Gutter, top = 14.dp, bottom = 16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // شريحة المدينة
                        Row(
                            modifier = Modifier
                                .height(30.dp)
                                .clip(RoundedCornerShape(15.dp))
                                .background(Color(0x33FFFFFF))
                                .border(1.dp, Color(0x59FFFFFF), RoundedCornerShape(15.dp))
                                .clickable { showCitySheet = true }
                                .padding(start = 10.dp, end = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(painterResource(R.drawable.ic_pin_white), null, Modifier.size(12.dp), tint = White)
                            Spacer(Modifier.width(5.dp))
                            Text(state.city, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = White)
                            Spacer(Modifier.width(2.dp))
                            Icon(
                                painterResource(R.drawable.ic_chevron),
                                null,
                                Modifier.size(14.dp).rotate(90f),
                                tint = White
                            )
                        }
                        Spacer(Modifier.weight(1f))
                        Icon(painterResource(R.drawable.ic_sparkle_white), null, Modifier.size(13.dp), tint = White)
                        Spacer(Modifier.width(5.dp))
                        Text(
                            if (state.user == null) stringResource(R.string.hero_hello)
                            else stringResource(R.string.hero_hello_named, state.user?.name.orEmpty()),
                            fontSize = 12.sp,
                            color = White
                        )
                    }

                    Spacer(Modifier.height(10.dp))
                    Text(
                        stringResource(R.string.hero_title),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = White,
                        lineHeight = 30.sp
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(stringResource(R.string.hero_sub), fontSize = 12.sp, color = Color(0xE6FFFFFF))

                    // شريط البحث اللي بيفتح شاشة البحث
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(White)
                            .clickable { onSearch() }
                            .padding(start = 14.dp, end = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            stringResource(R.string.hero_search_hint),
                            modifier = Modifier.weight(1f),
                            fontSize = 12.sp,
                            color = Muted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Icon(
                            painterResource(R.drawable.ic_search_small),
                            null,
                            Modifier.padding(end = 10.dp).size(18.dp),
                            tint = Muted
                        )
                        PrimaryButton(
                            text = stringResource(R.string.hero_search_btn),
                            height = 38.dp,
                            fontSize = 12,
                            iconRes = R.drawable.ic_arrow_white,
                            onClick = onSearch
                        )
                    }

                    Spacer(Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                        Icon(painterResource(R.drawable.ic_sparkle_white), null, Modifier.size(12.dp), tint = White)
                        Spacer(Modifier.width(5.dp))
                        Text(stringResource(R.string.hero_social), fontSize = 11.sp, color = Color(0xF2FFFFFF))
                    }
                }
            }

            // ---------- اختيار المطاعم أو الكافيهات ----------
            Row(
                modifier = Modifier.fillMaxWidth().padding(start = Dims.Gutter, end = Dims.Gutter, top = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CategoryCard(
                    title = stringResource(R.string.cat_restaurants_title),
                    description = stringResource(R.string.cat_restaurants_desc),
                    iconRes = R.drawable.ic_cutlery,
                    tint = Orange,
                    tileColor = Peach,
                    selected = category == Place.TYPE_RESTAURANT,
                    modifier = Modifier.weight(1f),
                    onClick = { category = Place.TYPE_RESTAURANT }
                )
                CategoryCard(
                    title = stringResource(R.string.cat_cafes_title),
                    description = stringResource(R.string.cat_cafes_desc),
                    iconRes = R.drawable.ic_cup,
                    tint = GreenOk,
                    tileColor = GreenSoft,
                    selected = category == Place.TYPE_CAFE,
                    modifier = Modifier.weight(1f),
                    onClick = { category = Place.TYPE_CAFE }
                )
            }

            // ---------- عنوان القسم + عرض الكل ----------
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = Dims.Gutter, end = Dims.Gutter, top = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(painterResource(R.drawable.ic_sparkle), null, Modifier.size(16.dp), tint = Orange)
                Spacer(Modifier.width(6.dp))
                Text(
                    stringResource(R.string.section_worth_trying),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Ink
                )
                Spacer(Modifier.weight(1f))
                Row(
                    modifier = Modifier.clickable { onTrending() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(painterResource(R.drawable.ic_back_small), null, Modifier.size(12.dp), tint = Orange)
                    Text(stringResource(R.string.see_all), fontSize = 12.sp, color = Orange)
                }
            }

            Text(
                stringResource(R.string.places_count, places.size.toString()),
                modifier = Modifier.padding(start = Dims.Gutter, top = 2.dp),
                fontSize = 11.sp,
                color = Muted
            )

            // ---------- كروت الأماكن ----------
            Spacer(Modifier.height(8.dp))
            if (places.isEmpty()) {
                EmptyText(stringResource(R.string.empty_places))
            } else {
                val cardWidth = (LocalConfiguration.current.screenWidthDp.dp * 0.78f)
                LazyRow(
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = Dims.Gutter),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(places) { place ->
                        HomePlaceCard(
                            place = place,
                            width = cardWidth,
                            isFavorite = state.isFavorite(place.id),
                            onClick = { onPlaceClick(place.id) },
                            onHeartClick = { state.toggleFavorite(place.id) }
                        )
                    }
                }
            }
        }
    }

    if (showCitySheet) {
        com.qayyem.app.ui.components.CitySheet(
            selected = state.city,
            onSelect = {
                state.city = it
                showCitySheet = false
            },
            onDismiss = { showCitySheet = false }
        )
    }
}

/** كارت صغير لاختيار المطاعم أو الكافيهات. */
@Composable
private fun CategoryCard(
    title: String,
    description: String,
    iconRes: Int,
    tint: Color,
    tileColor: Color,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(Dims.CardRadius),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, if (selected) Orange else Border)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Ink)
                Spacer(Modifier.height(2.dp))
                Text(description, fontSize = 11.sp, color = Muted)
            }
            Spacer(Modifier.width(6.dp))
            Box(
                modifier = Modifier.size(34.dp).background(tileColor, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(painterResource(iconRes), null, Modifier.size(20.dp), tint = tint)
            }
        }
    }
}
