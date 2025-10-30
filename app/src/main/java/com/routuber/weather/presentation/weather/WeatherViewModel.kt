package com.routuber.weather.presentation.weather

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.routuber.weather.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val weatherRepository: WeatherRepository,
    private val context: Context
) : ViewModel() {

    private val _state = MutableStateFlow<WeatherState>(WeatherState.Loading)
    val state: StateFlow<WeatherState> = _state.asStateFlow()

    fun processIntent(intent: WeatherIntent) {
        when (intent) {
            is WeatherIntent.LoadWeather -> loadWeather()
            is WeatherIntent.RefreshWeather -> loadWeather()
        }
    }

    private fun loadWeather() {
        if (hasLocationPermission()) {
            // Для демонстрации используем координаты Москвы
            getWeatherForLocation(55.7558, 37.6173)
        } else {
            _state.value = WeatherState.Error("Location permission required")
        }
    }

    private fun hasLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED || ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun getWeatherForLocation(latitude: Double, longitude: Double) {
        viewModelScope.launch {
            _state.value = WeatherState.Loading
            try {
                val result = weatherRepository.getCurrentWeather(latitude, longitude)
                if (result.isSuccess) {
                    _state.value = WeatherState.Success(result.getOrThrow())
                } else {
                    _state.value = WeatherState.Error(result.exceptionOrNull()?.message ?: "Unknown error")
                }
            } catch (e: Exception) {
                _state.value = WeatherState.Error("Error: ${e.message}")
            }
        }
    }
}
