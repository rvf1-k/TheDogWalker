# 🐕 The Dog Walker

Proyecto **educativo** de Android para practicar:

- **Navigation 3** (la nueva librería de navegación para Compose, con back stack propio).
- **Arquitectura MVVM** con `ViewModel` y estado de UI inmutable.
- **Jetpack Compose** + Material 3.

La app simula un servicio de paseo de perros: se listan los perros a cargo, se consulta el detalle de cada uno y se gestiona el estado de sus paseos.

> Este proyecto es de aprendizaje; no está pensado para producción.

## Estructura

```
net.iessochoa.sergiocontreras.thedogwalker
├── data/        DogRepository        → fuente de datos (en memoria)
├── model/       Dog                  → modelo de dominio
└── ui/
    ├── DogWalkerApp.kt               → raíz de la app, Scaffold y navegación
    ├── DogWalkerViewModel.kt         → lógica de presentación (MVVM)
    ├── DogWalkerUiState.kt           → estado de la UI
    ├── screens/                      → DogListScreen, DogDetailScreen
    ├── components/                   → DogCard, StatusIcon, StatusIconRow
    └── theme/                        → Color, Type, Theme
```

## Arquitectura (MVVM)

```
Repository ──► ViewModel ──► UiState ──► Composables (Screens)
                  ▲                            │
                  └──────── eventos ───────────┘
```

- La **UI** solo observa el `UiState` y emite eventos.
- El **ViewModel** transforma datos del repositorio en estado.
- El **Repository** es la única fuente de datos.

## Requisitos

| Herramienta | Versión |
|---|---|
| Android Studio | Reciente (con soporte para AGP 9.x) |
| Android Gradle Plugin | 9.5.0 |
| Gradle | 9.6.0 |
| Kotlin | 2.2.21 |
| JDK | 17 o superior |
| minSdk / targetSdk | 26 / 36 |

AGP 9 incluye Kotlin integrado, por lo que ya no se aplica el plugin `org.jetbrains.kotlin.android`. El plugin de Compose (`org.jetbrains.kotlin.plugin.compose`) sigue siendo necesario.

## Ejecutar

1. Abre el proyecto en Android Studio.
2. En `Settings > Build Tools > Gradle`, selecciona un JDK compatible como *Gradle JDK*.
3. Sincroniza y ejecuta en un emulador o dispositivo.

Desde terminal:

```bash
./gradlew assembleDebug
```

## Objetivos de aprendizaje

- [ ] Definir rutas tipadas como claves de navegación.
- [ ] Gestionar el back stack con Navigation 3.
- [ ] Pasar argumentos entre pantallas (lista → detalle).
- [ ] Separar estado y eventos con MVVM.
- [ ] Construir componentes reutilizables en Compose.

## Autor

Sergio Contreras — IES Sochoa
