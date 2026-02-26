package com.callmeprady.androidtutorials.mvi.data

import com.callmeprady.androidtutorials.mvi.domain.TodoModel
import com.callmeprady.androidtutorials.mvi.domain.TodoRepository
import com.callmeprady.androidtutorials.mvi.domain.TodoResponse
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class TodoRepositoryImpl : TodoRepository {
    override suspend fun loadTodos() = flow {
        emit(TodoResponse.Loading)
        delay(5000)
        emit(TodoResponse.Success(listOf(
            TodoModel(1,1, "todo 1", true),
            TodoModel(1,2, "todo 2", true),
            TodoModel(1,3, "todo 3", true)
        )))
    }
}