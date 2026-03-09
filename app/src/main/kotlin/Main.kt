package org.example.app

import org.example.app.dependenciesInjection.appModule
import org.example.app.dependenciesInjection.useCaseModule
import org.example.app.presentation.CostOfLivingConsoleUI
import org.koin.core.context.startKoin
import org.koin.dsl.module
import org.koin.mp.KoinPlatform.getKoin

fun main() {
  startKoin {
    modules ( appModule, useCaseModule )
  }
  val ui: CostOfLivingConsoleUI=getKoin().get()
  ui.start()

}

