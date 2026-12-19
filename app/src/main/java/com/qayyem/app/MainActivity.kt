package com.qayyem.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.qayyem.app.ui.theme.QayyemTheme

/**
 * النشاط الوحيد في التطبيق. مش فيه أي XML: بيعرض واجهة Compose كلها،
 * وبيثبّت اتجاه الواجهة من اليمين للشمال (RTL) عشان كل الشاشات تطلع عربي مظبوط.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QayyemTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    QayyemApp()
                }
            }
        }
    }
}
