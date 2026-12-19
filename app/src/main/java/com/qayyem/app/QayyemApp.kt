package com.qayyem.app

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.qayyem.app.ui.screens.AboutScreen
import com.qayyem.app.ui.screens.AddPlaceScreen
import com.qayyem.app.ui.screens.HomeScreen
import com.qayyem.app.ui.screens.LoginScreen
import com.qayyem.app.ui.screens.NotificationsScreen
import com.qayyem.app.ui.screens.PlaceDetailsScreen
import com.qayyem.app.ui.screens.ProfileScreen
import com.qayyem.app.ui.screens.RewardsScreen
import com.qayyem.app.ui.screens.SearchScreen
import com.qayyem.app.ui.screens.TrendingScreen
import com.qayyem.app.ui.theme.Background
import com.qayyem.app.ui.theme.Border
import com.qayyem.app.ui.theme.Dims
import com.qayyem.app.ui.theme.Ink
import com.qayyem.app.ui.theme.Muted
import com.qayyem.app.ui.theme.Orange
import com.qayyem.app.ui.theme.White

/** أسماء الشاشات اللي بيتنقل بينها التطبيق. */
object Routes {
    const val LOGIN = "login"
    const val HOME = "home"
    const val TRENDING = "trending"
    const val SEARCH = "search"
    const val PROFILE = "profile"
    const val ADD_PLACE = "addPlace"
    const val NOTIFICATIONS = "notifications"
    const val REWARDS = "rewards"
    const val ABOUT = "about"
    const val DETAILS = "details/{placeId}"

    fun details(placeId: Long) = "details/$placeId"
}

/** الشاشات اللي بيظهر فيها شريط التنقل السفلي وزرار الإضافة. */
private val TABS = listOf(Routes.HOME, Routes.TRENDING, Routes.SEARCH, Routes.PROFILE)

/**
 * جسم التطبيق: بيعمل [QayyemState] مرة واحدة، وبيوصّلها لكل الشاشات،
 * وبيتنقل بينهم بـ Navigation Compose.
 */
