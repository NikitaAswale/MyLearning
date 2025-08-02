package com.example.mylearning

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LearnerViewModel : ViewModel(){

    val learnerRepository = Learnerrepository()

    private val _learner = MutableStateFlow<List<User>>(emptyList())
    val learner: StateFlow<List<User>> = _learner.asStateFlow()


    init {
        getData()
    }

    fun getData(){
        viewModelScope.launch {
            _learner.value = learnerRepository.getData()
        }
    }
}