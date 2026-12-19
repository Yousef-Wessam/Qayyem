package com.qayyem.app.ui.components

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.qayyem.app.AppConstants
import com.qayyem.app.R
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.OrangeDark
import com.qayyem.app.ui.theme.White

/**
 * الشيتين اللي بيطلعوا من تحت: اختيار المدينة، وكتابة تقييم.
 * الاتنين عبارة عن Dialog شفاف في النص، والمحتوى نفسه ملزوق في آخر الشاشة
 * بحواف علوية 26dp — نفس شكل الـ Bottom Sheet في التصميم.
 */

/** الإطار المشترك: خلفية شفافة، ومحتوى أبيض في آخر الشاشة. */
@Composable
private fun BottomSheetFrame(
    onDismiss: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp))
                    .background(White)
            ) {
                // المقبض الصغير اللي بيبان فوق الشيت
                Box(
                    modifier = Modifier
                        .padding(top = 12.dp, bottom = 4.dp)
                        .align(Alignment.CenterHorizontally)
                        .size(width = 40.dp, height = 4.dp)
                        .background(Border, RoundedCornerShape(2.dp))
                )
                content()
            }
        }
    }
}

/** اختيار المدينة: شبكة من عمودين، والمدينة الحالية عليها علامة صح. */
@Composable
fun CitySheet(
    selected: String,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit
) {
    BottomSheetFrame(onDismiss = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = Dims.Gutter, end = Dims.Gutter, top = 12.dp, bottom = 20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(R.string.city_sheet_title),
                    modifier = Modifier.weight(1f),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Ink
                )
                Icon(
                    painterResource(R.drawable.ic_close),
                    contentDescription = null,
                    modifier = Modifier.size(26.dp).clickable { onDismiss() },
                    tint = Ink
                )
            }
            Spacer(Modifier.height(16.dp))

            AppConstants.CITIES.chunked(2).forEach { pair ->
                Row(modifier = Modifier.fillMaxWidth()) {
                    pair.forEachIndexed { index, city ->
                        if (index > 0) Spacer(Modifier.width(10.dp))
                        CityOption(
                            city = city,
                            selected = city == selected,
                            modifier = Modifier.weight(1f),
                            onClick = { onSelect(city) }
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))
            }
        }
    }
}

@Composable
private fun CityOption(city: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val shape = RoundedCornerShape(Dims.ButtonRadius)
    Row(
        modifier = modifier
            .height(52.dp)
            .clip(shape)
            .background(White)
            .border(if (selected) 1.5.dp else 1.dp, if (selected) Orange else Border, shape)
            .clickable { onClick() }
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painterResource(R.drawable.ic_location), null, Modifier.size(16.dp), tint = Muted)
        Spacer(Modifier.width(8.dp))
        Text(
            city,
            modifier = Modifier.weight(1f),
            fontSize = 14.sp,
            color = if (selected) OrangeDark else Ink,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        if (selected) {
            Icon(painterResource(R.drawable.ic_check), null, Modifier.size(16.dp), tint = Orange)
        }
    }
}

/**
 * شيت كتابة التقييم: عنوان المكان، اختيار النجوم، وخانة الكلام.
 * بيتحقق من الاختيار قبل ما ينادي [onSubmit].
 */
@Composable
fun ReviewSheet(
    placeName: String,
    onSubmit: (rating: Int, text: String) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var rating by remember { mutableStateOf(0) }
    var text by remember { mutableStateOf("") }

    BottomSheetFrame(onDismiss = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 24.dp)
        ) {
            Text(
                stringResource(R.string.review_sheet_title, placeName),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Ink
            )
            Spacer(Modifier.height(12.dp))
            Text(stringResource(R.string.your_rating), fontSize = 13.sp, color = Muted)
            Spacer(Modifier.height(6.dp))
            StarInput(rating = rating, onChange = { rating = it })
            Spacer(Modifier.height(14.dp))

            QayyemTextArea(
                value = text,
                onValueChange = { text = it },
                hint = stringResource(R.string.review_hint),
                modifier = Modifier.fillMaxWidth().height(120.dp)
            )
            Spacer(Modifier.height(18.dp))

            PrimaryButton(
                text = stringResource(R.string.review_submit),
                modifier = Modifier.fillMaxWidth(),
                height = 52.dp,
                onClick = {
                    if (rating <= 0) {
                        Toast.makeText(context, R.string.review_error_rating, Toast.LENGTH_SHORT).show()
                    } else if (text.isBlank()) {
                        Toast.makeText(context, R.string.review_error_empty, Toast.LENGTH_SHORT).show()
                    } else {
                        onSubmit(rating, text)
                        onDismiss()
                    }
                }
            )
        }
    }
}
