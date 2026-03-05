package org.example.app.presentation

import org.example.app.Logic.GetCitiesHasCheapestGroceryUseCse
import org.example.app.Logic.GetCitiesNamesWithTopSalaryUseCase
import org.example.app.Logic.SearchSalariesInCountryUseCase

class CostOfLivingConsoleUI (
    private val getCitiesNamesWithTopSalaryUseCase: GetCitiesNamesWithTopSalaryUseCase,
    private val getCitiesHasCheapestGroceryUseCse: GetCitiesHasCheapestGroceryUseCse,
    private val searchSalariesInCountryUseCase: SearchSalariesInCountryUseCase
){

    fun start(){
        showWelcome()
        presentFeatures()
    }

    private fun presentFeatures(){
        showOptions()
        val input = getUserInput()
        when(input){
            1 -> launchTopSalaries()
            2 -> launchCheapestGrocery()
            3 -> launchSearchSalariesInCountry()
            else -> println("Invalid Input")
        }
        presentFeatures()
    }

    private fun showOptions(){
        println("\n\n === please enter one of the following numbers ===")
        println("1- get names of cities with the highest salary")
        println("2- get cities with the Cheapest grocery comparing to salary")
        println("3- search salaries in country")
        print("here: ")
    }

    private fun showWelcome(){
        println("Welcome to Cost of Living app")
    }

    private fun launchSearchSalariesInCountry(){
        println("Enter country name please: ")
       readlnOrNull()?.let {

           try {
               searchSalariesInCountryUseCase.searchCountry(it).forEach {
                   println("$it is not found")
           }
           }catch (exception: Exception){
               println()
           }

       }
    }

    private fun launchTopSalaries(){
        println("Enter count: ")
        val count = getUserInput()
        if (count != null) {
            getCitiesNamesWithTopSalaryUseCase.getTopCitiesNames(count).forEach {
                println(it)
            }
        } else {
            println("Input is invalid")
        }
    }

    private fun launchCheapestGrocery(){
        getCitiesHasCheapestGroceryUseCse.getCitiesName().forEach {
            println(it)
        }
    }
    private fun getUserInput(): Int?{
        return readlnOrNull()?.toIntOrNull()
    }
}