<div align="center">
  <img width="250" height="250" alt="logoRedondoSF" src="https://github.com/user-attachments/assets/136ba8fd-979e-472a-b830-1d36f3df09f3" />
 
  <p><strong>Juega – Aprende – Supérate</strong></p>
</div>

---

Aplicación móvil nativa para Android en **Kotlin**, **Jetpack Compose** y **Material Design 3** para repasar los fundamentos de Kotlin mediante microaprendizaje, gamificación y retroalimentación inmediata.


## 🎮 Mecánica del juego

### Niveles progresivos
1. **Básico:** sintaxis esencial, `val` y `var`, tipos básicos, `if` como expresión, `when`, bucles, rangos y funciones sencillas.
2. **Intermedio:** *null-safety*, colecciones, clases especiales (`data class`, `sealed class`, `object`) y POO.
3. **Avanzado:** funciones de orden superior, *lambdas*, funciones de alcance (`let`, `apply`, `also`, `run`, `with`), propiedades delegadas (`by lazy`) y corrutinas (`launch`, `async`, `await`).

Los niveles avanzados se desbloquean al superar la puntuación mínima del nivel anterior.

### 📚  Formatos de tarjeta (3 opciones)
- **Pregunta conceptual:** reglas y comportamientos del lenguaje.
- **Lectura o completar código:** fragmentos en tipografía monoespaciada.
- **Reto rápido:** preguntas ágiles de sintaxis o concepto.

### Flujo de partida y puntuación
- **Perfil y nivel:** registro o selección de jugador y elección de nivel desbloqueado desde la pantalla principal.
- **Respuesta:** 3 opciones; al pulsar una se bloquean las demás para evitar dobles toques.
- **Acierto (+10 pts):** confirmación en verde, suma de puntos y siguiente reto.
- **Fallo (-5 pts):** confirmación en rojo, resta de puntos y explicación breve antes de avanzar.
- **Marcador en vivo:** puntuación acumulada y progreso de la ronda en tiempo real.
- **Cierre y Ranking Top 10:** resumen de aciertos, fallos y puntuación total, guardado de resultados y tabla Top 10 con el Top 3 destacado.

## 🛠️ Stack tecnológico

| Capa | Tecnología | Uso en K-Reto |
| :--- | :--- | :--- |
| Lenguaje | Kotlin | Desarrollo principal y seguridad frente a nulos |
| Interfaz | Jetpack Compose + Material 3 | Pantallas reactivas, tarjetas, botones y barras de progreso |
| Arquitectura | MVVM | Separación de UI, estado (`StateFlow`) y datos con corrutinas |
| Autenticación | Firebase Authentication | Registro, inicio de sesión y control de nombres duplicados |
| Base de datos | Cloud Firestore | Perfiles, XP, desbloqueo de niveles y ranking en tiempo real |
| Contenido local | JSON en `assets` | Banco de preguntas y explicaciones sin consumo de datos |
| Entorno | Android Studio (Gradle) | Compilación, depuración y ejecución |

## Arquitectura y estructura del proyecto

```text
UI (Jetpack Compose) ──► ViewModel (StateFlow / Corrutinas) ──► Repositorios
                                                                   ├── Firebase Auth + Firestore
                                                                   └── JSON Local (assets)
```
### 🗂️ Estructura de carpetas del proyecto (Android / Kotlin-Jetpack Compose)

```text
k-reto/
├── app/
│   ├── google-services.json
│   ├── build.gradle.kts
│   └── src/
│       └── main/
│           ├── assets/
│           │   ├── retos_basico.json
│           │   ├── retos_intermedio.json
│           │   └── retos_avanzado.json
│           ├── res/
│           │   ├── drawable/          # logokreto.webp e iconos (candado, podio)
│           │   └── values/            # strings.xml (ES/EN), colores y temas M3
│           └── java/com/mimera/k_reto/
│               ├── MainActivity.kt
│               ├── modelo/            # Data classes: Jugador, Nivel, Reto, ResultadoRonda, EntradaRanking
│               ├── datos/
│               │   ├── local/         # Lectura de JSON en assets
│               │   ├── remoto/        # Firebase Auth y Cloud Firestore
│               │   └── repositorio/   # Repositorios de autenticación, retos, progreso y ranking
│               ├── viewmodel/         # ViewModels con StateFlow y corrutinas
│               └── ui/
│                   ├── navegacion/    # Rutas y flujo de navegación
│                   ├── pantallas/     # CargaScreen, jugador, inicio, niveles, juego, resumen, ranking
│                   ├── componentes/   # Tarjeta de reto, opciones, barra de progreso, feedback
│                   └── tema/          # Colores, tipografía y tema Material 3
└── README.md
```
### 📅 Planificación y gestión
* Control de versiones: Git y GitHub con commits descriptivos por funcionalidad.

* Metodología: adaptación individual de Scrum en 4 sprints con tablero de Trello (Backlog, Análisis, Diseño UI/BBDD, Desarrollo, Pruebas, Despliegue, Finalizado).

* Prototipado: diseño de pantallas y flujos en Figma.

### Instalación y ejecución
* Clona el repositorio:

```Bash
git clone [https://github.com/](https://github.com/)<usuario>/<repositorio>.git
```
* Abre el proyecto en Android Studio.

* Coloca google-services.json dentro de app/ si vas a usar Firebase Authentication y Cloud Firestore.

* Espera a que termine la sincronización de Gradle y ejecuta en emulador o dispositivo (Run > Run 'app').

---
<div align="center">

###  **Proyecto Intermodular - Grado Superior DAM (Desarrollo de Aplicaciones Multiplataforma)**

**Autora:** Miriam Mendieta.-  

<p align="center">
  <img src="https://github.com/user-attachments/assets/aa00116b-82be-4a59-9d8b-49728fc7a95b" alt="LogoMiriam" width="100" height="100" />
</p>
</div>
