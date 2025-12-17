package com.banquemisr.coffeeapp.di

import com.banquemisr.coffeeapp.data.CoffeeRepository
import com.banquemisr.coffeeapp.data.api.RetrofitInstance
import com.banquemisr.coffeeapp.ui.home.MainView
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val networkModule = module {
    single { RetrofitInstance.api }
}

val repositoryModule = module {
    single { CoffeeRepository(get()) }
}

val viewModelModule = module {
    viewModel { MainView(get()) }
}

val appModules = listOf(networkModule, repositoryModule, viewModelModule)