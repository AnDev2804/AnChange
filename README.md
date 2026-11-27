# AnChange

AnChange is a currency converter application for Android designed to calculate exchange rates between Venezuelan Bolivares (VES) and foreign currencies (USD, EUR, and USDT Binance P2P) in both conversion directions.

The project is built following Clean Architecture principles, Jetpack Compose, Ktor Client, and an offline-first data synchronization strategy. Its user interface is designed around Hick's Law to minimize cognitive friction and enable conversions in seconds.

---

## Key Features

- Real-Time Exchange Rates:
  - Official USD (BCV - Banco Central de Venezuela)
  - Parallel USD
  - Official EUR (BCV)
  - Parallel EUR
  - Binance P2P USDT (via CriptoYa API with automatic fallback)
- Offline-First Architecture:
  - Automatically caches the latest retrieved exchange rates using AndroidX DataStore.
  - If the device is offline or the network fails, the application continues to function using cached data, displaying the exact timestamp of the last known rate.
- Hick's Law UX Design:
  - Minimal decision pathways: clearly labeled segmented currency chips showing rates at a glance.
  - Single prominent direction toggle (Foreign to VES and VES to Foreign).
  - Frictionless instant calculation: rates compute reactively as the user types, eliminating the need for a manual calculation button.
  - Quick-preset addition chips (+10, +20, +50, +100 / +100 Bs., +500 Bs., etc.) to minimize typing.
  - Integrated copy action with instant feedback.
  - At-a-glance market summary table.
- Automatic System Theme Detection:
  - Dynamically adapts to system Dark and Light modes.
  - Color tokens derived from brand primaries: `#00008B` (Light) and `#000038` (Dark).
- Typography and Iconography:
  - Text rendered with the Inter font family bundled locally.
  - Clean, recognizable vector icon set powered by Feather Icons.

---

## Architecture

The project follows Clean Architecture with strict separation of concerns across three layers:

```
app/src/main/java/com/example/anchange/
├── core/
│   └── designsystem/
│       ├── icon/               # Feather vector icons library
│       └── theme/              # Color tokens, typography, shapes, spacing, and theme
├── data/
│   ├── local/                  # DataStore persistence and local cache data source
│   ├── remote/                 # Ktor HTTP client, DTOs, and remote data source
│   └── repository/             # ExchangeRateRepositoryImpl with offline fallback
├── domain/
│   ├── model/                  # Domain models (CurrencyType, ExchangeRate, ConversionResult)
│   ├── repository/             # Repository interfaces
│   └── usecase/                # Business logic (GetRatesUseCase, CalculateExchangeUseCase)
└── presentation/
    ├── ui/
    │   ├── components/         # Modular UI components (TopBar, Selector, Card, Chips, Banner)
    │   └── CalculatorScreen.kt # Main Composable screen
    └── viewmodel/              # CalculatorViewModel and CalculatorUiState
```

---

## Tech Stack

- Language: Kotlin 2.1
- UI Framework: Jetpack Compose with Material 3
- Architecture: Clean Architecture + MVI/StateFlow pattern
- Networking: Ktor Client 3.x (OkHttp engine, Content Negotiation, Kotlinx Serialization)
- Local Cache: AndroidX DataStore Preferences
- Asynchronous Programming: Kotlin Coroutines & StateFlow
- Unit Testing: JUnit 4

---

## Security & Privacy

This repository includes strict `.gitignore` configurations to protect personal and environment-specific data:

- Machine paths and Android SDK locations (`local.properties`) are never committed.
- Android Studio user settings, device hardware identifiers, and workspace metadata (`.idea/`) are completely excluded.
- Keystores, signing certificates (`*.jks`, `*.keystore`), and credentials are restricted from version control.

---

## Getting Started

### Prerequisites

- Android Studio Meerkat (2024.3+) or newer
- JDK 17 or higher
- Android SDK Platform API 36/37
- Gradle 9.6+ (bundled with the repository wrapper)

### Build and Run

1. Clone the repository:
   ```bash
   git clone https://github.com/<your-username>/AnChange.git
   cd AnChange
   ```

2. Open the project in Android Studio.

3. Build the debug APK via command line:
   ```bash
   ./gradlew assembleDebug
   ```

4. Run unit tests:
   ```bash
   ./gradlew testDebugUnitTest
   ```

---

## License

This project is open source and available under the [MIT License](LICENSE).
