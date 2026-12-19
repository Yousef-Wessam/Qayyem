package com.qayyem.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qayyem.app.R
import com.qayyem.app.data.Place
import com.qayyem.app.data.Review
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Bronze
import com.qayyem.app.ui.theme.CafeSoft
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.Peach
import com.qayyem.app.ui.theme.Sand
import com.qayyem.app.ui.theme.Star
import com.qayyem.app.ui.theme.White
import com.qayyem.app.util.Formats

/**
 * كروت الأماكن والتقييمات. الكارت بيتكرر في أكتر من شاشة، فمكتوب مرة واحدة هنا.
 */

/** شارة صغيرة بتقول المكان مطعم ولا كافيه، بلون مختلف لكل نوع. */
@Composable
fun TypeBadge(type: String) {
    val isCafe = type == Place.TYPE_CAFE
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(if (isCafe) CafeSoft else Peach)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painterResource(if (isCafe) R.drawable.ic_cup else R.drawable.ic_cutlery),
            null,
            Modifier.size(12.dp),
            tint = if (isCafe) Bronze else Orange
        )
        Spacer(Modifier.width(4.dp))
        Text(
            type,
            fontSize = 10.sp,
            color = if (isCafe) Bronze else Orange
        )
    }
}

/** سطر التقييم: نجمة + الرقم + عدد التقييمات. */
@Composable
fun RatingLine(rating: Float, count: Int, starSize: Dp = 13.dp, fontSize: Int = 12) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(painterResource(R.drawable.ic_star), null, Modifier.size(starSize), tint = Star)
        Spacer(Modifier.width(3.dp))
        Text(
            Formats.rating(rating),
            fontSize = fontSize.sp,
            fontWeight = FontWeight.SemiBold,
            color = Ink
        )
        Spacer(Modifier.width(4.dp))
        Text(
            stringResource(R.string.reviews_inline, count.toString()),
            fontSize = 11.sp,
            color = Muted
        )
    }
}

/** سطر العنوان مع أيقونة الدبوس. */
@Composable
fun AddressLine(text: String, fontSize: Int = 11) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(painterResource(R.drawable.ic_pin_small), null, Modifier.size(11.dp), tint = Muted)
        Spacer(Modifier.width(3.dp))
        Text(text, fontSize = fontSize.sp, color = Muted, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

/**
 * كارت المكان الأفقي في نتايج البحث: البيانات على اليمين والصورة على الشمال.
 */
@Composable
fun PlaceCard(place: Place, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, Border)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                TypeBadge(place.type)
                Spacer(Modifier.height(6.dp))
                Text(
                    place.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (place.tags.isNotEmpty()) {
                    Spacer(Modifier.height(4.dp))
                    Row {
                        place.tags.take(2).forEachIndexed { index, tag ->
                            if (index > 0) Spacer(Modifier.width(6.dp))
                            TagChip(tag)
                        }
                    }
                }
                Spacer(Modifier.height(6.dp))
                RatingLine(place.ratingAvg, place.ratingCount, starSize = 14.dp, fontSize = 13)
            }
            Spacer(Modifier.width(12.dp))
            CoverImage(
                ref = place.cover,
                modifier = Modifier.size(92.dp).clip(RoundedCornerShape(16.dp))
            )
        }
    }
}

/**
 * الكارت الكبير في الرئيسية (بيتحرك أفقيًا): صورة فوق، وتحت الاسم والتقييم والعنوان،
 * مع شارة "اختيار قيّم" وزرار القلب.
 */
@Composable
fun HomePlaceCard(
    place: Place,
    width: Dp,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onHeartClick: () -> Unit
) {
    Card(
        modifier = Modifier.width(width).clickable { onClick() },
        shape = RoundedCornerShape(Dims.CardRadius),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, Border)
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(118.dp)) {
                CoverImage(ref = place.cover, modifier = Modifier.fillMaxSize())

                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                        .clip(RoundedCornerShape(Dims.ChipRadius))
                        .background(Color(0xF2FFFFFF))
                        .padding(horizontal = 7.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(painterResource(R.drawable.ic_sparkle_small), null, Modifier.size(11.dp), tint = Ink)
                    Spacer(Modifier.width(4.dp))
                    Text(stringResource(R.string.badge_qayyem_pick), fontSize = 11.sp, color = Ink)
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(30.dp)
                        .background(White, CircleShape)
                        .clickable { onHeartClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painterResource(if (isFavorite) R.drawable.ic_heart else R.drawable.ic_heart_border),
                        null,
                        Modifier.size(16.dp),
                        tint = if (isFavorite) Orange else Muted
                    )
                }
            }

            Column(modifier = Modifier.padding(start = 10.dp, top = 8.dp, end = 10.dp, bottom = 10.dp)) {
                Text(
                    place.name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                RatingLine(place.ratingAvg, place.ratingCount)
                Spacer(Modifier.height(2.dp))
                AddressLine(place.address)
            }
        }
    }
}

/**
 * صف في قايمة التريند: رقم الترتيب، الاسم، المدينة والنوع، التقييم، والصورة على الشمال.
 */
@Composable
fun RankedRow(place: Place, rank: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 18.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            rank.toString(),
            modifier = Modifier.width(26.dp),
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Muted
        )
        Spacer(Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                place.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Ink,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            AddressLine("${place.city} · ${place.type}")
            Spacer(Modifier.height(2.dp))
            RatingLine(place.ratingAvg, place.ratingCount)
        }
        Spacer(Modifier.width(10.dp))
        CoverImage(ref = place.cover, modifier = Modifier.size(54.dp).clip(CircleShape))
    }
}

/** كارت تقييم في شاشة تفاصيل المكان. */
@Composable
fun ReviewCard(review: Review) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, Border)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                InitialsAvatar(review.userName, size = 40.dp, fontSize = 14)
                Spacer(Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        review.userName,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Ink,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(Formats.relative(review.createdAt), fontSize = 11.sp, color = Muted)
                }
                StarRow(review.rating, size = 12.dp)
            }
            Spacer(Modifier.height(10.dp))
            Text(review.text, fontSize = 13.sp, color = Muted, lineHeight = 20.sp)
        }
    }
}

/** كارت التقييم في شاشة حسابي: اسم المكان والتقييم والنص والتاريخ. */
@Composable
fun MyReviewCard(review: Review, placeName: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, Border)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    placeName,
                    modifier = Modifier.weight(1f),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Icon(painterResource(R.drawable.ic_star), null, Modifier.size(13.dp), tint = Star)
                Spacer(Modifier.width(3.dp))
                Text(Formats.rating(review.rating), fontSize = 12.sp, color = Ink)
            }
            Spacer(Modifier.height(6.dp))
            Text(review.text, fontSize = 12.sp, color = Muted, maxLines = 3, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(6.dp))
            Text(Formats.date(review.createdAt), fontSize = 11.sp, color = Muted)
        }
    }
}
