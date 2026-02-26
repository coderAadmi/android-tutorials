package com.callmeprady.androidtutorials.core.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension

@Composable
fun IssueCard(modifier: Modifier = Modifier, title : String, onClick : () -> Unit){
    Card(
        onClick = {
            onClick()
        },
        modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.Green.copy(alpha = 0.7f, blue = 0.5f))
    ) {
        ConstraintLayout(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            val (titleRef, svgRef) = createRefs()
            Text(
                title,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.constrainAs(titleRef) {
                    top.linkTo(parent.top, margin = 0.dp)
                    bottom.linkTo(parent.bottom, margin = 0.dp)
                    start.linkTo(parent.start, margin = 0.dp)
                    end.linkTo(svgRef.start, margin = 12.dp)
                    width = Dimension.fillToConstraints
                })

//            Icon(
//                imageVector = Icons.Filled.Build, contentDescription = null,
//                modifier = Modifier.constrainAs(svgRef) {
//                    top.linkTo(parent.top, margin = 0.dp)
//                    end.linkTo(parent.end, margin = 0.dp)
//                    width = Dimension.fillToConstraints
//                }
//            )

        }
    }
}