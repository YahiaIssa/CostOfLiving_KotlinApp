package org.example.app.data

import org.example.app.Logic.CitiesReposityory
import org.example.app.model.*
import java.io.File

class CsvData(
    private val csvFile: File
) : CitiesReposityory {
    override fun getAllCities(): List<City> {
        val allCities: MutableList<City> = mutableListOf()
        csvFile.readLines().forEach { lineOfCsv ->
            val newCity = parseOneLine(lineOfCsv)
            allCities.add(newCity)
        }
        return allCities
    }
}

private fun parseOneLine(line: String): City {
    val cityInfo = line.split(",")
    return City(
        cityName = cityInfo[ColumnIndex.CITY],
        countryName = cityInfo[ColumnIndex.COUNTRY],
        mealsPrice = constructMealsPricesFromCityInfo(cityInfo),
        beveragesPrice = constructDrinksPricesFromCityInfo(cityInfo),
        foodPrice = constructFoodPricesFromCityInfo(cityInfo),
        fruitAndVegetablesPrice = constructFruitAndVegetablesPricesFromCityInfo(cityInfo),
        transportationsPrice = constructTransportationsPricesFromCityInfo(cityInfo),
        carsPrice = constructCarsPricesFromCityInfo(cityInfo),
        servicesPrice = constructServicesPricesFromCityInfo(cityInfo),
        clothesPrice = constructClothesPricesFromCityInfo(cityInfo),
        realEstatesPrice = constructRealEstatesPricesFromCityInfo(cityInfo),
        averageMonthlySalaryAfterTax = cityInfo.getFloat(ColumnIndex.AVERAGE_MONTHLY_NET_SALARY_AFTER_TAX),
                isDataHighQuality = cityInfo [ColumnIndex.DATA_QUALITY] == "1",
    )
}

private fun constructMealsPricesFromCityInfo(cityInfo: List<String>): MealsPrice {
    return MealsPrice(
        mealInexpensiveRestaurant = cityInfo.getFloat(ColumnIndex.MEAL_INEXPENSIVE_RESTAURANT),
        mealFor2PeopleMidRangeRestaurant = cityInfo.getFloat(ColumnIndex.MEAL_FOR_2_PEOPLE_MID_RANGE_RESTAURANT),
        mcMealAtMcDonaldsOrEquivalentComboMeal = cityInfo.getFloat(ColumnIndex.MEAL_AT_MC_DONALD_S_OR_EQUIVALENT),
    )
}

private fun constructDrinksPricesFromCityInfo(cityInfo: List<String>): BeveragesPrice {
    return BeveragesPrice(
        domesticBeerDraught0_5LInRestaurant = cityInfo.getFloat(ColumnIndex.DOMESTIC_BEER_HALF_LITER_DRAUGHT_IN_RESTAURANTS),
        importedBeerBottle0_33LInRestaurant = cityInfo.getFloat(ColumnIndex.IMPORTED_BEER_A_THIRD_OF_LITER_BOTTLE_IN_RESTAURANTS),
        cappuccinoRegularInRestaurant = cityInfo.getFloat(ColumnIndex.CAPPUCCINO_REGULAR_IN_RESTAURANTS),
        cokePepsiBottle0_33LInRestaurant = cityInfo.getFloat(ColumnIndex.COKE_PEPSI_A_THIRD_OF_LITER_BOTTLE_IN_RESTAURANTS),
        waterBottle0_33LInRestaurant = cityInfo.getFloat(ColumnIndex.WATER_A_THIRD_OF_LITER_BOTTLE_IN_RESTAURANTS),
        milkRegular1L = cityInfo.getFloat(ColumnIndex.MILK_REGULAR_ONE_LITER),
        waterBottle1_5LInMarket = cityInfo.getFloat(ColumnIndex.WATER_ONE_AND_HALF_LITER_BOTTLE_AT_THE_MARKET),
        bottleOfWineMidRangeInMarket = cityInfo.getFloat(ColumnIndex.BOTTLE_OF_WINE_MID_RANGE_AT_THE_MARKET),
        domesticBeerBottle0_5LInMarket = cityInfo.getFloat(ColumnIndex.DOMESTIC_BEER_HALF_LITER_BOTTLE_AT_THE_MARKET),
        importedBeerBottle0_33LInMarket = cityInfo.getFloat(ColumnIndex.IMPORTED_BEER_A_THIRD_OF_LITER_BOTTLE_AT_THE_MARKET),
        cigarettes20PackMarlboro = cityInfo.getFloat(ColumnIndex.CIGARETTES_20_PACK_MARLBORO),
    )
}

