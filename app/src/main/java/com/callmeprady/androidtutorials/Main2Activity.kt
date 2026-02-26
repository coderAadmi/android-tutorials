package com.callmeprady.androidtutorials

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.callmeprady.androidtutorials.mvi.ui.TodoViewModel
import com.callmeprady.androidtutorials.mvi.ui.TodosScreen
import com.callmeprady.androidtutorials.ui.theme.AndroidTutorialsTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@SuppressLint("RestrictedApi")
class Main2Activity : ComponentActivity() {

    @SuppressLint("UnrememberedMutableState")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AndroidTutorialsTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.White,
                    floatingActionButton = {
                        IconButton(onClick = {

                        }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_launcher_foreground),
                                "")
                        }
                    }
                ) { innerPadding ->
                    val vm by viewModels<TodoViewModel>()
                    TodosScreen(
                        modifier = Modifier.padding(innerPadding),
                        vm
                    )

//                    var count = remember {  mutableStateOf(100) }
//                    Text(text = count.value.toString())
//                    val vm by viewModels<CountViewmodel>()
//                    LearnScreen(
//                        modifier = Modifier.padding(innerPadding),
//                        vm.count.collectAsStateWithLifecycle(),
//                        {
////                            count.value -= 1
//                        }, cvm =   vm
//                    )
                }
            }
        }
    }
}

/**
 * interoperability between xml & compose -> composeView tag in xml & AndroidView in compose
 */

@Composable
fun LearnScreen(
    modifier: Modifier = Modifier,
    count: State<CountModel>,
    onInc: () -> Unit,
    cvm: CountViewmodel
) {
    // Row, Column, Box , ConstraintLayout
    // composition -> recomposes -> decomposes

    //Side Effects -> are used to execute things out of scope of a composable

    var isTimerRunning by rememberSaveable { mutableStateOf(false) }

    /**
     * Side Effects : LaunchedEffect, rememberCoroutineScope, SideEffect, derivedStateOf
     */
    LaunchedEffect(isTimerRunning) {
        Log.d("CNT_X", "triggered $isTimerRunning")
    }

    val scope = rememberCoroutineScope()


    // derivedStateOf
    val countType = remember {
        derivedStateOf {
            when {
                count.value.counter > 80 -> "Grade A"
                count.value.counter > 60 -> "Grade B"
                count.value.counter > 40 -> "Grade C"
                count.value.counter > 20 -> "Grade D"
                else -> "Zero"
            }
        }
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

//        var counter by rememberSaveable { mutableStateOf(0) } // size limit -> 1 MB
        /**
         * state management : remember , rememberSaveable, mutableStateOf,  collect Stateflows
         */

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .height(200.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {

            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {

                SideEffect {
                    Log.d("CNT_R", count.value.counter.toString())
                }
                Text(text = count.value.toString())

            }
        }

        Spacer(Modifier.height(20.dp))

        Text(text = countType.value)

        Spacer(Modifier.height(40.dp))

        Button(
            onClick = {
                isTimerRunning = !isTimerRunning

//                scope.launch {
//                        while (count.value > 0) {
//                            onInc()
//                            delay(1000)
//                        }
//                }

                cvm.startTimer()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            ) {
            Text(text = if (isTimerRunning) "Stop timer" else "Start Timer")
        }
    }
}

