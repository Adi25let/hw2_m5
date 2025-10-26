package com.example.hw2_m5.data.api

import com.example.hw2_m5.data.model.CounterDto

class CounterApi {

    private var count = 0
    private var typeOfOperation = "INITIAL"

    fun increment() {
        count++
        typeOfOperation = "INCREMENT"
    }

    fun decrement() {
        count--
        typeOfOperation = "DECREMENT"
    }

    fun reset(): CounterDto {
        count = 0
        typeOfOperation = "RESET"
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