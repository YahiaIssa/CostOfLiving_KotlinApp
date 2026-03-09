package org.example.app.model

data class City(
    val cityName: String,
    val countryName: String,
    val mealsPrice: MealsPrice,
    val beveragesPrice: BeveragesPrice,
    val fruitAndVegetablesPrice: Float,
    val foodPrice: FoodPrice,
    val servicesPrice: ServicesPrice,
    val clothesPrice: ClothesPrice,
    val transportationsPrice: TransportationsPrice,
    val carsPrice: CarsPrice,


    val realEstatesPrice: RealEstatesPrice,
    val averageMonthlySalaryAfterTax: Float? = null,
    val isDataHighQuality: Boolean,
    val isCapital: Boolean? = null,

    )
