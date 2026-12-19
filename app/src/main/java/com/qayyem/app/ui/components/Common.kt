package com.qayyem.app.ui.components

import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt
import androidx.compose.foundation.text.KeyboardOptions
import com.qayyem.app.QayyemState
import com.qayyem.app.R
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.Sand
import com.qayyem.app.ui.theme.Star
import com.qayyem.app.ui.theme.White

/**
 * العناصر الصغيرة اللي بتتكرر في أكتر من شاشة: الشريط العلوي، الأزرار، خانات الكتابة،
 * الشرائح، النجوم، والصورة. أي شاشة بتستعملهم بدل ما تكرر نفس الكود.
 */

// ---------------- الشريط العلوي ----------------

/**
 * شريط التطبيق العلوي: اللوجو واسم التطبيق، وزرار الإشعارات، وحساب المستخدم.
 * لو مفيش مستخدم مسجل بيظهر زرار "تسجيل الدخول".
 */
@Composable
fun QayyemTopBar(
    state: QayyemState,
    onNotifications: () -> Unit,
    onProfile: () -> Unit,
    onLogin: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(Dims.TopBar)
            .background(White)
            .padding(horizontal = Dims.Gutter),
        verticalAlignment = Alignment.CenterVertically
    ) {
        LogoMark(size = 30.dp)
        Spacer(Modifier.width(8.dp))
        Column {
            Text(stringResource(R.string.app_name), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Ink)
            Text(stringResource(R.string.brand_tagline), fontSize = 11.sp, color = Muted)
        }
        Spacer(Modifier.weight(1f))
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .clickable { onNotifications() },
            contentAlignment = Alignment.Center
        ) {
            Icon(painterResource(R.drawable.ic_bell), null, Modifier.size(22.dp), tint = Muted)
        }
        Spacer(Modifier.width(6.dp))

        val currentUser = state.user
        if (currentUser != null) {
            AccountChip(name = currentUser.name, onClick = onProfile)
        } else {
            LoginPill(onClick = onLogin)
        }
    }
}

