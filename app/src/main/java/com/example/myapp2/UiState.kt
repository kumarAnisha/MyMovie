package com.example.myapp2

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val success:T) : UiState<T>()
    data class Error(val error:String) : UiState<Nothing>()
}