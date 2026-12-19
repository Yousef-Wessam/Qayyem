package com.qayyem.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qayyem.app.QayyemState
import com.qayyem.app.R
import com.qayyem.app.ui.components.QayyemTopBar
import com.qayyem.app.ui.components.ScreenSubtitle
import com.qayyem.app.ui.components.ScreenTitle
import com.qayyem.app.ui.theme.Background
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.HeroEnd
import com.qayyem.app.ui.theme.HeroStart
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.White

/**
 * شاشة المكافآت: رصيد النقاط، إزاي تجمع نقاط، والشارات.
 * الأرقام ثابتة في التصميم (120 نقطة) لأن مفيش حساب حقيقي للنقاط.
 */
@Composable
fun RewardsScreen(
    state: QayyemState,
    onNotifications: () -> Unit,
    onProfile: () -> Unit,
    onLogin: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().background(Background)) {
        QayyemTopBar(state, onNotifications, onProfile, onLogin)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(start = Dims.Gutter, end = Dims.Gutter, top = 16.dp, bottom = 24.dp)
        ) {
            ScreenTitle(stringResource(R.string.rewards_title))
            ScreenSubtitle(stringResource(R.string.rewards_sub))

            // ---------- كارت الرصيد ----------
            Spacer(Modifier.height(14.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(Dims.CardRadius))
                    .background(Brush.linearGradient(listOf(HeroStart, HeroEnd)))
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(stringResource(R.string.rewards_balance), fontSize = 12.sp, color = White)
                    Spacer(Modifier.width(4.dp))
                    Icon(painterResource(R.drawable.ic_trophy), null, Modifier.size(14.dp), tint = White)
                }
                Text(
                    stringResource(R.string.rewards_points),
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    color = White
                )
                Text(stringResource(R.string.rewards_level), fontSize = 12.sp, color = Color(0xF2FFFFFF))

                Spacer(Modifier.height(14.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(Color(0x59FFFFFF))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(White)
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text(stringResource(R.string.rewards_progress), fontSize = 11.sp, color = Color(0xF2FFFFFF))
            }

            // ---------- إزاي تجمع نقاط ----------
            Spacer(Modifier.height(18.dp))
            Text(
                stringResource(R.string.rewards_how),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                InfoCard(
                    iconRes = R.drawable.ic_star,
                    title = stringResource(R.string.rewards_earn_review),
                    description = stringResource(R.string.rewards_earn_review_desc),
                    modifier = Modifier.weight(1f)
                )
                InfoCard(
                    iconRes = R.drawable.ic_location,
                    title = stringResource(R.string.rewards_earn_place),
                    description = stringResource(R.string.rewards_earn_place_desc),
                    modifier = Modifier.weight(1f)
                )
                InfoCard(
                    iconRes = R.drawable.ic_trophy,
                    title = stringResource(R.string.rewards_earn_rank),
                    description = stringResource(R.string.rewards_earn_rank_desc),
                    modifier = Modifier.weight(1f)
                )
            }

            // ---------- الشارات ----------
            Spacer(Modifier.height(18.dp))
            Text(
                stringResource(R.string.rewards_achievements),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                InfoCard(
                    iconRes = R.drawable.ic_medal,
                    title = stringResource(R.string.rewards_badge_first),
                    description = stringResource(R.string.rewards_badge_first_desc),
                    iconSize = 24.dp,
                    modifier = Modifier.weight(1f)
                )
                InfoCard(
                    iconRes = R.drawable.ic_chat,
                    title = stringResource(R.string.rewards_badge_voice),
                    description = stringResource(R.string.rewards_badge_voice_desc),
                    iconSize = 24.dp,
                    tint = Muted,
                    modifier = Modifier.weight(1f)
                )
                InfoCard(
                    iconRes = R.drawable.ic_location,
                    title = stringResource(R.string.rewards_badge_explorer),
                    description = stringResource(R.string.rewards_badge_explorer_desc),
                    iconSize = 24.dp,
                    tint = Muted,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

/** كارت صغير: أيقونة فوق، وبعدها العنوان والوصف. */
@Composable
private fun InfoCard(
    iconRes: Int,
    title: String,
    description: String,
    modifier: Modifier,
    iconSize: androidx.compose.ui.unit.Dp = 22.dp,
    tint: Color = Orange
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(Dims.CardRadius))
            .background(White)
            .border(1.dp, Border, RoundedCornerShape(Dims.CardRadius))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(painterResource(iconRes), null, Modifier.size(iconSize), tint = tint)
        Spacer(Modifier.height(6.dp))
        Text(
            title,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = Ink,
            textAlign = TextAlign.Center
        )
        Text(description, fontSize = 11.sp, color = Muted, textAlign = TextAlign.Center)
    }
}
