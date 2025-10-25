# EightRP Launcher

## Descripción
EightRP Launcher es una aplicación diseñada para facilitar la instalación y gestión de mods para juegos. Proporciona una interfaz de usuario intuitiva y herramientas para descargar, instalar y configurar mods de manera eficiente.

## Estructura del Proyecto
El proyecto está organizado de la siguiente manera:

```
eightrp-launcher
├── app
│   ├── src
│   │   └── main
│   │       ├── AndroidManifest.xml
│   │       ├── java
│   │       │   └── com
│   │       │       └── eightrp
│   │       │           └── launcher
│   │       │               ├── MainActivity.kt
│   │       │               ├── LauncherActivity.kt
│   │       │               ├── NetworkUtils.kt
│   │       │               ├── ZipUtils.kt
│   │       │               ├── ModInstaller.kt
│   │       │               ├── ApkInstaller.kt
│   │       │               ├── InstallActivity.kt
│   │       │               └── StartActivity.kt
│   │       └── res
│   │           ├── layout
│   │           │   ├── activity_main.xml
│   │           │   ├── activity_install.xml
│   │           │   └── activity_start.xml
│   │           ├── values
│   │           │   ├── strings.xml
│   │           │   ├── colors.xml
│   │           │   └── styles.xml
│   │           └── menu
│   │               └── main_menu.xml
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── gradle
│   └── wrapper
│       └── gradle-wrapper.properties
├── .gitignore
├── LICENSE
└── README.md
```

## Funcionalidades
- **Instalación de Mods**: Permite a los usuarios descargar e instalar mods de manera sencilla.
- **Selección de Jugador**: Los usuarios pueden seleccionar su nombre de jugador y conectarse a un servidor.
- **Interfaz de Usuario**: Diseño intuitivo que mejora la experiencia del usuario.

## Requisitos
- Android Studio
- SDK de Android

## Cómo Contribuir
1. Haz un fork del repositorio.
2. Crea una nueva rama (`git checkout -b feature/nueva-funcionalidad`).
3. Realiza tus cambios y haz commit (`git commit -m 'Añadir nueva funcionalidad'`).
4. Envía un pull request.

## Licencia
Este proyecto está bajo la Licencia MIT. Consulta el archivo LICENSE para más detalles.