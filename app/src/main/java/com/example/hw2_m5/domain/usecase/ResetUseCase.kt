package com.example.hw2_m5.domain.usecase

import com.example.hw2_m5.domain.repository.CounterRepository

class ResetUseCase(
    private val repository: CounterRepository
) {

    fun reset() = repository.reset()

}