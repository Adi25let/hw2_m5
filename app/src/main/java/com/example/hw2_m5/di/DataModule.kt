package com.example.hw2_m5.di

import com.example.hw2_m5.data.api.CounterApi
import com.example.hw2_m5.data.repository.CounterRepositoryImpl
import com.example.hw2_m5.domain.repository.CounterRepository
import org.koin.dsl.module
import retrofit2.Retrofit

val dataModule = module {

    single<CounterApi> { CounterApi() }

    factory<CounterRepository> { CounterRepositoryImpl(get()) }
}
