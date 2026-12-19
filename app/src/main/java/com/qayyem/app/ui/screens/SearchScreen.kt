package com.qayyem.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qayyem.app.AppConstants
import com.qayyem.app.QayyemState
import com.qayyem.app.R
import com.qayyem.app.data.Place
import com.qayyem.app.ui.components.CitySheet
import com.qayyem.app.ui.components.EmptyText
import com.qayyem.app.ui.components.FieldLabel
import com.qayyem.app.ui.components.FilterChip
import com.qayyem.app.ui.components.PlaceCard
import com.qayyem.app.ui.components.QayyemTextField
import com.qayyem.app.ui.components.QayyemTopBar
import com.qayyem.app.ui.components.ScreenSubtitle
import com.qayyem.app.ui.components.ScreenTitle
import com.qayyem.app.ui.components.SelectableTagChip
import com.qayyem.app.ui.theme.Background
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.White

/**
 * شاشة البحث: بحث لحظي بالاسم أو العنوان، مع فلترة بالنوع والمدينة والتقييم والوسوم.
 * كل ما تكتب حرف، النتايج بتتحدث على طول لأن الفلترة بتحصل في [QayyemState].
 */
@Composable
fun SearchScreen(
    state: QayyemState,
    onPlaceClick: (Long) -> Unit,
    onNotifications: () -> Unit,
    onProfile: () -> Unit,
    onLogin: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    var tags by remember { mutableStateOf(emptySet<String>()) }
    var type by remember { mutableStateOf<String?>(null) }
    var minRating by remember { mutableStateOf(0f) }
    var tagsVisible by remember { mutableStateOf(true) }
    var showCitySheet by remember { mutableStateOf(false) }

    val results = state.search(query, tags, type, minRating)

    Column(modifier = Modifier.fillMaxSize().background(Background)) {
        QayyemTopBar(state, onNotifications, onProfile, onLogin)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp)
        ) {
            ScreenTitle(
                stringResource(R.string.search_title),
                modifier = Modifier.padding(start = Dims.Gutter, end = Dims.Gutter, top = 14.dp)
            )
            ScreenSubtitle(
                stringResource(R.string.search_sub),
                modifier = Modifier.padding(start = Dims.Gutter, end = Dims.Gutter)
            )

            // ---------- خانة البحث ----------
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = Dims.Gutter, end = Dims.Gutter, top = 12.dp)
                    .height(46.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(Dims.ButtonRadius))
                        .background(White)
                        .border(1.dp, Border, RoundedCornerShape(Dims.ButtonRadius)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(painterResource(R.drawable.ic_filter), null, Modifier.size(20.dp), tint = Muted)
                }
                Spacer(Modifier.width(8.dp))
                QayyemTextField(
                    value = query,
                    onValueChange = { query = it },
                    hint = stringResource(R.string.search_hint),
                    modifier = Modifier.weight(1f),
                    height = 46.dp,
                    keyboardType = KeyboardType.Text,
                    leadingIcon = R.drawable.ic_search_small
                )
            }

            // ---------- عنوان الوسوم + مسح الكل ----------
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = Dims.Gutter, end = Dims.Gutter, top = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(painterResource(R.drawable.ic_filter), null, Modifier.size(15.dp), tint = Ink)
                Spacer(Modifier.width(6.dp))
                Text(
                    stringResource(R.string.filter_tags),
                    modifier = Modifier.weight(1f),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Ink
                )
                Text(
                    stringResource(R.string.filter_clear_all),
                    modifier = Modifier.clickable {
                        query = ""
                        tags = emptySet()
                        type = null
                        minRating = 0f
                    },
                    fontSize = 12.sp,
                    color = Orange
                )
            }

            // ---------- نوع المكان ----------
            Spacer(Modifier.height(12.dp))
            FieldLabel(stringResource(R.string.search_type), Modifier.padding(horizontal = Dims.Gutter))
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = Dims.Gutter),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    text = stringResource(R.string.filter_all),
                    selected = type == null,
                    modifier = Modifier.weight(1f),
                    onClick = { type = null }
                )
                FilterChip(
                    text = stringResource(R.string.tab_restaurants),
                    selected = type == Place.TYPE_RESTAURANT,
                    modifier = Modifier.weight(1f),
                    onClick = { type = Place.TYPE_RESTAURANT }
                )
                FilterChip(
                    text = stringResource(R.string.tab_cafes),
                    selected = type == Place.TYPE_CAFE,
                    modifier = Modifier.weight(1f),
                    onClick = { type = Place.TYPE_CAFE }
                )
            }

            // ---------- المدينة ----------
            Spacer(Modifier.height(12.dp))
            FieldLabel(stringResource(R.string.search_city), Modifier.padding(horizontal = Dims.Gutter))
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dims.Gutter)
                    .height(46.dp)
                    .clip(RoundedCornerShape(Dims.ButtonRadius))
                    .background(White)
                    .border(1.dp, Border, RoundedCornerShape(Dims.ButtonRadius))
                    .clickable { showCitySheet = true }
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(painterResource(R.drawable.ic_pin_small), null, Modifier.size(14.dp), tint = Muted)
                Spacer(Modifier.width(6.dp))
                Text(state.city, modifier = Modifier.weight(1f), fontSize = 13.sp, color = Ink)
                Icon(
                    painterResource(R.drawable.ic_chevron),
                    null,
                    Modifier.size(14.dp).rotate(90f),
                    tint = Muted
                )
            }

            // ---------- التقييم ----------
            Spacer(Modifier.height(12.dp))
            FieldLabel(stringResource(R.string.search_rating), Modifier.padding(horizontal = Dims.Gutter))
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = Dims.Gutter),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    text = stringResource(R.string.filter_all),
                    selected = minRating == 0f,
                    modifier = Modifier.weight(1f),
                    onClick = { minRating = 0f }
                )
                FilterChip(
                    text = stringResource(R.string.filter_rating_4),
                    selected = minRating == 4f,
                    modifier = Modifier.weight(1f),
                    onClick = { minRating = 4f }
                )
                FilterChip(
                    text = stringResource(R.string.filter_rating_45),
                    selected = minRating == 4.5f,
                    modifier = Modifier.weight(1f),
                    onClick = { minRating = 4.5f }
                )
            }

            // ---------- الوسوم (بتتقفل وتتفتح) ----------
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dims.Gutter)
                    .clickable { tagsVisible = !tagsVisible },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    stringResource(R.string.search_tags_section),
                    modifier = Modifier.weight(1f),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Ink
                )
                Icon(
                    painterResource(R.drawable.ic_chevron),
                    null,
                    Modifier.size(16.dp).rotate(if (tagsVisible) 180f else 0f),
                    tint = Muted
                )
            }

            if (tagsVisible) {
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = Dims.Gutter),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AppConstants.TAGS.forEach { tag ->
                        SelectableTagChip(
                            text = tag,
                            selected = tags.contains(tag),
                            onClick = {
                                tags = if (tags.contains(tag)) tags - tag else tags + tag
                            }
                        )
                    }
                }
            }

            // ---------- النتايج ----------
            Text(
                stringResource(R.string.results_found, results.size.toString()),
                modifier = Modifier.padding(start = Dims.Gutter, end = Dims.Gutter, top = 14.dp),
                fontSize = 12.sp,
                color = Muted
            )

            Spacer(Modifier.height(8.dp))
            if (results.isEmpty()) {
                EmptyText(stringResource(R.string.empty_search))
            } else {
                results.forEach { place ->
                    PlaceCard(place = place, onClick = { onPlaceClick(place.id) })
                }
            }
        }
    }

    if (showCitySheet) {
        CitySheet(
            selected = state.city,
            onSelect = {
                state.city = it
                showCitySheet = false
            },
            onDismiss = { showCitySheet = false }
        )
    }
}
