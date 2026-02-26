package com.callmeprady.androidtutorials.adaptive

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun DetailScreen(modifier: Modifier = Modifier,
                 selectedItem : State<String?>) {

        Box(modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center) {

            Text( selectedItem.value?:"Please select an item")

    }

}