package com.example.example.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class UserViewModel : ViewModel(){
    //로그인 상태 저장
    private val _userId = mutableStateOf<String?>(null)
    val userId: State<String?> = _userId

    private val _password = mutableStateOf<String?>(null)
    val password: State<String?> = _password

    fun login(id:String,pw:String){
        _userId.value = id
        _password.value = pw

    }

    fun logout(){
        _userId.value = null
        _password.value = null
    }
}