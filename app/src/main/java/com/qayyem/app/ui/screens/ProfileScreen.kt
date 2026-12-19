package com.qayyem.app.ui.screens

import android.widget.Toast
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qayyem.app.AuthResult
import com.qayyem.app.QayyemState
import com.qayyem.app.R
import com.qayyem.app.ui.components.CitySheet
import com.qayyem.app.ui.components.EmptyText
import com.qayyem.app.ui.components.FieldLabel
import com.qayyem.app.ui.components.InitialsAvatar
import com.qayyem.app.ui.components.MyReviewCard
import com.qayyem.app.ui.components.PlaceCard
import com.qayyem.app.ui.components.PrimaryButton
import com.qayyem.app.ui.components.QayyemTextField
import com.qayyem.app.ui.components.QayyemTopBar
import com.qayyem.app.ui.components.SecondaryButton
import com.qayyem.app.ui.theme.Background
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.ErrorRed
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.Sand
import com.qayyem.app.ui.theme.White

/**
 * شاشة حسابي: بيانات المستخدم، الأرقام والشارات، تقييماتي وأماكني المفضلة،
 * وتغيير كلمة المرور وتسجيل الخروج.
 */
@Composable
fun ProfileScreen(
    state: QayyemState,
    onPlaceClick: (Long) -> Unit,
    onRewards: () -> Unit,
    onAbout: () -> Unit,
    onSearch: () -> Unit,
    onNotifications: () -> Unit,
    onLogin: () -> Unit,
    onLoggedOut: () -> Unit
) {
    val context = LocalContext.current
    val currentUser = state.user
    val isDemo = currentUser?.isDemo == true

    var showReviewsTab by remember { mutableStateOf(true) }
    var showCitySheet by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    var currentPassword by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    val displayName = currentUser?.name?.takeIf { it.isNotBlank() } ?: stringResource(R.string.profile_guest)
    val displayEmail = currentUser?.email?.takeIf { it.isNotBlank() } ?: stringResource(R.string.profile_guest_hint)

    val myReviews = state.myReviews()
    val favorites = state.favoritePlaces()

    Column(modifier = Modifier.fillMaxSize().background(Background)) {
        QayyemTopBar(state, onNotifications, onProfile = {}, onLogin = onLogin)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp)
        ) {
            // ---------- الاسم والصورة ----------
            Row(
                modifier = Modifier.fillMaxWidth().padding(start = Dims.Gutter, end = Dims.Gutter, top = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                InitialsAvatar(name = displayName, size = 52.dp, fontSize = 18, color = Orange)
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        displayName,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Ink,
                        maxLines = 1
                    )
                    Text(
                        displayEmail,
                        fontSize = 11.sp,
                        color = Muted,
                        maxLines = 1
                    )
                }
                Text(
                    stringResource(R.string.change_city),
                    modifier = Modifier.clickable { showCitySheet = true },
                    fontSize = 12.sp,
                    color = Orange
                )
                Spacer(Modifier.width(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(R.drawable.ic_pin_small), null, Modifier.size(11.dp), tint = Muted)
                    Text(state.city, fontSize = 12.sp, color = Muted)
                }
            }

            // ---------- الأرقام ----------
            Card(
                modifier = Modifier.fillMaxWidth().padding(start = 14.dp, end = 14.dp, top = 14.dp),
                shape = RoundedCornerShape(Dims.CardRadius),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Border)
            ) {
                Row(modifier = Modifier.padding(vertical = 14.dp)) {
                    StatColumn(
                        value = stringResource(R.string.rewards_points),
                        label = stringResource(R.string.profile_points),
                        modifier = Modifier.weight(1f),
                        onClick = onRewards
                    )
                    Box(Modifier.width(1.dp).height(44.dp).background(Border))
                    StatColumn(
                        value = state.myReviewCount().toString(),
                        label = stringResource(R.string.profile_ratings),
                        modifier = Modifier.weight(1f)
                    )
                    Box(Modifier.width(1.dp).height(44.dp).background(Border))
                    StatColumn(
                        value = state.myPlaceCount().toString(),
                        label = stringResource(R.string.profile_places_added),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // ---------- الشارات ----------
            Text(
                stringResource(R.string.profile_badges),
                modifier = Modifier.padding(start = Dims.Gutter, end = Dims.Gutter, top = 16.dp),
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )
            Row(
                modifier = Modifier.fillMaxWidth().padding(start = Dims.Gutter, end = Dims.Gutter, top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                BadgeCard(R.drawable.ic_medal, stringResource(R.string.rewards_badge_first), Modifier.weight(1f))
                BadgeCard(R.drawable.ic_chat, stringResource(R.string.rewards_badge_voice), Modifier.weight(1f))
            }

            // ---------- تابات: تقييماتي / المفضلة ----------
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = Dims.Gutter, end = Dims.Gutter, top = 16.dp)
                    .height(44.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Sand)
                    .padding(4.dp)
            ) {
                ProfileTab(
                    text = stringResource(R.string.profile_tab_reviews),
                    selected = showReviewsTab,
                    modifier = Modifier.weight(1f),
                    onClick = { showReviewsTab = true }
                )
                ProfileTab(
                    text = stringResource(R.string.profile_tab_favorites),
                    selected = !showReviewsTab,
                    modifier = Modifier.weight(1f),
                    onClick = { showReviewsTab = false }
                )
            }

            Spacer(Modifier.height(10.dp))
            if (showReviewsTab) {
                if (myReviews.isEmpty()) {
                    EmptyReviewsBlock(onAddReview = onSearch)
                } else {
                    Column(modifier = Modifier.padding(horizontal = 14.dp)) {
                        myReviews.forEach { review ->
                            MyReviewCard(
                                review = review,
                                placeName = state.place(review.placeId)?.name.orEmpty()
                            )
                        }
                    }
                }
            } else {
                if (favorites.isEmpty()) {
                    EmptyText(stringResource(R.string.empty_places))
                } else {
                    favorites.forEach { place ->
                        PlaceCard(place = place, onClick = { onPlaceClick(place.id) })
                    }
                }
            }

            // ---------- تغيير كلمة المرور (مش لحساب التجربة) ----------
            if (currentUser != null && !isDemo) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(start = Dims.Gutter, end = Dims.Gutter, top = 20.dp),
                    shape = RoundedCornerShape(Dims.CardRadius),
                    colors = CardDefaults.cardColors(containerColor = White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Border)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            stringResource(R.string.profile_password_title),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Ink
                        )
                        Spacer(Modifier.height(8.dp))
                        QayyemTextField(
                            value = currentPassword,
                            onValueChange = { currentPassword = it },
                            hint = stringResource(R.string.hint_current_password),
                            modifier = Modifier.fillMaxWidth(),
                            height = 46.dp,
                            keyboardType = KeyboardType.Password,
                            isPassword = true
                        )
                        Spacer(Modifier.height(8.dp))
                        QayyemTextField(
                            value = newPassword,
                            onValueChange = { newPassword = it },
                            hint = stringResource(R.string.hint_new_password),
                            modifier = Modifier.fillMaxWidth(),
                            height = 46.dp,
                            keyboardType = KeyboardType.Password,
                            isPassword = true
                        )
                        Spacer(Modifier.height(8.dp))
                        QayyemTextField(
                            value = confirmPassword,
                            onValueChange = { confirmPassword = it },
                            hint = stringResource(R.string.hint_confirm_password),
                            modifier = Modifier.fillMaxWidth(),
                            height = 46.dp,
                            keyboardType = KeyboardType.Password,
                            isPassword = true
                        )
                        Spacer(Modifier.height(10.dp))
                        SecondaryButton(
                            text = stringResource(R.string.profile_save_password),
                            modifier = Modifier.fillMaxWidth(),
                            height = 42.dp,
                            onClick = {
                                val result = state.changePassword(currentPassword, newPassword, confirmPassword)
                                if (result == AuthResult.SUCCESS) {
                                    currentPassword = ""
                                    newPassword = ""
                                    confirmPassword = ""
                                }
                                Toast.makeText(context, passwordMessage(result), Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                }
            }

            // ---------- إعدادات الحساب ----------
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = Dims.Gutter, end = Dims.Gutter, top = 12.dp)
                    .height(48.dp)
                    .clip(RoundedCornerShape(Dims.CardRadius))
                    .background(White)
                    .border(1.dp, Border, RoundedCornerShape(Dims.CardRadius))
                    .clickable { onAbout() }
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(painterResource(R.drawable.ic_gear), null, Modifier.size(16.dp), tint = Muted)
                Spacer(Modifier.width(8.dp))
                Text(
                    stringResource(R.string.profile_settings),
                    modifier = Modifier.weight(1f),
                    fontSize = 13.sp,
                    color = Ink
                )
                Icon(painterResource(R.drawable.ic_chevron), null, Modifier.size(14.dp), tint = Muted)
            }

            // ---------- تسجيل الخروج ----------
            Spacer(Modifier.height(10.dp))
            SecondaryButton(
                text = stringResource(R.string.profile_logout),
                modifier = Modifier.fillMaxWidth().padding(horizontal = Dims.Gutter),
                height = 46.dp,
                fontSize = 13,
                color = ErrorRed,
                onClick = { showLogoutDialog = true }
            )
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

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = null,
            text = { Text(stringResource(R.string.logout_confirm), fontSize = 14.sp, color = Ink) },
            confirmButton = {
                TextButton(onClick = {
                    showLogoutDialog = false
                    state.logout()
                    onLoggedOut()
                }) { Text(stringResource(R.string.logout_yes), color = ErrorRed) }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text(stringResource(R.string.cancel), color = Muted)
                }
            },
            containerColor = White
        )
    }
}

