package com.example.hw2_m5.di

import com.example.hw2_m5.data.api.CounterApi
import com.example.hw2_m5.data.repository.CounterRepositoryImpl
import com.example.hw2_m5.domain.repository.CounterRepository
import com.example.hw2_m5.domain.usecase.DecrementUseCase
import com.example.hw2_m5.domain.usecase.GetCountUseCase
import com.example.hw2_m5.domain.usecase.IncrementUseCase
import com.example.hw2_m5.domain.usecase.ResetUseCase
import com.example.hw2_m5.presentation.ui.main.CounterViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/*
val appModule = module {
    single<CounterApi> { CounterApi() }

    factory<CounterRepository> { CounterRepositoryImpl(get()) }

    factory { DecrementUseCase(get()) }

    factory { IncrementUseCase(get()) }

    factory { GetCountUseCase(get()) }

    factory { ResetUseCase(get()) }

    viewModelOf(::CounterViewModel)

    single { provideRetrofit(get()) }

    single { provideHttpLogginInterceptor() }

    single { provideOkHttpClient(get()) }
    }

fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
    return Retrofit.Builder()
        .baseUrl("https://rickandmortyapi.com/api/")
        .addConverterFactory(GsonConverterFactory.create())
        .client(okHttpClient)
        .build()
}

fun provideHttpLogginInterceptor(): HttpLoggingInterceptor {
    val httpLoggingInterceptor = HttpLoggingInterceptor()
    httpLoggingInterceptor.level = HttpLoggingInterceptor.Level.BODY
    return httpLoggingInterceptor
}

fun provideOkHttpClient(interceptor: HttpLoggingInterceptor): OkHttpClient {
    return OkHttpClient.Builder()
        // connect timeOut - сколько времени нужно на установку соединения с сервером
        .connectTimeout(timeout = 15, TimeUnit.SECONDS)
        //readTimeOut - сколько времени нужно на чтение данных
        .readTimeout(timeout = 15, TimeUnit.SECONDS)
        // writeTimeOut - сколько времени нужно на запись данных на сервер
        .writeTimeout(timeout = 15,  TimeUnit.SECONDS)
        //callTimeOut - сколько времени нужно на выполнение всего запроса от начала до конца
        .callTimeout(timeout = 60, TimeUnit.SECONDS)
        .addInterceptor (interceptor)
        .build()
}
*/
