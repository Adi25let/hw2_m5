package com.example.hw2_m5.domain.usecase

import com.example.hw2_m5.domain.repository.CounterRepository

class GetCountUseCase(
    private val repository: CounterRepository
) {

    fun getCount() = repository.getCount()

}