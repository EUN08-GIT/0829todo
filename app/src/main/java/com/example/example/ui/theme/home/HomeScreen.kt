package com.example.example.ui.theme.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.example.viewmodel.UserViewModel

//홈 화면
@Composable
fun HomeScreen(
    navController: NavController,
    userViewModel: UserViewModel
    ) {
    val userId = userViewModel.userId.value

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("홈 화면")
        Button(onClick={navController.navigate("detail")}){
            Text("상세 화면")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {navController.navigate("counterApp")}){
            Text("증가 화면")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {navController.navigate("todoList")}){
            Text("할 일 목록")
        }

    }
}


//@Preview(showBackground = true)
//@Composable
//fun HomeScreenPreview() {
//    HomeScreen(
//        navController = rememberNavController()  // 더미 NavController
//    )
//}
