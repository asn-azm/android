package com.example.androidbasics.c2_viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ScoreViewModel : ViewModel() {
    var score by mutableStateOf(0) // NOTE: remember is only used in Composables not in classes
        private set // we can access it outside the class with readonly permission

    fun increment() {
        score++
    }

    fun decrement() {
        score--
    }
}