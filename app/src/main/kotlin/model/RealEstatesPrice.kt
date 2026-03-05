package org.example.app.model

data class RealEstatesPrice(
    val apartment1BedroomCityCentre: Float?,
    val apartment1BedroomOutsideOfCentre: Float?,
    val apartment3BedroomsCityCentre: Float?,
    val apartment3BedroomsOutsideOfCentre: Float?,
    val pricePerSquareMeterToBuyApartmentInCityCentre: Float?,
    val pricePerSquareMeterToBuyApartmentOutsideOfCentre: Float?,
    val averageMonthlyNetSalaryAfterTax: Float?,
    val mortgageInterestRatePercentagesYearly: Float?,
)
