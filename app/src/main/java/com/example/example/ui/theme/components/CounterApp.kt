package com.example.example.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun CounterApp(navController: NavController) {
    var count by remember { mutableStateOf(0) }
    Box(modifier = Modifier.fillMaxSize()) {
        // 가운데 카운터 UI
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text("Count: $count", fontSize = 24.sp)
            Button(onClick = { navController.popBackStack() }) {
                Text("뒤로가기")
            }
        }

        // 아래쪽 Row
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .align(Alignment.BottomCenter) // 👈 화면 아래 가운데
                .padding(16.dp)
        ) {

            Button(onClick = { count++ }) {
                Text("증가")
                }
            Spacer(modifier = Modifier.width(16.dp))

            Button(onClick = { count-- }) {
                Text("감소")
            }

        }
    }
}