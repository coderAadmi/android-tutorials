package com.callmeprady.androidtutorials.mvi.ui

import com.callmeprady.androidtutorials.mvi.domain.TodoModel

sealed class TodoScreenState {
    object Nothing : TodoScreenState()
    object Loading : TodoScreenState()
    data class Error(val msg : String) : TodoScreenState()
    data class Success(val todos : List<TodoModel>) : TodoScreenState()
}


sealed interface TodoScreenIntent{
    data object LoadTodos : TodoScreenIntent
    data object Refresh : TodoScreenIntent
}