/** عمود رقم في كارت الأرقام. */
@Composable
private fun StatColumn(
    value: String,
    label: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Column(
        modifier = if (onClick != null) modifier.clickable { onClick() } else modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Orange)
        Text(label, fontSize = 11.sp, color = Muted)
    }
}

/** كارت شارة صغير. */
@Composable
private fun BadgeCard(iconRes: Int, text: String, modifier: Modifier) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(Dims.CardRadius))
            .background(White)
            .border(1.dp, Border, RoundedCornerShape(Dims.CardRadius))
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painterResource(iconRes), null, Modifier.size(16.dp), tint = Orange)
        Spacer(Modifier.width(6.dp))
        Text(text, fontSize = 12.sp, color = Ink, maxLines = 1)
    }
}

/** تاب في شاشة حسابي. */
@Composable
private fun ProfileTab(text: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(7.dp))
            .background(if (selected) White else Color.Transparent)
            .border(
                if (selected) 1.dp else 0.dp,
                if (selected) Border else Color.Transparent,
                RoundedCornerShape(7.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            color = if (selected) Ink else Muted,
            maxLines = 1
        )
    }
}

/** الشكل اللي بيظهر لما مفيش تقييمات لسه. */
@Composable
private fun EmptyReviewsBlock(onAddReview: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(painterResource(R.drawable.ic_search_small), null, Modifier.size(34.dp), tint = Orange)
        Spacer(Modifier.height(8.dp))
        Text(
            stringResource(R.string.profile_empty_title),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Ink,
            textAlign = TextAlign.Center
        )
        Text(
            stringResource(R.string.profile_empty_sub),
            fontSize = 12.sp,
            color = Muted,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(12.dp))
        PrimaryButton(
            text = stringResource(R.string.profile_add_first),
            height = 40.dp,
            fontSize = 12,
            onClick = onAddReview
        )
    }
}

/** رسالة نتيجة تغيير كلمة المرور. */
private fun passwordMessage(result: AuthResult): Int = when (result) {
    AuthResult.SUCCESS -> R.string.password_updated
    AuthResult.INVALID_CREDENTIALS -> R.string.password_error_old
    AuthResult.MISMATCH -> R.string.auth_error_password_mismatch
    AuthResult.SHORT_PASSWORD -> R.string.auth_error_short_password
    AuthResult.DEMO_ACCOUNT -> R.string.password_demo_error
    else -> R.string.auth_error_fields
}
