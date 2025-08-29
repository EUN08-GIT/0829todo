import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.example.viewmodel.TodoListViewModel
import com.example.example.viewmodel.UserViewModel

@Composable
fun TodoListScreen(
    navController: NavController,
    userViewModel: UserViewModel,
    todoViewModel: TodoListViewModel = viewModel()
) {
    var input by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row {
            TextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("할 일 입력") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                todoViewModel.addTodo(input)
                input = ""
            }) {
                Text("추가")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(todoViewModel.todoList, key = { it.id }) { todo ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(todo.title)
                        Button(onClick = { todoViewModel.removeTodo(todo.id) }) {
                            Text("삭제")
                        }
                    }
                }
            }
        }
    }
}
