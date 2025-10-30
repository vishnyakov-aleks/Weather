# Weather App

Приложение погоды для Android с архитектурой MVI, построенное на Compose UI.

## Функциональность

- Отображение текущей погоды по геолокации
- Архитектура MVI (Model-View-Intent)
- Кнопка обновления данных
- Обработка состояний загрузки, успеха и ошибок
- Русский интерфейс

## Технологии

- **Kotlin** - основной язык программирования
- **Jetpack Compose** - современный UI фреймворк
- **MVI Architecture** - архитектурный паттерн
- **Retrofit** - для работы с API
- **Coroutines** - для асинхронных операций
- **WeatherAPI.com** - источник данных о погоде

## Структура проекта

```
app/src/main/java/com/routuber/weather/
├── data/
│   ├── api/
│   │   ├── ApiConfig.kt
│   │   ├── RetrofitInstance.kt
│   │   └── WeatherApiService.kt
│   └── repository/
│       └── WeatherRepository.kt
├── domain/
│   └── model/
│       └── WeatherData.kt
├── presentation/
│   └── weather/
│       ├── WeatherIntent.kt
│       ├── WeatherScreen.kt
│       ├── WeatherState.kt
│       └── WeatherViewModel.kt
└── MainActivity.kt
```

## Настройка

### 1. Получение API ключа

Для работы приложения необходим API ключ от WeatherAPI.com:

1. Зарегистрируйтесь на [WeatherAPI.com](https://www.weatherapi.com/)
2. Получите бесплатный API ключ (1,000,000 запросов в месяц)
3. Замените значение `API_KEY` в файле `ApiConfig.kt`:

```kotlin
object ApiConfig {
    const val API_KEY = "ваш_ключ_здесь"
}
```

### 2. Разрешения

Приложение запрашивает следующие разрешения:
- `ACCESS_FINE_LOCATION` - для точного определения местоположения
- `ACCESS_COARSE_LOCATION` - для приблизительного определения местоположения
- `INTERNET` - для доступа к API погоды

## Архитектура MVI

### Model (State)
- `WeatherState.Loading` - состояние загрузки
- `WeatherState.Success` - успешное получение данных
- `WeatherState.Error` - состояние ошибки

### View (UI)
- `WeatherScreen` - основной экран приложения
- Отображает состояние и обрабатывает пользовательские действия

### Intent (Actions)
- `WeatherIntent.LoadWeather` - загрузка погоды
- `WeatherIntent.RefreshWeather` - обновление данных

### ViewModel
- `WeatherViewModel` - обрабатывает интенты и управляет состоянием
- Использует `WeatherRepository` для получения данных

## Запуск приложения

1. Убедитесь, что у вас установлен Android Studio
2. Откройте проект в Android Studio
3. Замените API ключ в `ApiConfig.kt`
4. Запустите приложение на эмуляторе или реальном устройстве

## Особенности реализации

- **Автоматическая загрузка** - погода загружается при запуске приложения
- **Ручное обновление** - кнопка "Обновить" для получения актуальных данных
- **Обработка ошибок** - показ сообщений об ошибках сети и разрешений
- **Локализация** - интерфейс на русском языке
- **Material Design 3** - современный дизайн

## API Endpoint

Приложение использует WeatherAPI.com Current Weather API:
```
https://api.weatherapi.com/v1/current.json?key={API_KEY}&q={lat},{lon}&lang=ru
```

## Дальнейшее развитие

- Добавление прогноза погоды на несколько дней
- Сохранение избранных локаций
- Уведомления о изменении погоды
- Темная тема
- Поддержка виджетов
