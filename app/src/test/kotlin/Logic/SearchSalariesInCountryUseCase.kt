package Logic

import com.google.common.truth.Truth.assertThat
import io.mockk.every
import io.mockk.mockk
import org.example.app.Logic.CitiesReposityory
import org.junit.jupiter.api.BeforeEach
import org.example.app.Logic.SearchSalariesInCountryUseCase
import org.example.app.model.BeveragesPrice
import org.example.app.model.CarsPrice
import org.example.app.model.City
import org.example.app.model.ClothesPrice
import org.example.app.model.FoodPrice
import org.example.app.model.FruitAndVegetablesPrice
import org.example.app.model.MealsPrice
import org.example.app.model.RealEstatesPrice
import org.example.app.model.ServicesPrice
import org.example.app.model.TransportationsPrice
import kotlin.test.Test

class SearchSalariesInCountryUseCase {
   private lateinit var citiesReposityory: CitiesReposityory
    private lateinit var searchSalariesInCountryUseCase: SearchSalariesInCountryUseCase
    @BeforeEach
    fun setUp() {
        citiesReposityory= mockk(relaxed = true)
        searchSalariesInCountryUseCase= SearchSalariesInCountryUseCase(citiesReposityory)
    }
    @Test
    fun `should return cities in searched country when search for valid country`() {
        every { citiesReposityory.getAllCities() }returns listOf(
            City(
                "Tokyo", "Japan",
                MealsPrice(null, null, null),
                BeveragesPrice(null, null, null, null, null),
                FruitAndVegetablesPrice(null, null, null, null, null, null, null),
                FoodPrice(null, null, null, null, null, null),
                ServicesPrice(null, null, null, null, null, null, null, null),
                ClothesPrice(null, null, null, null),
                TransportationsPrice(null, null, null, null, null, null),
                CarsPrice(null, null),
                RealEstatesPrice(null, null, null, null, null, null, null),
                averageMonthlySalaryAfterTax = 3500f,
                isDataHighQuality = true
            ),
            City(
                "New York", "USA",
                MealsPrice(null, null, null),
                BeveragesPrice(null, null, null, null, null),
                FruitAndVegetablesPrice(null, null, null, null, null, null, null),
                FoodPrice(null, null, null, null, null, null),
                ServicesPrice(null, null, null, null, null, null, null, null),
                ClothesPrice(null, null, null, null),
                TransportationsPrice(null, null, null, null, null, null),
                CarsPrice(null, null),
                RealEstatesPrice(null, null, null, null, null, null, null),
                averageMonthlySalaryAfterTax = 5000f,
                isDataHighQuality = true
            ),
            City(
                "Los Angeles", "USA",
                MealsPrice(null, null, null),
                BeveragesPrice(null, null, null, null, null),
                FruitAndVegetablesPrice(null, null, null, null, null, null, null),
                FoodPrice(null, null, null, null, null, null),
                ServicesPrice(null, null, null, null, null, null, null, null),
                ClothesPrice(null, null, null, null),
                TransportationsPrice(null, null, null, null, null, null),
                CarsPrice(null, null),
                RealEstatesPrice(null, null, null, null, null, null, null),
                averageMonthlySalaryAfterTax = 4500f,
                isDataHighQuality = true
            ),
            City(
                "Berlin", "Germany",
                MealsPrice(null, null, null),
                BeveragesPrice(null, null, null, null, null),
                FruitAndVegetablesPrice(null, null, null, null, null, null, null),
                FoodPrice(null, null, null, null, null, null),
                ServicesPrice(null, null, null, null, null, null, null, null),
                ClothesPrice(null, null, null, null),
                TransportationsPrice(null, null, null, null, null, null),
                CarsPrice(null, null),
                RealEstatesPrice(null, null, null, null, null, null, null),
                averageMonthlySalaryAfterTax = 4000f,
                isDataHighQuality = true
            ),
        )
        val searchInput="USA"
        val result=searchSalariesInCountryUseCase.searchCountry("USA")
        assertThat(result).containsExactly(
            "New york" to 5000f,
            "los Angeles" to 4500f,

        )
    }
}