package com.example.hw2_m5.di

import com.example.hw2_m5.data.api.CounterApi
import com.example.hw2_m5.data.repository.CounterRepositoryImpl
import com.example.hw2_m5.domain.repository.CounterRepository
import com.example.hw2_m5.domain.usecase.DecrementUseCase
import com.example.hw2_m5.domain.usecase.GetCountUseCase
import com.example.hw2_m5.domain.usecase.IncrementUseCase
import com.example.hw2_m5.domain.usecase.ResetUseCase
import com.example.hw2_m5.presentation.ui.viewmodel.CounterViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    single<CounterApi> { CounterApi() }

    factory<CounterRepository> { CounterRepositoryImpl(get()) }

    factory { DecrementUseCase(get()) }

    factory { IncrementUseCase(get()) }

    factory { GetCountUseCase(get()) }

    factory { ResetUseCase(get()) }

    viewModelOf(::CounterViewModel)

    }

