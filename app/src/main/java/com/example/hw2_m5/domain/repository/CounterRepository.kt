package com.example.hw2_m5.domain.repository
import com.example.hw2_m5.domain.model.Counter

interface CounterRepository {

    fun increment()
    fun decrement()
    fun reset()
    fun getCount(): Counter
}