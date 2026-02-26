package com.callmeprady.androidtutorials.mvi.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.callmeprady.androidtutorials.mvi.data.TodoRepositoryImpl
import com.callmeprady.androidtutorials.mvi.domain.LoadTodosUseCase
import com.callmeprady.androidtutorials.mvi.domain.TodoResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TodoViewModel : ViewModel() {
    private  val loadTodos = LoadTodosUseCase(TodoRepositoryImpl())



    private val _todoScreenState = MutableStateFlow<TodoScreenState>(TodoScreenState.Nothing)
    val todoScreenState = _todoScreenState.asStateFlow()

    fun reducer(intent : TodoScreenIntent) {
        when(intent){
            TodoScreenIntent.LoadTodos -> {
                viewModelScope.launch(Dispatchers.IO) {
                    loadTodos().collect { response ->
                        when(response){
                            is TodoResponse.Error ->{
                                _todoScreenState.update {
                                    TodoScreenState.Error("NW Error")
                                }
                            }
                            TodoResponse.Loading -> {
                                _todoScreenState.update {
                                    TodoScreenState.Loading
                                }
                            }
                            is TodoResponse.Success -> {
                                _todoScreenState.update {
                                    TodoScreenState.Success(response.todos)
                                }
                            }
                        }
                    }
                }
            }
            TodoScreenIntent.Refresh -> {

            }
        }
    }

}