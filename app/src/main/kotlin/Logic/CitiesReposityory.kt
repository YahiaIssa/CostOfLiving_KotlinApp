package org.example.app.Logic

import org.example.app.model.City

interface CitiesReposityory {
    fun getAllCities() : List<City>
}