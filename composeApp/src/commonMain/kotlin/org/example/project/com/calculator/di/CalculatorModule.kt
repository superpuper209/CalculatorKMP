package org.example.project.com.calculator.di

import org.example.project.com.calculator.data.repository.CalculatorRepositoryImpl
import org.example.project.com.calculator.data.source.CalculatorDataSource
import org.example.project.com.calculator.data.source.CalculatorDataSourceImpl
import org.example.project.com.calculator.domain.repository.CalculatorRepository
import org.example.project.com.calculator.domain.usecase.AddDigitUseCase
import org.example.project.com.calculator.domain.usecase.CalculateExpressionUseCase
import org.example.project.com.calculator.domain.usecase.ClearDisplayUseCase
import org.example.project.com.calculator.domain.usecase.EvaluateResultUseCase
import org.example.project.com.calculator.presentation.viewmodel.CalculatorViewModel
import org.koin.dsl.module

val CalculatorModule = module {

    //Data
    single<CalculatorDataSource> { CalculatorDataSourceImpl() }
    single<CalculatorRepository> { CalculatorRepositoryImpl(get()) }

    //Domain Use Case
    factory { AddDigitUseCase() }
    factory { CalculateExpressionUseCase() }
    factory { ClearDisplayUseCase() }
    factory { EvaluateResultUseCase() }

    //Presentation
    factory { CalculatorViewModel(get(), get(), get(), get(),) }
}