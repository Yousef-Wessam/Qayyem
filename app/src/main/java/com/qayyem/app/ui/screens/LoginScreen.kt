package com.qayyem.app.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.qayyem.app.ui.components.FieldLabel
import com.qayyem.app.ui.components.LogoMark
import com.qayyem.app.ui.components.PrimaryButton
import com.qayyem.app.ui.components.QayyemTextField
import com.qayyem.app.ui.components.SecondaryButton
import com.qayyem.app.ui.theme.Background
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange

/**
 * شاشة تسجيل الدخول وإنشاء الحساب.
 * نفس الشاشة بتعمل الاتنين: زرار التبديل تحت بيغيّر الوضع ويظهر خانة الاسم والتأكيد.
 */
@Composable
fun LoginScreen(state: QayyemState, onLoggedIn: () -> Unit) {
    val context = LocalContext.current
    var isSignUp by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var rememberMe by remember { mutableStateOf(false) }
    val demoName = stringResource(R.string.demo_user_name)

    // نتيجة أي محاولة دخول أو إنشاء حساب: إما نفتح الرئيسية، أو نورّي رسالة الخطأ.
    fun handle(result: AuthResult) {
        if (result == AuthResult.SUCCESS) {
            onLoggedIn()
        } else {
            Toast.makeText(context, messageFor(result), Toast.LENGTH_SHORT).show()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(start = Dims.Gutter, end = Dims.Gutter, top = 24.dp, bottom = 24.dp)
    ) {
        // اللوجو واسم التطبيق فوق
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text(stringResource(R.string.app_name), fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Ink)
                Text(stringResource(R.string.brand_tagline), fontSize = 11.sp, color = Muted)
            }
            Spacer(Modifier.width(8.dp))
            LogoMark(size = 34.dp)
        }

        Spacer(Modifier.height(34.dp))
        Text(
            stringResource(if (isSignUp) R.string.auth_welcome_signup else R.string.auth_welcome_login),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Ink
        )
        Spacer(Modifier.height(2.dp))
        Text(stringResource(R.string.auth_subtitle), fontSize = 12.sp, color = Muted)

        if (isSignUp) {
            Spacer(Modifier.height(18.dp))
            FieldLabel(stringResource(R.string.hint_name))
            Spacer(Modifier.height(6.dp))
            QayyemTextField(
                value = name,
                onValueChange = { name = it },
                hint = stringResource(R.string.hint_name),
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(Modifier.height(12.dp))
        FieldLabel(stringResource(R.string.hint_email))
        Spacer(Modifier.height(6.dp))
        QayyemTextField(
            value = email,
            onValueChange = { email = it },
            hint = stringResource(R.string.hint_email_example),
            modifier = Modifier.fillMaxWidth(),
            keyboardType = KeyboardType.Email
        )

        Spacer(Modifier.height(12.dp))
        FieldLabel(stringResource(R.string.hint_password))
        Spacer(Modifier.height(6.dp))
        QayyemTextField(
            value = password,
            onValueChange = { password = it },
            hint = stringResource(R.string.hint_password),
            modifier = Modifier.fillMaxWidth(),
            keyboardType = KeyboardType.Password,
            isPassword = !showPassword,
            trailing = {
                Icon(
                    painterResource(R.drawable.ic_eye),
                    contentDescription = null,
                    modifier = Modifier
                        .size(20.dp)
                        .clickable { showPassword = !showPassword },
                    tint = Muted
                )
            }
        )

        if (isSignUp) {
            Spacer(Modifier.height(10.dp))
            QayyemTextField(
                value = confirm,
                onValueChange = { confirm = it },
                hint = stringResource(R.string.hint_confirm_password),
                modifier = Modifier.fillMaxWidth(),
                keyboardType = KeyboardType.Password,
                isPassword = true
            )
        }

        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = rememberMe,
                onCheckedChange = { rememberMe = it },
                modifier = Modifier.size(20.dp),
                colors = CheckboxDefaults.colors(checkedColor = Orange, uncheckedColor = Muted)
            )
            Spacer(Modifier.width(6.dp))
            Text(stringResource(R.string.remember_me), fontSize = 12.sp, color = Ink)
            Spacer(Modifier.weight(1f))
            Text(
                stringResource(R.string.forgot_password),
                modifier = Modifier.clickable {
                    Toast.makeText(context, R.string.forgot_password_demo, Toast.LENGTH_SHORT).show()
                },
                fontSize = 12.sp,
                color = Orange
            )
        }

        Spacer(Modifier.height(12.dp))
        PrimaryButton(
            text = stringResource(if (isSignUp) R.string.btn_signup else R.string.btn_login),
            modifier = Modifier.fillMaxWidth(),
            iconRes = R.drawable.ic_arrow_white,
            onClick = {
                if (isSignUp) {
                    handle(state.signUp(name, email, password, confirm))
                } else {
                    handle(state.login(email, password))
                }
            }
        )

        // التبديل بين الدخول وإنشاء الحساب
        Spacer(Modifier.height(14.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Text(
                stringResource(if (isSignUp) R.string.have_account else R.string.no_account_yet),
                fontSize = 12.sp,
                color = Muted
            )
            Spacer(Modifier.width(4.dp))
            Text(
                stringResource(if (isSignUp) R.string.switch_to_login else R.string.switch_to_signup),
                modifier = Modifier.clickable { isSignUp = !isSignUp },
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Orange
            )
        }

        // الفاصل "أو"
        Spacer(Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.weight(1f).height(1.dp).background(Border))
            Text(
                stringResource(R.string.or_divider),
                modifier = Modifier.padding(horizontal = 10.dp),
                fontSize = 12.sp,
                color = Muted
            )
            Box(Modifier.weight(1f).height(1.dp).background(Border))
        }

        // الدخول السريع من غير حساب
        Spacer(Modifier.height(14.dp))
        SecondaryButton(
            text = stringResource(R.string.demo_entry),
            modifier = Modifier.fillMaxWidth(),
            fontSize = 13,
            iconRes = R.drawable.ic_bolt,
            onClick = {
                state.demoLogin(demoName)
                onLoggedIn()
            }
        )

        Spacer(Modifier.height(14.dp))
        Text(
            stringResource(R.string.demo_footnote),
            modifier = Modifier.fillMaxWidth(),
            fontSize = 11.sp,
            color = Muted,
            textAlign = TextAlign.Center
        )
    }
}

/** رسالة كل نتيجة من نتايج الحساب. */
private fun messageFor(result: AuthResult): Int = when (result) {
    AuthResult.EMPTY_FIELDS -> R.string.auth_error_fields
    AuthResult.INVALID_EMAIL -> R.string.auth_error_email
    AuthResult.EMAIL_EXISTS -> R.string.auth_error_exists
    AuthResult.INVALID_CREDENTIALS -> R.string.auth_error_credentials
    AuthResult.SHORT_PASSWORD -> R.string.auth_error_short_password
    AuthResult.MISMATCH -> R.string.auth_error_password_mismatch
    AuthResult.DEMO_ACCOUNT -> R.string.password_demo_error
    AuthResult.SUCCESS -> R.string.auth_welcome_login
}
