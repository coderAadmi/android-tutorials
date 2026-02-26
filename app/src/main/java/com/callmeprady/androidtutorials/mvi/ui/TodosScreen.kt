package com.callmeprady.androidtutorials.mvi.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun TodosScreen(modifier: Modifier = Modifier,
                todoViewModel: TodoViewModel){

    LaunchedEffect(Unit) {
        todoViewModel.reducer(TodoScreenIntent.LoadTodos)
    }

    val screenState = todoViewModel.todoScreenState.collectAsStateWithLifecycle()


    //same as recyclerview
    Column(Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
        ) {
    when(screenState.value) {
        is TodoScreenState.Error -> {
            Text("error loading todos : ${(screenState.value as TodoScreenState.Error).msg}")
        }

        TodoScreenState.Loading -> {
            Text("Loading Todos ....")
        }

        TodoScreenState.Nothing -> {

        }

        is TodoScreenState.Success -> {
            val todos = (screenState.value as TodoScreenState.Success).todos
            LazyColumn(
                modifier = modifier.fillMaxSize(),
                contentPadding = PaddingValues(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(todos) {
                    // item view
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.fillMaxWidth().padding(12.dp)) {
                            Text("title : ${it.title}")
                        }
                    }
                }
            }
        }
    }
    }


}