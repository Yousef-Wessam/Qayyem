package com.qayyem.app.ui.screens

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.platform.LocalContext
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
import com.qayyem.app.ui.components.CoverImage
import com.qayyem.app.ui.components.FieldLabel
import com.qayyem.app.ui.components.PrimaryButton
import com.qayyem.app.ui.components.QayyemTextField
import com.qayyem.app.ui.components.SecondaryButton
import com.qayyem.app.ui.components.SelectableTagChip
import com.qayyem.app.ui.theme.Background
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.White

/**
 * شاشة إضافة مكان جديد: النوع، الاسم، المدينة، العنوان، لينك الخرائط، الوسوم، والصورة.
 * لما تحفظ، المكان بيتضاف في الذاكرة وبيظهر على طول في الرئيسية والتريند والبحث.
 */
@Composable
fun AddPlaceScreen(state: QayyemState, onBack: () -> Unit) {
    val context = LocalContext.current

    var type by remember { mutableStateOf(Place.TYPE_RESTAURANT) }
    var city by remember { mutableStateOf(state.city) }
    var name by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var maps by remember { mutableStateOf("") }
    var tags by remember { mutableStateOf(emptySet<String>()) }
    var cover by remember { mutableStateOf("cover_1") }
    var showCitySheet by remember { mutableStateOf(false) }

    // اختيار صورة من صور الجهاز
    val pickImage = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            cover = uri.toString()
            Toast.makeText(context, R.string.image_picked, Toast.LENGTH_SHORT).show()
        }
    }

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
                stringResource(R.string.add_place_title),
                fontSize = 19.sp,
                fontWeight = FontWeight.SemiBold,
                color = Ink
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(start = Dims.Gutter, end = Dims.Gutter, top = 6.dp, bottom = 52.dp)
        ) {
            // ---------- النوع ----------
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TypeOption(
                    text = stringResource(R.string.type_restaurant),
                    iconRes = R.drawable.ic_cutlery,
                    selected = type == Place.TYPE_RESTAURANT,
                    modifier = Modifier.weight(1f),
                    onClick = { type = Place.TYPE_RESTAURANT }
                )
                TypeOption(
                    text = stringResource(R.string.type_cafe),
                    iconRes = R.drawable.ic_cup,
                    selected = type == Place.TYPE_CAFE,
                    modifier = Modifier.weight(1f),
                    onClick = { type = Place.TYPE_CAFE }
                )
            }

            // ---------- اسم المكان ----------
            Spacer(Modifier.height(16.dp))
            FieldLabel(stringResource(R.string.add_place_name))
            Spacer(Modifier.height(6.dp))
            QayyemTextField(
                value = name,
                onValueChange = { name = it },
                hint = stringResource(R.string.add_place_name),
                modifier = Modifier.fillMaxWidth(),
                height = 54.dp,
                fontSize = 14
            )

            // ---------- المدينة ----------
            Spacer(Modifier.height(14.dp))
            FieldLabel(stringResource(R.string.add_place_city))
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clip(RoundedCornerShape(Dims.ButtonRadius))
                    .background(White)
                    .border(1.dp, Border, RoundedCornerShape(Dims.ButtonRadius))
                    .clickable { showCitySheet = true }
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(painterResource(R.drawable.ic_location), null, Modifier.size(16.dp), tint = Muted)
                Spacer(Modifier.width(8.dp))
                Text(city, modifier = Modifier.weight(1f), fontSize = 14.sp, color = Ink)
                Icon(painterResource(R.drawable.ic_chevron), null, Modifier.size(18.dp), tint = Muted)
            }

            // ---------- العنوان ----------
            Spacer(Modifier.height(14.dp))
            FieldLabel(stringResource(R.string.add_place_address))
            Spacer(Modifier.height(6.dp))
            QayyemTextField(
                value = address,
                onValueChange = { address = it },
                hint = stringResource(R.string.address_hint),
                modifier = Modifier.fillMaxWidth(),
                height = 54.dp,
                fontSize = 14
            )

            // ---------- لينك الخرائط ----------
            Spacer(Modifier.height(14.dp))
            FieldLabel(stringResource(R.string.add_place_maps))
            Spacer(Modifier.height(6.dp))
            QayyemTextField(
                value = maps,
                onValueChange = { maps = it },
                hint = stringResource(R.string.maps_hint),
                modifier = Modifier.fillMaxWidth(),
                height = 54.dp,
                fontSize = 14,
                keyboardType = KeyboardType.Uri
            )

            // ---------- الوسوم ----------
            Spacer(Modifier.height(14.dp))
            FieldLabel(stringResource(R.string.add_place_tags))
            Spacer(Modifier.height(8.dp))
            AppConstants.TAGS.chunked(2).forEach { pair ->
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    pair.forEach { tag ->
                        SelectableTagChip(
                            text = tag,
                            selected = tags.contains(tag),
                            modifier = Modifier.weight(1f),
                            onClick = { tags = if (tags.contains(tag)) tags - tag else tags + tag }
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
            }

            // ---------- الصورة ----------
            Spacer(Modifier.height(10.dp))
            FieldLabel(stringResource(R.string.add_place_cover))
            Spacer(Modifier.height(8.dp))
            CoverImage(
                ref = cover,
                modifier = Modifier.fillMaxWidth().height(170.dp).clip(RoundedCornerShape(16.dp))
            )

            // صور جاهزة في المشروع، والمختارة عليها إطار برتقالي
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (index in 1..8) {
                    val ref = "cover_$index"
                    val selected = cover == ref
                    Box(
                        modifier = Modifier
                            .size(62.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .border(if (selected) 2.dp else 0.dp, if (selected) Orange else Border, RoundedCornerShape(12.dp))
                            .clickable { cover = ref }
                    ) {
                        CoverImage(ref = ref, modifier = Modifier.fillMaxSize())
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            SecondaryButton(
                text = stringResource(R.string.add_place_choose_image),
                modifier = Modifier.fillMaxWidth(),
                height = 50.dp,
                fontSize = 14,
                iconRes = R.drawable.ic_camera,
                onClick = { pickImage.launch(arrayOf("image/*")) }
            )

            // ---------- الحفظ ----------
            Spacer(Modifier.height(20.dp))
            PrimaryButton(
                text = stringResource(R.string.add_place_save),
                modifier = Modifier.fillMaxWidth(),
                height = 54.dp,
                onClick = {
                    when {
                        name.isBlank() ->
                            Toast.makeText(context, R.string.add_place_error_name, Toast.LENGTH_SHORT).show()
                        address.isBlank() ->
                            Toast.makeText(context, R.string.add_place_error_address, Toast.LENGTH_SHORT).show()
                        else -> {
                            state.addPlace(
                                name = name,
                                type = type,
                                city = city,
                                address = address,
                                mapsUrl = maps,
                                tags = tags.toList(),
                                cover = cover
                            )
                            Toast.makeText(context, R.string.add_place_saved, Toast.LENGTH_SHORT).show()
                            onBack()
                        }
                    }
                }
            )
        }
    }

    if (showCitySheet) {
        CitySheet(
            selected = city,
            onSelect = {
                city = it
                showCitySheet = false
            },
            onDismiss = { showCitySheet = false }
        )
    }
}

/** اختيار النوع (مطعم / كافيه). */
@Composable
private fun TypeOption(
    text: String,
    iconRes: Int,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    Row(
        modifier = modifier
            .height(54.dp)
            .clip(shape)
            .background(White)
            .border(if (selected) 1.5.dp else 1.dp, if (selected) Orange else Border, shape)
            .clickable { onClick() },
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painterResource(iconRes), null, Modifier.size(18.dp), tint = if (selected) Orange else Muted)
        Spacer(Modifier.width(6.dp))
        Text(
            text,
            fontSize = 14.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            color = if (selected) Orange else Muted
        )
    }
}
