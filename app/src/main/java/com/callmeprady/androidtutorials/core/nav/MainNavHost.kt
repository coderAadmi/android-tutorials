package com.callmeprady.androidtutorials.core.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.callmeprady.androidtutorials.core.ui.HomePage
import com.callmeprady.androidtutorials.recomposition.domain.CounterItem
import com.callmeprady.androidtutorials.recomposition.ui.RecomposeFix
import kotlinx.serialization.Serializable


sealed interface NavScreens : NavKey{
    @Serializable
    data object HomeScreen : NavScreens

    @Serializable
    data object RecomposeFixScreen : NavScreens

}

//Nav3
@Composable
fun MainNavHost(modifier: Modifier = Modifier){
    val backStack = rememberNavBackStack(NavScreens.HomeScreen)
    NavDisplay(
        backStack = backStack,
        onBack = {
            backStack.removeLastOrNull()
        },
        entryProvider = entryProvider {
            entry<NavScreens.HomeScreen> {
                HomePage(modifier = modifier){ key ->
                    backStack.add(key)
                }
            }
            entry<NavScreens.RecomposeFixScreen> {
                RecomposeFix(modifier = modifier, counters = listOf(
                    CounterItem(0,1),
                    CounterItem(0,1),
                    CounterItem(0,1),
                    CounterItem(0,1),
                            CounterItem(0,1),
                    CounterItem(0,1),
                            CounterItem(0,1),
                CounterItem(0,1),
                    CounterItem(0,1),
                    CounterItem(0,1)

                ))
            }
        },
    )
}