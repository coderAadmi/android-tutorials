package com.callmeprady.androidtutorials.adaptive

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_EXPANDED_LOWER_BOUND
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_MEDIUM_LOWER_BOUND
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

sealed interface ScreenSizeState{
    data object  EXPANDED: ScreenSizeState
    data object  MEDIUM: ScreenSizeState
    data object  COMPACT: ScreenSizeState
}

@Composable
fun CoursesScreen(
    modifier: Modifier = Modifier,
    sizeClass : WindowSizeClass = currentWindowAdaptiveInfo().windowSizeClass ){
    val windowSize =  when {
        sizeClass.isWidthAtLeastBreakpoint(WIDTH_DP_EXPANDED_LOWER_BOUND) -> {
            // return UI for EXPANDED width size class
            ScreenSizeState.EXPANDED
        }
        sizeClass.isWidthAtLeastBreakpoint(WIDTH_DP_MEDIUM_LOWER_BOUND) -> {
            // return UI for MEDIUM width size class
            ScreenSizeState.MEDIUM
        }
        else -> {
            // return UI for COMPACT width size class
            ScreenSizeState.COMPACT
        }
    }

    val dis = MutableStateFlow<List<String>>(listOf("Item 1",
        "Item 2", "Item 3",
        "Item 4", "Item 5", "Item 6", "Item 7", "Item 8"

    ) )

    val selectedItem = MutableStateFlow<String?>(null)

    when(windowSize){
        ScreenSizeState.COMPACT -> {
            //phone portrait
            Drawer(modifier.fillMaxSize(), dis.collectAsStateWithLifecycle() ) { si ->
                selectedItem.update {
                    si
                }
            }
        }
        ScreenSizeState.EXPANDED -> {
            Row( modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(16.dp )
            ) {

                Drawer(Modifier.width(200.dp).fillMaxHeight(),
                    dis.collectAsStateWithLifecycle() ) { si ->
                    selectedItem.update {
                        si
                    }
                }

                DetailScreen( Modifier.fillMaxSize(),
                    selectedItem.collectAsStateWithLifecycle() )
            }
        }
        ScreenSizeState.MEDIUM -> {
            Row( modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(16.dp )
                ) {

                Drawer(Modifier.width(120.dp).fillMaxHeight(),
                    dis.collectAsStateWithLifecycle() ) { si ->
                    selectedItem.update {
                        si
                    }
                }

                DetailScreen( Modifier.fillMaxSize(),
                    selectedItem.collectAsStateWithLifecycle() )
            }
        }
    }
}