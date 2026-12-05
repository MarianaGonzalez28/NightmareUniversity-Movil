# Nightmare University: App móvil

Aplicación móvil de Android para el videojuego **Nightmare University**, un juego de computadora de dos niveles. Desde la app se puede conocer la historia del juego, ver el ranking de puntajes y conocer al equipo de desarrollo.

## Tecnologías

- **Lenguaje:** Kotlin
- **Interfaz:** Jetpack Compose (Material 3)
- **Navegación:** Navigation Compose
- **Arquitectura de pantallas:** ViewModel + StateFlow
- **Base de datos del juego:** Firebase (los puntajes finales los guarda el videojuego)
- **Versión mínima de Android:** 10 (API 29)

## Pantallas

| Pantalla | Descripción |
|---|---|
| Iniciar sesión / Registro | Acceso a la app, con opción de ver u ocultar la contraseña |
| Inicio | Portada, información del juego, Top 3 y equipo de desarrollo |
| Historia | Relato de los dos niveles con su ilustración |
| Ranking | Podio y lista del puntaje general (Nivel 1 + Nivel 2) |
| Perfil | Datos de la cuenta y cierre de sesión |

## Estructura del proyecto

    app/src/main/java/com/mariana/nightmareuniversity/
    ├── components/     Componentes reutilizables (botones, tarjetas, barra inferior, equipo)
    ├── data/           Datos de la app (ranking, historia, equipo, sesión)
    ├── navigation/     Rutas y barra de navegación
    ├── presentation/   Pantallas: auth, home, story, ranking, profile
    └── ui/theme/       Colores y tema oscuro de la app

## Cómo ejecutarla

1. Clona el repositorio.
2. Ábrelo con Android Studio.
3. Espera a que Gradle sincronice y ejecuta la app en un emulador o en un celular.

## Estado del proyecto

- [x] Diseño de todas las pantallas
- [x] Navegación entre pantallas
- [x] Sección del equipo de desarrollo
- [ ] Conexión del ranking con la base de datos en Firebase (actualmente usa datos de ejemplo)
- [ ] Inicio de sesión y registro con almacenamiento real (actualmente simulado)

## Descargar el APK

[Pega aquí el enlace de la sección Releases cuando esté listo]

## Proyecto relacionado

Versión web (PWA): https://github.com/MarianaGonzalez28/NightmareUniversity

## Equipo de desarrollo

| Integrante | Rol |
|---|---|
| Emiliano Chávez Manriquez | Programador principal / Desarrollador |
| Hector Manuel Real Jaimes | Segundo programador / Desarrollador |
| Victor Hugo Gaona Tapia | Diseñador gráfico / Ilustrador |
| Mariana Edith González Ponce | Programadora web y móvil |
