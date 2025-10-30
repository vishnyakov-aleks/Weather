package com.routuber.weather.presentation.weather

import com.routuber.weather.domain.model.WeatherData

sealed class WeatherState {
    object Loading : WeatherState()
    data class Success(val weatherData: WeatherData) : WeatherState()
    data class Error(val message: String) : WeatherState()
}
