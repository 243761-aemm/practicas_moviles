package com.example.examenpractico2.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.examenpractico2.data.AppDatabase
import com.example.examenpractico2.data.User
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {
    private val userDao = AppDatabase.getDatabase(application).userDao()

    val allUsers: StateFlow<List<User>> = userDao.getAllUsers().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addUser(name: String, email: String) {
        if (name.isNotBlank() && email.isNotBlank()) {
            viewModelScope.launch {
                userDao.insertUser(User(name = name, email = email))
            }
        }
    }
}