@Composable
fun LogoMark(size: Dp) {
    Box(
        modifier = Modifier.size(size).background(Orange, RoundedCornerShape(10.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(painterResource(R.drawable.ic_star_white), null, Modifier.size(size * 0.55f), tint = White)
    }
}

@Composable
private fun AccountChip(name: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .height(34.dp)
            .clip(RoundedCornerShape(Dims.ChipRadius))
            .background(Sand)
            .clickable { onClick() }
            .padding(start = 4.dp, end = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(26.dp).background(Orange, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                initialsOf(name),
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                color = White
            )
        }
        Spacer(Modifier.width(6.dp))
        Text(
            name,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = Ink,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun LoginPill(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .height(34.dp)
            .clip(RoundedCornerShape(Dims.ButtonRadius))
            .background(White)
            .border(1.dp, Border, RoundedCornerShape(Dims.ButtonRadius))
            .clickable { onClick() }
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(stringResource(R.string.btn_login), fontSize = 12.sp, color = Ink)
    }
}

// ---------------- العناوين ----------------

/** عنوان شاشة كبير (22sp) زي "التريند" و"مكانك الجاي هنا". */
@Composable
fun ScreenTitle(text: String, modifier: Modifier = Modifier) {
    Text(text, modifier = modifier, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Ink)
}

/** سطر توضيحي تحت عنوان الشاشة. */
@Composable
fun ScreenSubtitle(text: String, modifier: Modifier = Modifier) {
    Text(text, modifier = modifier, fontSize = 12.sp, color = Muted)
}

/** عنوان قسم جوه الشاشة، مع أيقونة صغيرة على الشمال. */
@Composable
fun SectionTitle(iconRes: Int, text: String, trailing: (@Composable () -> Unit)? = null) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(painterResource(iconRes), null, Modifier.size(16.dp), tint = Orange)
        Spacer(Modifier.width(6.dp))
        Text(text, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Ink)
        Spacer(Modifier.weight(1f))
        if (trailing != null) trailing()
    }
}

/** اللابل الصغير اللي فوق خانة الكتابة. */
@Composable
fun FieldLabel(text: String, modifier: Modifier = Modifier) {
    Text(text, modifier = modifier, fontSize = 13.sp, color = Muted)
}

// ---------------- الأزرار ----------------

/** الزرار الأساسي: خلفية برتقالي ونص أبيض. */
@Composable
fun PrimaryButton(
    text: String,
    modifier: Modifier = Modifier,
    height: Dp = 48.dp,
    iconRes: Int? = null,
    fontSize: Int = 14,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(Dims.ButtonRadius)
    Row(
        modifier = modifier
            .height(height)
            .clip(shape)
            .background(Orange)
            .clickable { onClick() }
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (iconRes != null) {
            Icon(painterResource(iconRes), null, Modifier.size(16.dp), tint = White)
            Spacer(Modifier.width(6.dp))
        }
        Text(text, fontSize = fontSize.sp, fontWeight = FontWeight.SemiBold, color = White)
    }
}

/** الزرار الثانوي: أبيض بحدود رمادية. */
@Composable
fun SecondaryButton(
    text: String,
    modifier: Modifier = Modifier,
    height: Dp = 48.dp,
    fontSize: Int = 12,
    color: Color = Ink,
    iconRes: Int? = null,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(Dims.ButtonRadius)
    Row(
        modifier = modifier
            .height(height)
            .clip(shape)
            .background(White)
            .border(1.dp, Border, shape)
            .clickable { onClick() }
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (iconRes != null) {
            Icon(painterResource(iconRes), null, Modifier.size(16.dp), tint = color)
            Spacer(Modifier.width(6.dp))
        }
        Text(text, fontSize = fontSize.sp, fontWeight = FontWeight.SemiBold, color = color)
    }
}

// ---------------- خانات الكتابة ----------------

/**
 * خانة كتابة واحدة. استخدمنا BasicTextField عشان نقدر نتحكم في الشكل بالظبط:
 * خلفية بيضاء، حدود رمادية، وحواف 6dp زي التصميم.
 */
@Composable
fun QayyemTextField(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier,
    height: Dp = 48.dp,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false,
    fontSize: Int = 13,
    leadingIcon: Int? = null,
    trailing: (@Composable () -> Unit)? = null
) {
    val shape = RoundedCornerShape(Dims.ButtonRadius)
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .height(height)
            .clip(shape)
            .background(White)
            .border(1.dp, Border, shape),
        textStyle = TextStyle(fontSize = fontSize.sp, color = Ink, textAlign = TextAlign.Start),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        cursorBrush = SolidColor(Orange),
        decorationBox = { field ->
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (leadingIcon != null) {
                    Icon(painterResource(leadingIcon), null, Modifier.size(16.dp), tint = Muted)
                    Spacer(Modifier.width(6.dp))
                }
                Box(Modifier.weight(1f)) {
                    if (value.isEmpty()) Text(hint, fontSize = fontSize.sp, color = Muted)
                    field()
                }
                if (trailing != null) trailing()
            }
        }
    )
}

/** خانة كتابة كبيرة متعددة السطور (تقييم أو ملاحظة). */
@Composable
fun QayyemTextArea(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(Dims.ButtonRadius)
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .clip(shape)
            .background(White)
            .border(1.dp, Border, shape),
        textStyle = TextStyle(fontSize = 14.sp, color = Ink, textAlign = TextAlign.Start),
        cursorBrush = SolidColor(Orange),
        decorationBox = { field ->
            Box(Modifier.fillMaxSize().padding(14.dp)) {
                if (value.isEmpty()) Text(hint, fontSize = 14.sp, color = Muted)
                field()
            }
        }
    )
}

// ---------------- الشرائح ----------------

/** شريحة صغيرة مقروءة (وسم تحت اسم المكان مثلًا). */
@Composable
fun TagChip(text: String, withIcon: Boolean = true) {
    Row(
        modifier = Modifier
            .height(24.dp)
            .clip(RoundedCornerShape(Dims.ChipRadius))
            .background(Sand)
            .padding(horizontal = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (withIcon) {
            Icon(painterResource(R.drawable.ic_tag), null, Modifier.size(11.dp), tint = Muted)
            Spacer(Modifier.width(3.dp))
        }
        Text(text, fontSize = 11.sp, color = Muted, maxLines = 1)
    }
}

/** شريحة قابلة للاختيار (فلتر). */
@Composable
fun SelectableTagChip(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(Dims.ChipRadius)
    Row(
        modifier = modifier
            .height(34.dp)
            .clip(shape)
            .background(if (selected) Orange else Sand)
            .clickable { onClick() }
            .padding(horizontal = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painterResource(R.drawable.ic_tag),
            null,
            Modifier.size(13.dp),
            tint = if (selected) White else Ink
        )
        Spacer(Modifier.width(4.dp))
        Text(
            text,
            fontSize = 12.sp,
            color = if (selected) White else Muted,
            maxLines = 1
        )
    }
}

/** شريحة فلتر عريضة (نوع المكان أو عدد النجوم) في صف مقسوم بالتساوي. */
@Composable
fun FilterChip(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(Dims.ChipRadius)
    Box(
        modifier = modifier
            .height(36.dp)
            .clip(shape)
            .background(if (selected) com.qayyem.app.ui.theme.Peach else Sand)
            .border(1.dp, if (selected) Orange else Sand, shape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text, fontSize = 12.sp, color = if (selected) Orange else Muted)
    }
}

// ---------------- النجوم ----------------

/** صف نجوم للقراءة فقط: بيملى حسب التقييم. */
@Composable
fun StarRow(rating: Float, size: Dp = 13.dp, color: Color = Star) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        for (index in 1..5) {
            Icon(
                painterResource(if (index <= rating.roundToInt()) R.drawable.ic_star else R.drawable.ic_star_border),
                null,
                Modifier.size(size),
                tint = color
            )
            if (index < 5) Spacer(Modifier.width(2.dp))
        }
    }
}

