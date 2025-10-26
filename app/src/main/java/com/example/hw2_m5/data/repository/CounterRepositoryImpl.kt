package com.example.hw2_m5.data.repository

import com.example.hw2_m5.data.api.CounterApi
import com.example.hw2_m5.domain.model.Counter
import com.example.hw2_m5.domain.model.TypeOfOperation
import com.example.hw2_m5.domain.repository.CounterRepository

class CounterRepositoryImpl(
    private var api: CounterApi,

): CounterRepository {



    override fun increment() {
        api.increment()
    }

    override fun decrement() {
        api.decrement()
    }

    override fun reset() {
        api.reset()
    }

    override fun getCount(): Counter {
        val data = api.getCount()
        return Counter(
            count = data.count ?: 0,
            typeOfOperation = TypeOfOperation.valueOf(data.typeOfOperation),
            time = data.time ?: 0L
        )
    }
}