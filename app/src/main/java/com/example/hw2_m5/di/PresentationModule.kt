package com.example.hw2_m5.di

import com.example.hw2_m5.presentation.ui.main.CounterViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module

val presentationModule = module {
    viewModelOf(::CounterViewModel)
}
