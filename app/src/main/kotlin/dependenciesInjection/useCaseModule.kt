package org.example.app.dependenciesInjection

import org.example.app.Logic.GetCitiesHasCheapestGroceryUseCse
import org.example.app.Logic.GetCitiesNamesWithTopSalaryUseCase
import org.example.app.Logic.SearchSalariesInCountryUseCase
import org.koin.dsl.module

val useCaseModule= module {

    single { GetCitiesNamesWithTopSalaryUseCase(get()) }
    single { GetCitiesHasCheapestGroceryUseCse(get()) }
    single { SearchSalariesInCountryUseCase(get()) }
}