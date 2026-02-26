package com.callmeprady.androidtutorials.mvi.domain

import kotlinx.coroutines.flow.Flow

class LoadTodosUseCase constructor(private val todoRepository : TodoRepository) {
    suspend operator fun invoke() = todoRepository.loadTodos()
}