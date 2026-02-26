package com.callmeprady.androidtutorials

import android.util.Log
import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


sealed class ScreenState{
    object Loading : ScreenState()
    object Error : ScreenState()
    data class Success(val title : String) : ScreenState()
}

@Stable
data class CountModel(
    val counter : Int
)



class CountViewmodel : ViewModel() {

     private val _count = MutableStateFlow(CountModel(100))
     val count get() = _count.asStateFlow()


    //mvvm -> setCount() -> ui will call setCount -> UI can mutate the state
    // MVI -> no setCount() -> ui will send an intent UpdateCount -> ui can not directly mutate state

    fun startTimer(){
        Log.d("CNT_Y", "started")
        viewModelScope.launch {
            while (_count.value.counter > 0 ){
                _count.update {
                    _count.value.copy(counter = _count.value.counter - 1)
                }
                delay(1000)
            }
        }
    }

}