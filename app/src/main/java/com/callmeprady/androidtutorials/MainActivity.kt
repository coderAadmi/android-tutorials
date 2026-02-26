package com.callmeprady.androidtutorials

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.callmeprady.androidtutorials.adaptive.CoursesScreen
import com.callmeprady.androidtutorials.core.nav.MainNavHost
import com.callmeprady.androidtutorials.ui.theme.AndroidTutorialsTheme
import kotlinx.coroutines.launch

val LocalSomething = compositionLocalOf { 5 }
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AndroidTutorialsTheme {

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black),
                            title = {
                                Text(
                                    "DashBoard",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            },
                        )
                    }) { innerPadding ->

                    CoursesScreen(modifier = Modifier.padding(innerPadding).fillMaxSize())
//                    var x by remember { mutableStateOf(5) }
//                    var sliderPosition by remember { mutableStateOf(0f) }
//                    var circleRadius by remember { mutableStateOf(60.dp.value) }



//                    CompositionLocalProvider(LocalSomething provides x) {
//                        val scope = rememberCoroutineScope()
//                        Column(Modifier.fillMaxSize().padding(innerPadding),
//                            verticalArrangement = Arrangement.Center,
//                            horizontalAlignment = Alignment.CenterHorizontally
//                        ) {
//                                Spacer(Modifier.height(20.dp))
//                                Something3(Modifier.fillMaxSize(0.4f), sliderPosition)
//
//                            Slider(
//                                modifier = Modifier.padding(horizontal = 20.dp).fillMaxWidth(),
//                                value = sliderPosition, onValueChangeFinished = {
//                                    circleRadius = sliderPosition
//                                },
//                                valueRange = 40.dp.value .. 160.dp.value,
//                                onValueChange = { nv ->
//                                  sliderPosition = nv
//                                }
//                            )
//                        }
//
//                    }


//                    MainNavHost(modifier = Modifier.padding(innerPadding))

                }
            }
        }
    }


}

@Composable
fun Something(modifier: Modifier = Modifier,
              radiusTarget : Float){
    val x = LocalSomething.current
    Log.d("CMP_LCL", x.toString())

    val transition = rememberInfiniteTransition("Circle")

    val radius = transition.animateFloat(initialValue = 8.dp.value,
        targetValue = radiusTarget,
        animationSpec = infiniteRepeatable(
            animation = tween(300),
            repeatMode = RepeatMode.Reverse
        )
    )

    Canvas(modifier = modifier) {
        drawCircle(
            color = Color.Blue,
            radius = radius.value,
        )
    }

}

@Composable
fun Something2(
    modifier: Modifier = Modifier,
    radiusTarget: Float
) {
    val radius = remember { androidx.compose.animation.core.Animatable(8f) }

    LaunchedEffect(radiusTarget) {
        while (true) {
            radius.animateTo(
                targetValue = radiusTarget,
                animationSpec = tween(300)
            )
            radius.animateTo(
                targetValue = 8f,
                animationSpec = tween(300)
            )
        }
    }

    Canvas(modifier = modifier) {
        drawCircle(
            color = Color.Blue,
            radius = radius.value
        )
    }
}

@Composable
fun Something3(
    modifier: Modifier = Modifier,
    radiusTarget: Float,
    minRadius: Float = 8f
) {
    val phase = remember { androidx.compose.animation.core.Animatable(0f) }

    // Runs once, forever. Not tied to radiusTarget.
    LaunchedEffect(Unit) {
        while (true) {
            phase.animateTo(1f, animationSpec = tween(300))
            phase.animateTo(0f, animationSpec = tween(300))
        }
    }

    // Slider updates only affect amplitude, not the loop
    val radius = minRadius + (radiusTarget - minRadius) * phase.value

    Canvas(modifier = modifier) {
        drawCircle(color = Color.Blue, radius = radius,
            style = Stroke(width = 2.dp.value)
        )
    }
}

