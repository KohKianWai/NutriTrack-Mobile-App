package com.fit2081.assignment1kohkianwai34154965.data.network

sealed interface UiState {

    object Initial: UiState

    object Loading: UiState

    data class Success(val outputString: String): UiState

    data class Error(val errorMessage: String): UiState
}