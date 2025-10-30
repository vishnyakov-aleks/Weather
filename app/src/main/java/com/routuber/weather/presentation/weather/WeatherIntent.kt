package com.routuber.weather.presentation.weather

sealed class WeatherIntent {
    object LoadWeather : WeatherIntent()
    object RefreshWeather : WeatherIntent()
}