private fun constructFruitAndVegetablesPricesFromCityInfo(cityInfo: List<String>): FruitAndVegetablesPrice {
    return FruitAndVegetablesPrice(
        apples1Kg = cityInfo.getFloat(ColumnIndex.APPLES_1KG),
        banana1Kg = cityInfo.getFloat(ColumnIndex.BANANA_1KG),
        oranges1Kg = cityInfo.getFloat(ColumnIndex.ORANGES_1KG),
        tomato1Kg = cityInfo.getFloat(ColumnIndex.TOMATO_1KG),
        potato1Kg = cityInfo.getFloat(ColumnIndex.POTATO_1KG),
        onion1Kg = cityInfo.getFloat(ColumnIndex.ONION_1KG),
        lettuce1Head = cityInfo.getFloat(ColumnIndex.LETTUCE_ONE_HEAD),
    )
}

private fun constructFoodPricesFromCityInfo(cityInfo: List<String>): FoodPrice {
    return FoodPrice(
        loafOfFrishwithebread500g = cityInfo.getFloat(ColumnIndex.LOAF_OF_FRESH_WHITE_BREAD_500G),
        riceWhite1kg = cityInfo.getFloat(ColumnIndex.RICE_WHITE_1KG),
        eggsRegular12 = cityInfo.getFloat(ColumnIndex.EGGS_REGULAR_12),
        localCheese1kg = cityInfo.getFloat(ColumnIndex.LOCAL_CHEESE_1KG),
        chikenFillets1kg = cityInfo.getFloat(ColumnIndex.CHICKEN_FILLETS_1KG),
        beefRound1kgOrEquivalentBackLegRedmeat = cityInfo.getFloat(ColumnIndex.BEEF_ROUND_1KG_OR_EQUIVALENT_BACK_LEG_RED_MEAT),
    )
}

private fun constructTransportationsPricesFromCityInfo(cityInfo: List<String>): TransportationsPrice {
    return TransportationsPrice(
        oneWayTicketLocalTransport = cityInfo.getFloat(ColumnIndex.ONE_WAY_TICKET_LOCAL_TRANSPORT),
        monthlyPassRegularPrice = cityInfo.getFloat(ColumnIndex.MONTHLY_PASS_REGULAR_PRICE),
        taxiStartNormalTariff = cityInfo.getFloat(ColumnIndex.TAXI_START_NORMAL_TARIFF),
        taxi1KmNormalTariff = cityInfo.getFloat(ColumnIndex.TAXI_1KM_NORMAL_TARIFF),
        taxi1HourWaitingNormalTariff = cityInfo.getFloat(ColumnIndex.TAXI_1HOUR_WAITING_NORMAL_TARIFF),
        gasoline1L = cityInfo.getFloat(ColumnIndex.GASOLINE_ONE_LITER),
    )
}

private fun constructCarsPricesFromCityInfo(cityInfo: List<String>): CarsPrice {
    return CarsPrice(
        volkswagenGolf1_4TrendlineOrEquivalentNewCar = cityInfo.getFloat(ColumnIndex.VOLKSWAGEN_GOLF_1_4_90KW_TREND_LINE_OR_EQUIVALENT_NEW_CAR),
        toyotaCorollaSedan1_6ComfortOrEquivalentNewCar = cityInfo.getFloat(ColumnIndex.TOYOTA_COROLLA_SEDAN_1_6L_97KW_COMFORT_OR_EQUIVALENT_NEW_CAR),
    )
}

