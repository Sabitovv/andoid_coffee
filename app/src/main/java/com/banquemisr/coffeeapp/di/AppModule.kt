package com.Way.submissionkokas.di

import com.Way.submissionkokas.data.CoffeeRepository
import com.Way.submissionkokas.data.api.RetrofitInstance
import com.Way.submissionkokas.ui.home.MainView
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