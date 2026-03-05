package org.example.app.Logic

import org.example.app.model.City
import org.example.app.model.FruitAndVegetablesPrice
class GetCitiesHasCheapestGroceryUseCse(
    private val citiesReposityory: CitiesReposityory
) {
    fun getCitiesName(): List<String> {
        return citiesReposityory.getAllCities()
            .filter(::filterOnlyHighQuality)
            .sortedBy {
                getAveragePriceForGrocery(it.fruitAndVegetablesPrice) / (it.averageMonthlySalaryAfterTax ?: 1f)
            }
            .take(5 )
            .map { it.cityName }
    }

    private fun filterOnlyHighQuality(input: City): Boolean {
        return input.isDataHighQuality
                && input.averageMonthlySalaryAfterTax != null
                && input.fruitAndVegetablesPrice.onion1Kg != null
                && input.fruitAndVegetablesPrice.apples1Kg != null
                && input.fruitAndVegetablesPrice.lettuce1Head != null
                && input.fruitAndVegetablesPrice.oranges1Kg != null
                && input.fruitAndVegetablesPrice.banana1Kg != null
                && input.fruitAndVegetablesPrice.potato1Kg != null
    }

    private fun getAveragePriceForGrocery(input: FruitAndVegetablesPrice): Float {
        return (input.onion1Kg!! +
                input.oranges1Kg!! +
                input.banana1Kg!! +
                input.lettuce1Head!! +
                input.apples1Kg!! +
                input.potato1Kg!!) / 6.0f
    }
}