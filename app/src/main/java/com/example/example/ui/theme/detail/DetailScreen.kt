package com.example.example.ui.theme.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.example.viewmodel.UserViewModel

//상세 페이지
@Composable
fun DetailScreen(
    navController: NavController,
    userViewModel: UserViewModel
    ){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ){
        Text("상세 화면")
        Button(onClick={navController.popBackStack()}) {
            Text("뒤로 가기")
        }
    }
}



//@Preview(showBackground = true)
//@Composable
//fun DetailScreenPreview() {
//    DetailScreen(
//        navController = rememberNavController()  // 더미 NavController
//    )
//}
