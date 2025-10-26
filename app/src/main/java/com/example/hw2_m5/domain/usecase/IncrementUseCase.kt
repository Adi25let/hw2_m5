package com.example.hw2_m5.domain.usecase

import com.example.hw2_m5.domain.repository.CounterRepository

class IncrementUseCase(
   private val repository: CounterRepository
) {

    fun increment() = repository.increment()

}