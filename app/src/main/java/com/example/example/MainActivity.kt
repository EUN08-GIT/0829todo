package com.example.example

import TodoListScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.example.ui.theme.ExampleTheme
import com.example.example.ui.theme.components.CounterApp
import com.example.example.ui.theme.detail.DetailScreen
import com.example.example.ui.theme.home.HomeScreen
import com.example.example.ui.theme.login.LoginScreen
import com.example.example.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val userViewModel: UserViewModel = viewModel() // Activity 스코프에서 생성
            ExampleTheme {
                Scaffold { innerPadding -> // innerPadding 람다 매개변수 추가
                    // NavigationApp에 padding Modifier를 적용
                    NavigationApp(
                        userViewModel = userViewModel,
                        modifier = Modifier.padding(innerPadding) // Modifier 추가
                    )
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationApp(userViewModel: UserViewModel, modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    var selected by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("My App")  // 왼쪽 제목
                        Spacer(modifier = Modifier.weight(1f)) // 왼쪽과 오른쪽 공간 벌리기

                            Text("User: ${userViewModel.userId.value ?:"게스트"}") // 오른쪽 사용자 이름

                    }
                }
            )
        },
        bottomBar = {

                NavigationBar {
                    NavigationBarItem(
                        selected = selected == 0,
                        onClick = {navController.navigate("home")},
                        icon = {Text(text = "⏮️")},
                        label = {Text(text = "Home")}
                    )
                    NavigationBarItem(
                        selected = selected == 1,
                        onClick = {navController.navigate("detail")},
                        icon = {Text(text = "⏹️")},
                        label = {Text(text = "Profile")}
                    )
                    NavigationBarItem(
                        selected = selected == 2,
                        onClick = {navController.navigate("todoList")},
                        icon = {Text(text = "⏭️️")},
                        label = {Text(text = "ToDo")}
                    )

        }
    }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "login",
            modifier = modifier.padding(innerPadding)
        ) {
            composable("login") { LoginScreen(navController, userViewModel) }
            composable("home") { HomeScreen(navController, userViewModel) }
            composable("detail") { DetailScreen(navController, userViewModel) }
            composable("counterApp") { CounterApp(navController) }
            composable("todoList") { TodoListScreen(navController, userViewModel) }
        }
    }
}





@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}
