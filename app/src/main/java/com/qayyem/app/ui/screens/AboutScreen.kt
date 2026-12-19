package com.qayyem.app.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qayyem.app.AppConstants
import com.qayyem.app.R
import com.qayyem.app.ui.components.PrimaryButton
import com.qayyem.app.ui.theme.Background
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Bronze
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.Gold
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.Silver
import com.qayyem.app.ui.theme.White

/** عضو في فريق العمل: الحرف الأول، لون الشارة، الاسم، والدور. */
private data class TeamMember(
    val initial: String,
    val color: Color,
    val name: Int,
    val role: Int
)

/**
 * شاشة عن التطبيق والدعم: وصف التطبيق، فريق العمل، وزرار واتساب.
 * زرار واتساب بيظهر بس لو فيه رقم متسجل في AppConstants.SUPPORT_WHATSAPP.
 */
@Composable
fun AboutScreen(onBack: () -> Unit) {
    val context = LocalContext.current

    val team = listOf(
        TeamMember("ب", Gold, R.string.team_baha, R.string.team_baha_role),
        TeamMember("ي", Bronze, R.string.team_yousef, R.string.team_yousef_role),
        TeamMember("م", Silver, R.string.team_mahmoud, R.string.team_mahmoud_role),
        TeamMember("خ", Gold, R.string.team_khaled, R.string.team_khaled_role)
    )

    Column(modifier = Modifier.fillMaxSize().background(Background)) {
        // رأس الشاشة: رجوع + العنوان
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 22.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painterResource(R.drawable.ic_back),
                contentDescription = stringResource(R.string.back),
                modifier = Modifier.size(26.dp).clickable { onBack() },
                tint = Ink
            )
            Spacer(Modifier.width(12.dp))
            Text(
                stringResource(R.string.profile_about_support),
                fontSize = 19.sp,
                fontWeight = FontWeight.SemiBold,
                color = Ink
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(start = Dims.Gutter, end = Dims.Gutter, top = 10.dp, bottom = 54.dp)
        ) {
            // ---------- اللوجو والوصف ----------
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(Dims.CardRadius),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                border = BorderStroke(1.dp, Border)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier.size(72.dp).background(Orange, RoundedCornerShape(26.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(painterResource(R.drawable.ic_star_white), null, Modifier.size(40.dp), tint = White)
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        stringResource(R.string.app_name),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Ink
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        stringResource(R.string.about_body),
                        fontSize = 13.sp,
                        color = Muted,
                        textAlign = TextAlign.Center,
                        lineHeight = 22.sp
                    )
                }
            }

            // ---------- فريق العمل ----------
            Spacer(Modifier.height(20.dp))
            Text(
                stringResource(R.string.about_team),
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = Ink
            )
            Spacer(Modifier.height(10.dp))
            team.chunked(2).forEach { pair ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    pair.forEach { member ->
                        TeamCard(member, Modifier.weight(1f))
                    }
                }
                Spacer(Modifier.height(10.dp))
            }

            // ---------- الدعم ----------
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(Dims.CardRadius),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                border = BorderStroke(1.dp, Border)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(painterResource(R.drawable.ic_chat), null, Modifier.size(18.dp), tint = Orange)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            stringResource(R.string.support_title),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Ink
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        stringResource(R.string.support_body),
                        fontSize = 13.sp,
                        color = Muted,
                        lineHeight = 20.sp
                    )

                    // الزرار بيظهر بس لو فيه رقم دعم متسجل، عشان مفيش رقم شخصي في الكود.
                    if (AppConstants.SUPPORT_WHATSAPP.isNotBlank()) {
                        Spacer(Modifier.height(12.dp))
                        PrimaryButton(
                            text = stringResource(R.string.support_whatsapp),
                            modifier = Modifier.fillMaxWidth(),
                            height = 50.dp,
                            iconRes = R.drawable.ic_chat,
                            onClick = {
                                val uri = Uri.parse("https://wa.me/${AppConstants.SUPPORT_WHATSAPP}")
                                try {
                                    context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                                } catch (error: Exception) {
                                    Toast.makeText(context, R.string.error_generic, Toast.LENGTH_SHORT).show()
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

/** كارت عضو من الفريق. */
@Composable
private fun TeamCard(member: TeamMember, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(Dims.CardRadius),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, Border)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(42.dp).background(member.color, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(member.initial, fontSize = 17.sp, color = White)
            }
            Spacer(Modifier.height(8.dp))
            Text(
                stringResource(member.name),
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = Ink,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(3.dp))
            Text(
                stringResource(member.role),
                fontSize = 11.sp,
                color = Muted,
                textAlign = TextAlign.Center
            )
        }
    }
}
