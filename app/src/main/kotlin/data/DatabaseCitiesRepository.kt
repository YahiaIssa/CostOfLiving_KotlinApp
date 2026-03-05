package org.example.app.data

import org.example.app.Logic.CitiesReposityory
import org.example.app.model.City

class DatabaseCitiesRepository(
    private val database: Database
): CitiesReposityory {
    override fun getAllCities(): List<City> {
     return database.queryCities()
    }

}