package com.callmeprady.androidtutorials.flows

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.*
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.callmeprady.androidtutorials.ui.theme.AndroidTutorialsTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

class FlowActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val fc = flow<Int>{
            for(i in 1 until 40){
                emit(i)
                delay(500)
            }
        }
        setContent {
            AndroidTutorialsTheme{

                val flowVm by viewModels<FlowViewModel>()


                Scaffold(modifier = Modifier.fillMaxSize()) {innerPadding ->
//                    FlowsScreen(modifier = Modifier.fillMaxSize().padding(innerPadding), fc)

//                    FlowsScreen2(modifier = Modifier.fillMaxSize().padding(innerPadding),
//                        flowVm.timer.collectAsStateWithLifecycle()){
//                        flowVm.startTimer()
//                    }

                    FlowsScreen3(modifier = Modifier.fillMaxSize().padding(innerPadding),
                        flowVm.timer){
                        flowVm.startTimer()
                    }



                }

            }

        }
    }

}

@Composable
fun FlowsScreen3(
    modifier: Modifier = Modifier,
    fc: StateFlow<Int>,
    startTimer : () -> Unit
){

    var f1 by remember { mutableStateOf(0) }
    var f2 by remember { mutableStateOf(0) }

    val scope = rememberCoroutineScope()

    Column(modifier.fillMaxSize()) {

        Text("Flow 1   -> $f1")
        Button(onClick = {
            scope.launch {
                fc.collect {
                    f1 = it
                }
            }
        }) {
            Text("Collect for t1")
        }

        Spacer(Modifier.height(120.dp))

        Text("Flow 2 -> $f2")
        Button(onClick = {
            scope.launch {
                fc.collect {
                    f2 = it
                }
            }
        }) {
            Text("Collect for t2")
        }


        Spacer(Modifier.height(120.dp))


        Button(onClick = {
          startTimer()
        }) {
            Text("Start Timer")
        }



    }
}



@Composable
fun FlowsScreen2(
    modifier: Modifier = Modifier,
    counterState: State<Int>,
    startTimer : () -> Unit
){

    var f1 by remember { mutableStateOf(0) }
    var f2 by remember { mutableStateOf(0) }



    Column(modifier.fillMaxSize()) {

        Text("Flow 1   -> ${counterState.value}")
        Button(onClick = {
            startTimer()
        }) {
            Text("Collect for t1")
        }

        Spacer(Modifier.height(120.dp))

        Text("Flow 2 -> $f2")
        Button(onClick = {

        }) {
            Text("Collect for t2")
        }

    }
}

@Composable
fun FlowsScreen( modifier: Modifier = Modifier, fc: Flow<Int>){

    var f1 by remember { mutableStateOf(0) }
    var f2 by remember { mutableStateOf(0) }

    val scope = rememberCoroutineScope()

    Column(modifier.fillMaxSize()) {

        Text("Flow 1   -> $f1")
        Button(onClick = {
            scope.launch {
                fc.collect {
                    f1 = it
                }
            }
        }) {
            Text("Collect for t1")
        }

        Spacer(Modifier.height(120.dp))

        Text("Flow 2 -> $f2")
        Button(onClick = {
            scope.launch {
                fc.collect {
                    f2 = it
                }
            }
        }) {
            Text("Collect for t2")
        }

    }
}