private fun constructServicesPricesFromCityInfo(cityInfo: List<String>): ServicesPrice {
    return ServicesPrice(
        basicUtilitiesFor85m2Apartment = cityInfo.getFloat(ColumnIndex.BASIC_ELECTRICITY_HEATING_COOLING_WATER_GARBAGE_FOR_85M2_APARTMENT),
        prepaidMobileTariff1MinLocal = cityInfo.getFloat(ColumnIndex.ONE_MIN_OF_PREPAID_MOBILE_TARIFF_LOCAL_NO_DISCOUNTS_OR_PLANS),
        internet60MbpsOrMoreUnlimitedData = cityInfo.getFloat(ColumnIndex.INTERNET_60_MBPS_OR_MORE_UNLIMITED_DATA_CABLE_ADSL),
        fitnessClubMonthlyFeeFor1Adult = cityInfo.getFloat(ColumnIndex.FITNESS_CLUB_MONTHLY_FEE_FOR_ONE_ADULT),
        tennisCourtRent1HourWeekend = cityInfo.getFloat(ColumnIndex.TENNIS_COURT_RENT_ONE_HOUR_ON_WEEKEND),
        cinemaInternationalRelease1Seat = cityInfo.getFloat(ColumnIndex.CINEMA_INTERNATIONAL_RELEASE_ONE_SEAT),
        preschoolFullDayPrivateMonthlyFor1Child = cityInfo.getFloat(ColumnIndex.PRESCHOOL_OR_KINDERGARTEN_FULL_DAY_PRIVATE_MONTHLY_FOR_ONE_CHILD),
        internationalPrimarySchoolYearlyFor1Child = cityInfo.getFloat(ColumnIndex.INTERNATIONAL_PRIMARY_SCHOOL_YEARLY_FOR_ONE_CHILD),
    )
}

private fun constructClothesPricesFromCityInfo(cityInfo: List<String>): ClothesPrice {
    return ClothesPrice(
        pairOfJeansLevis501OrSimilar = cityInfo.getFloat(ColumnIndex.ONE_PAIR_OF_JEANS_LEVIS_50ONE_OR_SIMILAR),
        oneSummerDressInChainStore = cityInfo.getFloat(ColumnIndex.ONE_SUMMER_DRESS_IN_A_CHAIN_STORE_ZARA_H_AND_M),
        pairOfNikeRunningShoesMidRange = cityInfo.getFloat(ColumnIndex.ONE_PAIR_OF_NIKE_RUNNING_SHOES_MID_RANGE),
        pairOfMenLeatherBusinessShoes = cityInfo.getFloat(ColumnIndex.ONE_PAIR_OF_MEN_LEATHER_BUSINESS_SHOES),
    )
}

private fun constructRealEstatesPricesFromCityInfo(cityInfo: List<String>): RealEstatesPrice {
    return RealEstatesPrice(
        apartment1BedroomCityCentre = cityInfo.getFloat(ColumnIndex.APARTMENT_ONE_BEDROOM_IN_CITY_CENTRE),
        apartment1BedroomOutsideOfCentre = cityInfo.getFloat(ColumnIndex.APARTMENT_ONE_BEDROOM_OUTSIDE_OF_CENTRE),
        apartment3BedroomsCityCentre = cityInfo.getFloat(ColumnIndex.APARTMENT_3_BEDROOMS_IN_CITY_CENTRE),
        apartment3BedroomsOutsideOfCentre = cityInfo.getFloat(ColumnIndex.APARTMENT_3_BEDROOMS_OUTSIDE_OF_CENTRE),
        pricePerSquareMeterToBuyApartmentInCityCentre = cityInfo.getFloat(ColumnIndex.PRICE_PER_SQUARE_METER_TO_BUY_APARTMENT_IN_CITY_CENTRE),
        pricePerSquareMeterToBuyApartmentOutsideOfCentre = cityInfo.getFloat(ColumnIndex.PRICE_PER_SQUARE_METER_TO_BUY_APARTMENT_OUTSIDE_OF_CENTRE),
        averageMonthlyNetSalaryAfterTax = cityInfo.getFloat(ColumnIndex.AVERAGE_MONTHLY_NET_SALARY_AFTER_TAX),
        mortgageInterestRatePercentagesYearly = cityInfo.getFloat(ColumnIndex.MORTGAGE_INTEREST_RATE_IN_PERCENTAGE_YEARLY_FOR_20_YEARS_FIXED_RATE),
    )
}

public fun List<String>.getFloat(index: Int): Float? {
    val value = getOrNull(index)?.trim().orEmpty()
    if (value.isEmpty() || value.equals("nan", ignoreCase = true)) return null
    return value.toFloatOrNull()
}

public fun List<String>.getBoolean(index: Int): Boolean? {
    return getOrNull(index)?.trim()?.toIntOrNull()?.let { it == 1 }
}
