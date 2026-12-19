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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qayyem.app.PlaceFilter
import com.qayyem.app.QayyemState
import com.qayyem.app.R
import com.qayyem.app.data.Place
import com.qayyem.app.ui.components.CoverImage
import com.qayyem.app.ui.components.EmptyText
import com.qayyem.app.ui.components.QayyemTopBar
import com.qayyem.app.ui.components.RankedRow
import com.qayyem.app.ui.theme.Background
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.Sand
import com.qayyem.app.ui.theme.Star
import com.qayyem.app.ui.theme.White
import com.qayyem.app.util.Formats

/**
 * شاشة التريند: أعلى ثلاثة أماكن في منصة التتويج، وبعدهم قايمة مرتّبة بالكامل.
 * الفلتر فوق بيختار كل الأماكن أو المطاعم أو الكافيهات.
 */
@Composable
fun TrendingScreen(
    state: QayyemState,
    onPlaceClick: (Long) -> Unit,
    onNotifications: () -> Unit,
    onProfile: () -> Unit,
    onLogin: () -> Unit
) {
    var filter by remember { mutableStateOf(PlaceFilter.ALL) }
    val places = state.trending(filter)

    Column(modifier = Modifier.fillMaxSize().background(Background)) {
        QayyemTopBar(state, onNotifications, onProfile, onLogin)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp)
        ) {
            Row(
                modifier = Modifier.padding(start = Dims.Gutter, end = Dims.Gutter, top = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(painterResource(R.drawable.ic_flame), null, Modifier.size(20.dp), tint = Orange)
                Spacer(Modifier.width(8.dp))
                Text(
                    stringResource(R.string.trending_title),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Ink
                )
            }
            Text(
                stringResource(R.string.trending_subtitle, state.city),
                modifier = Modifier.padding(start = Dims.Gutter, end = Dims.Gutter, top = 2.dp),
                fontSize = 12.sp,
                color = Muted
            )

            // ---------- فلتر الكل / مطاعم / كافيهات ----------
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = Dims.Gutter, end = Dims.Gutter, top = 12.dp)
                    .height(44.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Sand)
                    .padding(4.dp)
            ) {
                SegmentTab(
                    text = stringResource(R.string.filter_all_places),
                    selected = filter == PlaceFilter.ALL,
                    modifier = Modifier.weight(1f),
                    onClick = { filter = PlaceFilter.ALL }
                )
                SegmentTab(
                    text = stringResource(R.string.tab_restaurants),
                    selected = filter == PlaceFilter.RESTAURANTS,
                    modifier = Modifier.weight(1f),
                    onClick = { filter = PlaceFilter.RESTAURANTS }
                )
                SegmentTab(
                    text = stringResource(R.string.tab_cafes),
                    selected = filter == PlaceFilter.CAFES,
                    modifier = Modifier.weight(1f),
                    onClick = { filter = PlaceFilter.CAFES }
                )
            }

            // ---------- منصة التتويج: الأول في النص وأكبر ----------
            if (places.size >= 3) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 14.dp, end = 14.dp, top = 16.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    PodiumCard(place = places[1], avatarSize = 56.dp, nameSize = 13, modifier = Modifier.weight(1f))
                    Spacer(Modifier.width(8.dp))
                    PodiumCard(
                        place = places[0],
                        avatarSize = 74.dp,
                        nameSize = 14,
                        highlighted = true,
                        modifier = Modifier.weight(1.12f)
                    )
                    Spacer(Modifier.width(8.dp))
                    PodiumCard(place = places[2], avatarSize = 56.dp, nameSize = 13, modifier = Modifier.weight(1f))
                }
            }

            Text(
                stringResource(R.string.trending_list_title),
                modifier = Modifier.padding(start = Dims.Gutter, end = Dims.Gutter, top = 18.dp),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            // ---------- القايمة المرتّبة ----------
            Spacer(Modifier.height(6.dp))
            if (places.isEmpty()) {
                EmptyText(stringResource(R.string.empty_trending))
            } else {
                Column(modifier = Modifier.fillMaxWidth().background(White).padding(bottom = 8.dp)) {
                    places.forEachIndexed { index, place ->
                        RankedRow(place = place, rank = index + 1, onClick = { onPlaceClick(place.id) })
                    }
                }
            }
        }
    }
}

/** تاب واحدة في الفلتر المقسوم. */
@Composable
private fun SegmentTab(text: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(7.dp))
            .background(if (selected) White else androidx.compose.ui.graphics.Color.Transparent)
            .border(if (selected) 1.dp else 0.dp, if (selected) Border else androidx.compose.ui.graphics.Color.Transparent, RoundedCornerShape(7.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            color = if (selected) Orange else Muted,
            maxLines = 1
        )
    }
}

/** كارت مكان في منصة التتويج. */
@Composable
private fun PodiumCard(
    place: Place,
    avatarSize: Dp,
    nameSize: Int,
    highlighted: Boolean = false,
    modifier: Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(Dims.CardRadius),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, if (highlighted) Orange else Border)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(start = 8.dp, top = 10.dp, end = 8.dp, bottom = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CoverImage(ref = place.cover, modifier = Modifier.size(avatarSize).clip(CircleShape))
            Spacer(Modifier.height(8.dp))
            // بنحجز مساحة سطرين للاسم عشان صف النجوم يقف على نفس السطر في الكروت التلاتة
            Text(
                place.name,
                modifier = Modifier.heightIn(min = 38.dp),
                fontSize = nameSize.sp,
                fontWeight = if (highlighted) FontWeight.Bold else FontWeight.SemiBold,
                color = Ink,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                "${place.city} · ${place.type}",
                fontSize = 11.sp,
                color = Muted,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(R.drawable.ic_star), null, Modifier.size(12.dp), tint = Star)
                Spacer(Modifier.width(3.dp))
                Text(Formats.rating(place.ratingAvg), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Ink)
            }
            if (highlighted) {
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(R.drawable.ic_sparkle_small), null, Modifier.size(11.dp), tint = Orange)
                    Spacer(Modifier.width(3.dp))
                    Text(stringResource(R.string.badge_qayyem_pick), fontSize = 11.sp, color = Orange)
                }
            }
        }
    }
}
