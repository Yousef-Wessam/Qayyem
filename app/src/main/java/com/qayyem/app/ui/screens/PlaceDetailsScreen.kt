package com.qayyem.app.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qayyem.app.QayyemState
import com.qayyem.app.R
import com.qayyem.app.data.Place
import com.qayyem.app.ui.components.CoverImage
import com.qayyem.app.ui.components.EmptyText
import com.qayyem.app.ui.components.PrimaryButton
import com.qayyem.app.ui.components.ReviewCard
import com.qayyem.app.ui.components.ReviewSheet
import com.qayyem.app.ui.components.SecondaryButton
import com.qayyem.app.ui.components.TagChip
import com.qayyem.app.ui.components.TypeBadge
import com.qayyem.app.ui.theme.Background
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.GreenOk
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.Sand
import com.qayyem.app.ui.theme.Star
import com.qayyem.app.ui.theme.White
import com.qayyem.app.util.Formats

/**
 * شاشة تفاصيل المكان: صورة غلاف، بيانات المكان، متوسط التقييم، وتقييمات الناس،
 * وزرار تحت لإضافة تقييم جديد بيفتح شيت من تحت.
 */
@Composable
fun PlaceDetailsScreen(state: QayyemState, placeId: Long, onBack: () -> Unit) {
    val context = LocalContext.current
    val place = state.place(placeId)
    var showReviewSheet by remember { mutableStateOf(false) }

    if (place == null) {
        Box(modifier = Modifier.fillMaxSize().background(Background), contentAlignment = Alignment.Center) {
            Text(stringResource(R.string.error_generic), fontSize = 13.sp, color = Muted)
        }
        return
    }

    val reviews = state.reviewsOf(place.id)

    Column(modifier = Modifier.fillMaxSize().background(Background)) {
        Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(bottom = 18.dp)) {
            // ---------- صورة الغلاف ----------
            Box(modifier = Modifier.fillMaxWidth().height(254.dp)) {
                // الصورة أطول من المساحة بـ26dp عشان الكارت اللي تحتها يركب عليها
                CoverImage(ref = place.cover, modifier = Modifier.fillMaxWidth().height(280.dp))
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .height(120.dp)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0xB3000000), Color(0x4D000000), Color(0x00000000))
                            )
                        )
                )

                CircleIconButton(
                    iconRes = R.drawable.ic_back,
                    modifier = Modifier.align(Alignment.TopStart).padding(14.dp),
                    onClick = onBack
                )
                CircleIconButton(
                    iconRes = R.drawable.ic_share,
                    modifier = Modifier.align(Alignment.TopEnd).padding(14.dp),
                    onClick = {
                        val text = "${place.name} · ${place.city}\n${place.address}"
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, text)
                        }
                        context.startActivity(
                            Intent.createChooser(intent, context.getString(R.string.details_share))
                        )
                    }
                )
            }

            // ---------- كارت بيانات المكان ----------
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp),
                shape = RoundedCornerShape(Dims.CardRadius),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                border = BorderStroke(1.dp, Border)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TypeBadge(place.type)
                        Spacer(Modifier.weight(1f))
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .background(Sand, CircleShape)
                                .clickable { state.toggleFavorite(place.id) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painterResource(
                                    if (state.isFavorite(place.id)) R.drawable.ic_heart else R.drawable.ic_heart_border
                                ),
                                null,
                                Modifier.size(18.dp),
                                tint = if (state.isFavorite(place.id)) Orange else Muted
                            )
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                    Text(place.name, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Ink)
                    Spacer(Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(painterResource(R.drawable.ic_pin_small), null, Modifier.size(12.dp), tint = Muted)
                        Spacer(Modifier.width(4.dp))
                        Text(
                            if (place.address.contains(place.city)) place.address
                            else "${place.address}، ${place.city}",
                            fontSize = 12.sp,
                            color = Muted
                        )
                    }

                    Spacer(Modifier.height(8.dp))
                    Text(
                        stringResource(R.string.details_desc, place.name, place.city),
                        fontSize = 12.sp,
                        color = Muted,
                        lineHeight = 19.sp
                    )

                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        FeatureChip(stringResource(R.string.open_now), GreenOk)
                        FeatureChip(stringResource(R.string.feature_family), Muted)
                        FeatureChip(stringResource(R.string.feature_outdoor), Muted)
                    }

                    if (place.tags.isNotEmpty()) {
                        Spacer(Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            place.tags.take(3).forEach { tag -> TagChip(tag) }
                        }
                    }
                }
            }

            // ---------- متوسط التقييم ----------
            Text(
                stringResource(R.string.reviews_section),
                modifier = Modifier.padding(start = Dims.Gutter, end = Dims.Gutter, top = 16.dp),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            Card(
                modifier = Modifier.fillMaxWidth().padding(start = 14.dp, end = 14.dp, top = 8.dp),
                shape = RoundedCornerShape(Dims.CardRadius),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                border = BorderStroke(1.dp, Border)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        Formats.rating(place.ratingAvg),
                        fontSize = 34.sp,
                        fontWeight = FontWeight.Bold,
                        color = Ink
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                        repeat(5) {
                            Icon(painterResource(R.drawable.ic_star), null, Modifier.size(15.dp), tint = Star)
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        stringResource(R.string.details_reviews_block, place.ratingCount.toString()),
                        fontSize = 12.sp,
                        color = Muted
                    )
                    Spacer(Modifier.height(10.dp))
                    SecondaryButton(
                        text = stringResource(R.string.btn_maps),
                        modifier = Modifier.fillMaxWidth(),
                        height = 40.dp,
                        onClick = { openMaps(context, place) }
                    )
                }
            }

            // ---------- التقييمات ----------
            Spacer(Modifier.height(10.dp))
            if (reviews.isEmpty()) {
                EmptyText(stringResource(R.string.no_reviews))
            } else {
                reviews.forEach { review -> ReviewCard(review) }
            }
        }

        // ---------- زرار إضافة تقييم ----------
        PrimaryButton(
            text = stringResource(R.string.btn_add_review),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = Dims.Gutter, end = Dims.Gutter, top = 8.dp, bottom = 12.dp),
            iconRes = R.drawable.ic_star_border_white,
            onClick = {
                if (state.user == null) {
                    Toast.makeText(context, R.string.review_error_login, Toast.LENGTH_SHORT).show()
                } else {
                    showReviewSheet = true
                }
            }
        )
    }

    if (showReviewSheet) {
        ReviewSheet(
            placeName = place.name,
            onSubmit = { rating, text ->
                state.addReview(place.id, rating.toFloat(), text)
                Toast.makeText(context, R.string.review_added, Toast.LENGTH_SHORT).show()
            },
            onDismiss = { showReviewSheet = false }
        )
    }
}

