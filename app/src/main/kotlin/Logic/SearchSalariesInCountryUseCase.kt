package org.example.app.Logic

import org.example.app.model.City

class SearchSalariesInCountryUseCase (
    private val citiesReposityory: CitiesReposityory
){
    fun searchCountry(countryName: String): List<Pair<String, Float>> {
        return citiesReposityory.getAllCities()
            .filter { onlyHighQualityData(it) }
            .filter { it.countryName.equals(countryName, ignoreCase = true) }
            .takeIf { it.isNotEmpty() }
            ?.map { currentCity ->
                currentCity.cityName to (currentCity.averageMonthlySalaryAfterTax ?: 0f)
            } ?: throw Exception("Country not found")
    }

    private fun onlyHighQualityData(input: City): Boolean {
        return input.isDataHighQuality && input.averageMonthlySalaryAfterTax != null
    }
}