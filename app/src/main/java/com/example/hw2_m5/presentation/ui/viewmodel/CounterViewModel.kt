package com.example.hw2_m5.presentation.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.hw2_m5.domain.model.Counter
import com.example.hw2_m5.domain.usecase.DecrementUseCase
import com.example.hw2_m5.domain.usecase.GetCountUseCase
import com.example.hw2_m5.domain.usecase.IncrementUseCase
import com.example.hw2_m5.domain.usecase.ResetUseCase

class CounterViewModel(
    private val incrementUseCase: IncrementUseCase,
    private val decrementUseCase: DecrementUseCase,
    private val resetUseCase: ResetUseCase,
    private val getCountUseCase: GetCountUseCase,
): ViewModel() {
    private val _counterData = MutableLiveData<Counter>()
    val counterData: LiveData<Counter> = _counterData



    fun increment() {
        incrementUseCase.increment()
    }

    fun decrement() {
        decrementUseCase.decrement()
    }

    fun reset() {
        resetUseCase.reset()
    }

    fun getCount() {
        val data = getCountUseCase.getCount()
        _counterData.value = data
    }
}