/** دايرة بيضاء فيها أيقونة، زي زراير الرجوع والمشاركة فوق صورة الغلاف. */
@Composable
private fun CircleIconButton(iconRes: Int, modifier: Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier.size(38.dp).background(White, CircleShape).clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(painterResource(iconRes), null, Modifier.size(20.dp), tint = Ink)
    }
}

/** شريحة صغيرة فيها علامة صح (مفتوح دلوقتي / مناسب للعيلة). */
@Composable
private fun FeatureChip(text: String, color: Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(Dims.ChipRadius))
            .background(Sand)
            .padding(horizontal = 8.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painterResource(R.drawable.ic_check_small), null, Modifier.size(11.dp), tint = color)
        Spacer(Modifier.width(4.dp))
        Text(text, fontSize = 11.sp, color = color, maxLines = 1)
    }
}

/** بيفتح المكان في خرائط جوجل: اللينك المحفوظ، أو بحث بالاسم والعنوان. */
private fun openMaps(context: android.content.Context, place: Place) {
    val query = Uri.encode("${place.name} ${place.address} ${place.city}")
    val uri = if (place.mapsUrl.startsWith("http")) {
        Uri.parse(place.mapsUrl)
    } else {
        Uri.parse("https://www.google.com/maps/search/?api=1&query=$query")
    }
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, uri))
    } catch (error: Exception) {
        Toast.makeText(context, R.string.error_generic, Toast.LENGTH_SHORT).show()
    }
}
