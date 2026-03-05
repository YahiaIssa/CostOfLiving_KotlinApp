package org.example.app.Logic

import org.example.app.model.City

class GetCitiesNamesWithTopSalaryUseCase(
    public val citiesRepository: CitiesReposityory
) {

    fun getTopCitiesNames(count: Int): List<String> {
        return citiesRepository.getAllCities()
            .filter ( :: filterOnlyHighQuality)
            .sortedByDescending { it.averageMonthlySalaryAfterTax }
            .take(count)
            .map { it.cityName }
    }
    private fun filterOnlyHighQuality(input: City): Boolean {
        return input.isDataHighQuality && input.averageMonthlySalaryAfterTax != null
    }
}
