package org.example.app.model

data class City(
    val cityName: String,
    val countryName: String,
    val mealsPrice: MealsPrice,
    val beveragesPrice: BeveragesPrice,
    val foodPrice: FoodPrice,
    val fruitAndVegetablesPrice: FruitAndVegetablesPrice,
    val transportationsPrice: TransportationsPrice,
    val carsPrice: CarsPrice,
    val servicesPrice: ServicesPrice,
    val clothesPrice: ClothesPrice,
    val realEstatesPrice: RealEstatesPrice,
    val isCapital: Boolean? = null,
    val averageMonthlySalaryAfterTax: Float? = null,
    val isDataHighQuality: Boolean,
)
