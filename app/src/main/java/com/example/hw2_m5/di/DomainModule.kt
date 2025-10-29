package com.example.hw2_m5.di

import com.example.hw2_m5.domain.usecase.DecrementUseCase
import com.example.hw2_m5.domain.usecase.GetCountUseCase
import com.example.hw2_m5.domain.usecase.IncrementUseCase
import com.example.hw2_m5.domain.usecase.ResetUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { DecrementUseCase(get()) }
    factory { IncrementUseCase(get()) }
    factory { GetCountUseCase(get()) }
    factory { ResetUseCase(get()) }
}
