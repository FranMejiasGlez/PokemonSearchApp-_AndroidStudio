# Pokemon Search App - Android Studio

Una aplicación de búsqueda de Pokémon nativa para Android, desarrollada en Kotlin usando Android Studio.

## Características

- 🔍 **Búsqueda por nombre** - Busca cualquier Pokémon por su nombre
- 📊 **Estadísticas completas** - Visualiza HP, Ataque, Defensa, Sp. Atk, Sp. Def y Velocidad
- 🎨 **Colores por tipo** - El fondo de la tarjeta cambia según el tipo del Pokémon
- 📱 **Diseño Material** - Interfaz moderna siguiendo Material Design

## Tecnologías utilizadas

- **Kotlin** - Lenguaje de programación principal
- **Retrofit** - Cliente HTTP para consumir la PokeAPI
- **Glide** - Carga y caché de imágenes
- **Coroutines** - Programación asíncrona
- **ViewBinding** - Vinculación de vistas
- **Material Components** - Componentes de UI

## Requisitos

- Android Studio Hedgehog | 2023.1.1 o superior
- Android SDK 34
- Kotlin 1.9.22
- Dispositivo o emulador con Android 7.0 (API 24) o superior

## Instalación

1. Clona o descarga el proyecto
2. Abre Android Studio
3. Selecciona "Open" y navega hasta la carpeta del proyecto
4. Espera a que Gradle sincronice las dependencias
5. Conecta un dispositivo o inicia un emulador
6. Haz clic en "Run" (▶️)

## Estructura del proyecto

```
app/
├── src/main/
│   ├── java/com/example/pokemonsearchapp/
│   │   ├── MainActivity.kt          # Actividad principal
│   │   ├── model/
│   │   │   └── Pokemon.kt           # Modelos de datos
│   │   └── network/
│   │       ├── PokeApiService.kt    # Interface de la API
│   │       └── RetrofitClient.kt    # Cliente Retrofit
│   └── res/
│       ├── layout/
│       │   └── activity_main.xml    # Layout principal
│       ├── drawable/                 # Recursos gráficos
│       └── values/                   # Colores, strings, themes
```

## API

Esta aplicación utiliza la [PokeAPI](https://pokeapi.co/) para obtener información de los Pokémon.

## Capturas de pantalla

La aplicación muestra:
- Campo de búsqueda con botón
- Tarjeta del Pokémon con:
  - Imagen oficial
  - Nombre e ID
  - Tipos
  - Altura y peso
  - Barras de estadísticas

## Uso

1. Escribe el nombre de un Pokémon en el campo de búsqueda (ej: "pikachu", "charizard")
2. Presiona "Buscar" o la tecla Enter
3. Verás la información completa del Pokémon

## Autor

Desarrollado como proyecto educativo de Android.

## Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.
