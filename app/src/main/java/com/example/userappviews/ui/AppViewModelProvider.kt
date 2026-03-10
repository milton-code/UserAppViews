package com.example.userappviews.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.userappviews.UserApplication
import com.example.userappviews.ui.homeScreen.HomeScreenViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            HomeScreenViewModel(
                userRepository = userApplication().container.userRepository
            )
        }
    }
}

fun CreationExtras.userApplication(): UserApplication {
    return (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as UserApplication)
}