@Composable
fun QayyemApp() {
    val state = remember { QayyemState() }
    val nav = rememberNavController()

    val backStackEntry by nav.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBars = currentRoute != null && TABS.contains(currentRoute)

    Column(modifier = Modifier.fillMaxSize().background(Background)) {
        NavHost(
            navController = nav,
            startDestination = Routes.LOGIN,
            modifier = Modifier.weight(1f)
        ) {
            composable(Routes.LOGIN) {
                LoginScreen(state = state, onLoggedIn = {
                    nav.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                })
            }

            composable(Routes.HOME) {
                HomeScreen(
                    state = state,
                    onPlaceClick = { nav.navigate(Routes.details(it)) },
                    onSearch = { nav.goToTab(Routes.SEARCH) },
                    onTrending = { nav.goToTab(Routes.TRENDING) },
                    onNotifications = { nav.navigate(Routes.NOTIFICATIONS) },
                    onProfile = { nav.goToTab(Routes.PROFILE) },
                    onLogin = { nav.navigate(Routes.LOGIN) }
                )
            }

            composable(Routes.TRENDING) {
                TrendingScreen(
                    state = state,
                    onPlaceClick = { nav.navigate(Routes.details(it)) },
                    onNotifications = { nav.navigate(Routes.NOTIFICATIONS) },
                    onProfile = { nav.goToTab(Routes.PROFILE) },
                    onLogin = { nav.navigate(Routes.LOGIN) }
                )
            }

            composable(Routes.SEARCH) {
                SearchScreen(
                    state = state,
                    onPlaceClick = { nav.navigate(Routes.details(it)) },
                    onNotifications = { nav.navigate(Routes.NOTIFICATIONS) },
                    onProfile = { nav.goToTab(Routes.PROFILE) },
                    onLogin = { nav.navigate(Routes.LOGIN) }
                )
            }

            composable(Routes.PROFILE) {
                ProfileScreen(
                    state = state,
                    onPlaceClick = { nav.navigate(Routes.details(it)) },
                    onRewards = { nav.navigate(Routes.REWARDS) },
                    onAbout = { nav.navigate(Routes.ABOUT) },
                    onSearch = { nav.goToTab(Routes.SEARCH) },
                    onNotifications = { nav.navigate(Routes.NOTIFICATIONS) },
                    onLogin = { nav.navigate(Routes.LOGIN) },
                    onLoggedOut = {
                        nav.navigate(Routes.LOGIN) {
                            popUpTo(Routes.HOME) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.ADD_PLACE) {
                AddPlaceScreen(state = state, onBack = { nav.popBackStack() })
            }

            composable(Routes.NOTIFICATIONS) {
                NotificationsScreen(
                    state = state,
                    onNotifications = {},
                    onProfile = { nav.goToTab(Routes.PROFILE) },
                    onLogin = { nav.navigate(Routes.LOGIN) }
                )
            }

            composable(Routes.REWARDS) {
                RewardsScreen(
                    state = state,
                    onNotifications = { nav.navigate(Routes.NOTIFICATIONS) },
                    onProfile = { nav.goToTab(Routes.PROFILE) },
                    onLogin = { nav.navigate(Routes.LOGIN) }
                )
            }

            composable(Routes.ABOUT) {
                AboutScreen(onBack = { nav.popBackStack() })
            }

            composable(
                route = Routes.DETAILS,
                arguments = listOf(navArgument("placeId") { type = NavType.LongType })
            ) { entry ->
                PlaceDetailsScreen(
                    state = state,
                    placeId = entry.arguments?.getLong("placeId") ?: 0L,
                    onBack = { nav.popBackStack() }
                )
            }
        }

        if (showBars && currentRoute != null) {
            QayyemBottomBar(
                currentRoute = currentRoute,
                onTab = { nav.goToTab(it) },
                onAddPlace = { nav.navigate(Routes.ADD_PLACE) }
            )
        }
    }
}

/** التنقل بين الشاشات الأربعة الكبيرة من الشريط السفلي. */
private fun NavHostController.goToTab(route: String) {
    navigate(route) {
        popUpTo(Routes.HOME) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

/**
 * الشريط السفلي: أربع شاشات + مكان فاضي في النص بيطلع فوقه زرار الإضافة البرتقالي.
 */
@Composable
internal fun QayyemBottomBar(currentRoute: String, onTab: (String) -> Unit, onAddPlace: () -> Unit) {
    Box(modifier = Modifier.fillMaxWidth().height(Dims.BottomBar)) {
        Column(modifier = Modifier.fillMaxSize().background(White)) {
            Box(Modifier.fillMaxWidth().height(1.dp).background(Border))
            Row(modifier = Modifier.fillMaxWidth().weight(1f)) {
                BottomBarItem(R.drawable.ic_nav_home, R.string.nav_home, currentRoute == Routes.HOME, Modifier.weight(1f)) {
                    onTab(Routes.HOME)
                }
                BottomBarItem(R.drawable.ic_nav_trending, R.string.nav_trending, currentRoute == Routes.TRENDING, Modifier.weight(1f)) {
                    onTab(Routes.TRENDING)
                }
                // مكان فاضي في النص لزرار الإضافة
                Spacer(Modifier.weight(1f).fillMaxHeight())
                BottomBarItem(R.drawable.ic_nav_search, R.string.nav_search, currentRoute == Routes.SEARCH, Modifier.weight(1f)) {
                    onTab(Routes.SEARCH)
                }
                BottomBarItem(R.drawable.ic_nav_profile, R.string.nav_profile, currentRoute == Routes.PROFILE, Modifier.weight(1f)) {
                    onTab(Routes.PROFILE)
                }
            }
        }

        // زرار الإضافة: دايرة برتقالية طالعة فوق الشريط
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-24).dp)
                .size(56.dp)
                .clip(CircleShape)
                .background(Orange)
                .clickable { onAddPlace() },
            contentAlignment = Alignment.Center
        ) {
            Icon(painterResource(R.drawable.ic_add), null, Modifier.size(26.dp), tint = White)
        }
    }
}

@Composable
private fun BottomBarItem(
    iconRes: Int,
    labelRes: Int,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxHeight().clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(10.dp))
        Icon(
            painterResource(iconRes),
            contentDescription = null,
            modifier = Modifier.size(22.dp),
            tint = if (selected) Orange else Muted
        )
        Spacer(Modifier.height(3.dp))
        Text(
            stringResource(labelRes),
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (selected) Orange else Ink
        )
    }
}
