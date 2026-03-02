package com.callmeprady.androidtutorials.flows

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FlowViewModel : ViewModel() {

    /**
     * hot flows -> retain latest information
     * -> do not start from scratch on every new collector
     * -> StateFlow & SharedFlow
     */

    val _timer = MutableStateFlow<Int>(0)
    val timer  = _timer.asStateFlow()

    private var counter = 0

    private var isRunning : Boolean = false

    fun startTimer(){
        isRunning = true
        viewModelScope.launch(Dispatchers.IO) {
            while (isRunning){
                counter++
                delay(1000)
                //.update makes it thread safe ->.value = counter -> not thread safe
                _timer.update {
                    counter
                }
            }
        }
    }
}