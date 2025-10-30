package com.routuber.weather

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.app.ActivityCompat
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.routuber.weather.data.api.RetrofitInstance
import com.routuber.weather.data.repository.WeatherRepository
import com.routuber.weather.presentation.weather.WeatherScreen
import com.routuber.weather.presentation.weather.WeatherViewModel
import com.routuber.weather.ui.theme.WeatherTheme

class MainActivity : ComponentActivity() {
    
    private fun requestLocationPermissions() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ),
            LOCATION_PERMISSION_REQUEST_CODE
        )
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            val granted = grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }
            if (granted) {
                // Разрешения предоставлены, ViewModel автоматически обновит состояние
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            WeatherTheme {
                val weatherRepository = remember {
                    WeatherRepository(RetrofitInstance.weatherApiService)
                }
                
                val viewModel: WeatherViewModel = viewModel(
                    factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            return WeatherViewModel(weatherRepository, this@MainActivity) as T
                        }
                    }
                )
                
                val state = viewModel.state.collectAsState()
                
                WeatherScreen(
                    state = state.value,
                    onIntent = viewModel::processIntent,
                    onRequestPermission = {
                        requestLocationPermissions()
                    }
                )
            }
        }
    }

    companion object {
        private const val LOCATION_PERMISSION_REQUEST_CODE = 1001
    }
}
