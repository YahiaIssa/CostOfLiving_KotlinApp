package org.example.app.data

import org.example.app.Logic.CitiesReposityory
import org.example.app.model.City

class CsvCitiesRepository(
   private val csvFileReader: CsvFileReader,
  private val citiesCsvParser: CitisCsvParser
): CitiesReposityory {
   override fun getAllCities(): List<City> {
      return csvFileReader.readLinesFromFile().map{
         citiesCsvParser.parseOneLine(it)
      }
   }

}
