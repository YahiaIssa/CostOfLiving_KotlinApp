package org.example.app.dependenciesInjection
import org.example.app.Logic.CitiesReposityory
import org.example.app.data.CitisCsvParser
import org.example.app.data.CsvCitiesRepository
import org.example.app.data.CsvFileReader
import org.example.app.data.Database
import org.example.app.data.DatabaseCitiesRepository
import org.example.app.presentation.CostOfLivingConsoleUI
import org.koin.dsl.module
import java.io.File
val appModule = module {
    single { File("costOfLiving.csv") }
    single { CsvFileReader(get()) }
    single { CitisCsvParser() }
    single<CitiesReposityory> { CsvCitiesRepository(get(), get()) }
    single { Database() }
single <CitiesReposityory>{ DatabaseCitiesRepository(get ())}
    // تأكد من تعريف هذه أولاً


    // هنا الـ Koin سيعرف كيف يجلب الـ UseCases الثلاثة تلقائياً
    single { CostOfLivingConsoleUI(get(), get(), get()) }
}