/** خمس نجوم بتتضغط لاختيار التقييم في شاشة إضافة تقييم. */
@Composable
fun StarInput(rating: Int, onChange: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        for (index in 1..5) {
            Icon(
                painterResource(if (index <= rating) R.drawable.ic_star else R.drawable.ic_star_border),
                null,
                Modifier
                    .size(32.dp)
                    .clickable { onChange(index) },
                tint = if (index <= rating) Star else Border
            )
            Spacer(Modifier.width(6.dp))
        }
    }
}

// ---------------- الصور والأفاتار ----------------

/**
 * صورة المكان. لو المرجع اسم صورة موجودة في المشروع (cover_1) بنعرضها،
 * ولو المستخدم اختار صورة من الجهاز (content://) بنقراها من الجهاز.
 */
@Composable
fun CoverImage(
    ref: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val context = LocalContext.current
    val painter: Painter = if (ref.startsWith("content://") || ref.startsWith("file://")) {
        val bitmap = remember(ref) {
            try {
                context.contentResolver.openInputStream(Uri.parse(ref))?.use {
                    BitmapFactory.decodeStream(it)?.asImageBitmap()
                }
            } catch (error: Exception) {
                null
            }
        }
        if (bitmap != null) androidx.compose.ui.graphics.painter.BitmapPainter(bitmap)
        else painterResource(R.drawable.cover_default)
    } else {
        val resId = remember(ref) {
            context.resources.getIdentifier(ref, "drawable", context.packageName)
        }
        painterResource(if (resId != 0) resId else R.drawable.cover_default)
    }

    Image(painter = painter, contentDescription = null, modifier = modifier, contentScale = contentScale)
}

/** دايرة بحرف/حرفين من الاسم، بلون ثابت لكل اسم. */
@Composable
fun InitialsAvatar(name: String, size: Dp = 40.dp, fontSize: Int = 14, color: Color? = null) {
    Box(
        modifier = Modifier.size(size).background(color ?: avatarColorFor(name), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            initialsOf(name),
            fontSize = fontSize.sp,
            fontWeight = FontWeight.SemiBold,
            color = White,
            maxLines = 1
        )
    }
}

private val AVATAR_COLORS = listOf(
    Color(0xFFE86A17),
    Color(0xFF0F9D8F),
    Color(0xFF22C55E),
    Color(0xFFDB2777),
    Color(0xFF7C3AED),
    Color(0xFFB45309)
)

/** نفس الاسم بيطلع بنفس اللون دايمًا. */
fun avatarColorFor(name: String): Color {
    if (name.isBlank()) return AVATAR_COLORS[0]
    var hash = 0
    for (character in name) hash = hash * 31 + character.code
    return AVATAR_COLORS[Math.abs(hash) % AVATAR_COLORS.size]
}

/** أول حرف من أول كلمتين: "محمد عبد الله" -> "م ع". */
fun initialsOf(name: String): String {
    val parts = name.trim().split(" ").filter { it.isNotBlank() }
    if (parts.isEmpty()) return "؟"
    return if (parts.size == 1) parts[0].take(1) else parts[0].take(1) + " " + parts[1].take(1)
}

/** سطر "مفيش حاجة هنا" اللي بيظهر في القوايم الفاضية. */
@Composable
fun EmptyText(text: String, modifier: Modifier = Modifier) {
    Text(
        text,
        modifier = modifier.fillMaxWidth().padding(vertical = 24.dp),
        fontSize = 13.sp,
        color = Muted,
        textAlign = TextAlign.Center
    )
}
