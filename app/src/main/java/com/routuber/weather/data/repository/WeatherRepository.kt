package com.routuber.weather.data.repository

import com.routuber.weather.data.api.WeatherApiService
import com.routuber.weather.domain.model.WeatherData
import retrofit2.HttpException
import java.io.IOException

class WeatherRepository(
    private val weatherApiService: WeatherApiService
) {
    suspend fun getCurrentWeather(latitude: Double, longitude: Double): Result<WeatherData> {
        return try {
            // WeatherAPI.com принимает координаты в формате "lat,lon"
            val query = "$latitude,$longitude"
            val response = weatherApiService.getCurrentWeather(query = query)
            if (response.isSuccessful) {
                val weatherResponse = response.body()!!
                val weatherData = WeatherData(
                    temperature = weatherResponse.current.temp_c,
                    feelsLike = weatherResponse.current.feelslike_c,
                    humidity = weatherResponse.current.humidity,
                    pressure = weatherResponse.current.pressure_mb.toInt(),
                    windSpeed = weatherResponse.current.wind_kph / 3.6, // конвертируем км/ч в м/с
                    description = weatherResponse.current.condition.text,
                    icon = weatherResponse.current.condition.icon,
                    cityName = weatherResponse.location.name
                )
                Result.success(weatherData)
            } else {
                Result.failure(Exception("Failed to fetch weather data: ${response.code()}"))
            }
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.message}"))
        } catch (e: HttpException) {
            Result.failure(Exception("HTTP error: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Unexpected error: ${e.message}"))
        }
    }
}
