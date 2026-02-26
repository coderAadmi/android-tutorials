package com.callmeprady.androidtutorials.mvi.domain

import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    suspend fun loadTodos() : Flow<TodoResponse>
}