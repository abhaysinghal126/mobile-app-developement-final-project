package com.example.myapplication

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

data class QuoteUiState(
    val loading: Boolean = false,
    val quote: Quote? = null,
    val error: Boolean = false
)

class QuoteViewModel : ViewModel() {

    var uiState by mutableStateOf(QuoteUiState())
        private set

    init {
        loadQuote()
    }

    fun loadQuote() {

        uiState = uiState.copy(
            loading = true,
            error = false
        )

        viewModelScope.launch {

            try {

                val result = QuoteService.api.getRandomQuote()

                uiState = QuoteUiState(
                    loading = false,
                    quote = result[0]
                )

            } catch (e: Exception) {

                e.printStackTrace()

                uiState = QuoteUiState(
                    loading = false,
                    error = true
                )
            }
        }
    }
}