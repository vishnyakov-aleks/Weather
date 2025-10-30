package com.routuber.weather.presentation.weather

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WeatherScreen(
    state: WeatherState,
    onIntent: (WeatherIntent) -> Unit,
    onRequestPermission: (() -> Unit)? = null
) {
    LaunchedEffect(Unit) {
        onIntent(WeatherIntent.LoadWeather)
    }

    Scaffold { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (state) {
                is WeatherState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }
                is WeatherState.Success -> {
                    WeatherContent(
                        weatherData = state.weatherData,
                        onRefresh = { onIntent(WeatherIntent.RefreshWeather) }
                    )
                }
                is WeatherState.Error -> {
                    val showPermissionButton = state.message.contains("permission", ignoreCase = true) ||
                            state.message.contains("разрешение", ignoreCase = true)
                    
                    ErrorContent(
                        message = state.message,
                        onRetry = { onIntent(WeatherIntent.RefreshWeather) },
                        onRequestPermission = if (showPermissionButton) onRequestPermission else null
                    )
                }
            }
        }
    }
}

@Composable
fun WeatherContent(
    weatherData: com.routuber.weather.domain.model.WeatherData,
    onRefresh: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Город
        Text(
            text = weatherData.cityName,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Температура
        Text(
            text = "${weatherData.temperature.toInt()}°C",
            style = MaterialTheme.typography.displayLarge,
            fontWeight = FontWeight.Bold
        )

        // Описание погоды
        Text(
            text = weatherData.description.replaceFirstChar { it.uppercase() },
            style = MaterialTheme.typography.titleMedium,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Дополнительная информация
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            WeatherInfoItem(
                label = "Ощущается как",
                value = "${weatherData.feelsLike.toInt()}°C"
            )
            Spacer(modifier = Modifier.height(8.dp))
            WeatherInfoItem(
                label = "Влажность",
                value = "${weatherData.humidity}%"
            )
            Spacer(modifier = Modifier.height(8.dp))
            WeatherInfoItem(
                label = "Давление",
                value = "${weatherData.pressure} hPa"
            )
            Spacer(modifier = Modifier.height(8.dp))
            WeatherInfoItem(
                label = "Скорость ветра",
                value = "${weatherData.windSpeed} м/с"
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Кнопка обновить
        Button(
            onClick = onRefresh,
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text(text = "Обновить")
        }
    }
}

@Composable
fun WeatherInfoItem(
    label: String,
    value: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ErrorContent(
    message: String,
    onRetry: () -> Unit,
    onRequestPermission: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Ошибка",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.error
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        if (onRequestPermission != null) {
            Button(
                onClick = onRequestPermission,
                modifier = Modifier.fillMaxWidth(0.8f)
            ) {
                Text(text = "Запросить разрешения")
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        Button(
            onClick = onRetry,
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text(text = "Попробовать снова")
        }
    }
}
