package com.example.example.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel


data class TodoItem(
    val id: Int,
    val title: String
)


class TodoListViewModel : ViewModel() {
    // 할 일 목록 상태
    private val _todoList = mutableStateListOf<TodoItem>()
    val todoList: SnapshotStateList<TodoItem> = _todoList

    private var nextId = 0

    // 할 일 추가
    fun addTodo(title: String) {
        if (title.isNotBlank()) {
            _todoList.add(TodoItem(id = nextId++, title = title))
        }
    }

    // 할 일 삭제
    fun removeTodo(id: Int) {
        _todoList.removeAll { it.id == id }
    }
}