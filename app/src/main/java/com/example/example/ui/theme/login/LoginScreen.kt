package com.example.example.ui.theme.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.example.viewmodel.UserViewModel

@Composable
fun LoginScreen(
    navController: NavController,
    userViewModel: UserViewModel
){
    var id by remember { mutableStateOf("") }
    var pw by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("로그인하시오")
        TextField(
            value = id,
            onValueChange = { id = it },
            label = { Text("id") }
        )

        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = pw,
            onValueChange = { pw = it },
            label = { Text("Password") },
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            //로그인 처리
            userViewModel.login(id,pw)
            navController.navigate("home"){
                //로그인 후 뒤로가기 방지용
                popUpTo("login"){inclusive = true}
            }
        }){
            Text("로그인")
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun LoginScreenPreview() {
//    LoginScreen(
//        navController = rememberNavController()  // 더미 NavController
//    )
//}
