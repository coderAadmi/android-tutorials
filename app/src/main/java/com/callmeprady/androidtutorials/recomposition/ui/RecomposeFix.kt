package com.callmeprady.androidtutorials.recomposition.ui

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.callmeprady.androidtutorials.recomposition.domain.CounterItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun RecomposeFix(modifier: Modifier = Modifier, counters : List<CounterItem> = listOf(CounterItem(0,1))){
    ConstraintLayout(modifier = modifier
        .fillMaxSize()
        .background(color = Color.Black.copy(alpha = 0.4f))) {

        val ( listRef) = createRefs()


        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.constrainAs(listRef) {
                top.linkTo(parent.top, margin = 0.dp)
                start.linkTo(parent.start, margin = 0.dp)
                end.linkTo(parent.end, margin = 0.dp)
                bottom.linkTo(parent.bottom, margin = 0.dp)
                width = Dimension.fillToConstraints
                height = Dimension.fillToConstraints
            },
            contentPadding = PaddingValues(12.dp)
        ) {

            items(counters) {
                CounterItemCard(initial = it.count)
            }


        }
    }
}

/**
 * Task 1 -> fix the counter logic.
 * Task 2 -> fix onConfiguration change error.
 * Task 3 -> Check the recomposition count
 * Task 4 -> Reduce the recomposition count
 */

@Composable
fun CounterItemCard(modifier: Modifier = Modifier, initial : Int = 0){
    var counter : Int = initial
    val scope  = rememberCoroutineScope()
    SideEffect {
        scope.launch {
            Log.d("RCMP_X","Recomposed")
            delay(10)
        }
    }
    LifecycleEventEffect(Lifecycle.Event.ON_PAUSE) {

    }
    Card(modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)) {
        Row(modifier = modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween) {
            Text(counter.toString())
            Button(onClick = {
                counter += 1
            }) {
                Text("Plus")
            }
        }
    }
}