package com.callmeprady.androidtutorials.adaptive

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Drawer(modifier: Modifier = Modifier,
           drawerItems : State<List<String>>,
           onItemSelected : (String) -> Unit ){
    LazyColumn(modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(16.dp)
    ) {

        items(drawerItems.value, key = {it}){
            Card(modifier = Modifier
                .fillMaxWidth()
                .clickable{
                    onItemSelected(it)
                }
            ) {
                Column(Modifier.fillMaxWidth().padding(20.dp)){
                    Text(it,
                        style = LocalTextStyle
                        .current
                        .copy(color = Color.Black, fontSize = 20.sp)
                    )
                }
            }
        }

    }
}