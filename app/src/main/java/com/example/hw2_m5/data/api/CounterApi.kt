package com.example.hw2_m5.data.api

import com.example.hw2_m5.data.model.CounterDto

class CounterApi {

    private var count = 0
    private var typeOfOperation = ""

    fun increment() {
        count++
        typeOfOperation = "increment"
    }

    fun decrement() {
        count--
        typeOfOperation = "decrement"
    }

    fun reset(): CounterDto {
        count = 0
        typeOfOperation = "reset"
        return getCount()
    }

    fun getCount(): CounterDto {
        return CounterDto(
            count = count,
            typeOfOperation = typeOfOperation,
            time = System.currentTimeMillis(),
        )
    }
}