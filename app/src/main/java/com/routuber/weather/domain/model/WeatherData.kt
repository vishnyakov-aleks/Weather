package com.routuber.weather.domain.model

data class WeatherData(
    val temperature: Double,
    val feelsLike: Double,
    val humidity: Int,
    val pressure: Int,
    val windSpeed: Double,
    val description: String,
    val icon: String,
    val cityName: String
)

data class Location(
    val latitude: Double,
    val longitude: Double
)
