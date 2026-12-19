package com.qayyem.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qayyem.app.QayyemState
import com.qayyem.app.R
import com.qayyem.app.ui.components.QayyemTopBar
import com.qayyem.app.ui.components.ScreenSubtitle
import com.qayyem.app.ui.components.ScreenTitle
import com.qayyem.app.ui.theme.Background
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.Peach
import com.qayyem.app.ui.theme.White

/** إشعار واحد: العنوان، النص، والوقت. */
private data class Notice(val title: Int, val body: Int, val time: Int)

/**
 * شاشة الإشعارات: أربع إشعارات تجريبية، والنقطة البرتقالية بتقول إنه لسه مقروءش.
 * "تحديد الكل كمقروء" بيشيل النقط كلها.
 */
@Composable
fun NotificationsScreen(
    state: QayyemState,
    onNotifications: () -> Unit,
    onProfile: () -> Unit,
    onLogin: () -> Unit
) {
    // أرقام الإشعارات اللي اتقرت (في الذاكرة بس)
    val read = remember { mutableStateListOf<Int>() }

    val items = listOf(
        Notice(R.string.notif_points_title, R.string.notif_points_body, R.string.time_today),
        Notice(R.string.notif_reviews_title, R.string.notif_reviews_body, R.string.time_two_days),
        Notice(R.string.notif_trending_title, R.string.notif_trending_body, R.string.time_yesterday),
        Notice(R.string.notif_start_title, R.string.notif_start_body, R.string.time_yesterday)
    )

    Column(modifier = Modifier.fillMaxSize().background(Background)) {
        QayyemTopBar(state, onNotifications, onProfile, onLogin)

        Column(modifier = Modifier.padding(start = Dims.Gutter, end = Dims.Gutter, top = 16.dp, bottom = 10.dp)) {
            ScreenTitle(stringResource(R.string.notifications_title))
            ScreenSubtitle(stringResource(R.string.notifications_sub))
            Text(
                stringResource(R.string.notifications_mark_all),
                modifier = Modifier.padding(top = 8.dp).clickable {
                    read.clear()
                    items.indices.forEach { read.add(it) }
                },
                fontSize = 12.sp,
                color = Orange
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .background(White)
        ) {
            items.forEachIndexed { index, item ->
                NoticeRow(notice = item, unread = !read.contains(index))
            }
        }
    }
}

@Composable
private fun NoticeRow(notice: Notice, unread: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = Dims.Gutter, end = Dims.Gutter, top = 14.dp, bottom = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(38.dp).background(Peach, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(painterResource(R.drawable.ic_bell), null, Modifier.size(20.dp), tint = Orange)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(stringResource(notice.title), fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Ink)
            Text(stringResource(notice.body), fontSize = 12.sp, color = Muted)
            Text(stringResource(notice.time), modifier = Modifier.padding(top = 4.dp), fontSize = 11.sp, color = Muted)
        }
        if (unread) {
            Spacer(Modifier.width(8.dp))
            Box(modifier = Modifier.size(8.dp).clip(RoundedCornerShape(4.dp)).background(Orange))
        }
    }
}
