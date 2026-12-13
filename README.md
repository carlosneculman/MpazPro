# MPAZ PRO 3.º

Plataforma móvil de apoyo didáctico y seguimiento del aprendizaje para 3.º básico de la Escuela Escritora Marcela Paz (San Bernardo). Está desarrollada en Kotlin y Jetpack Compose.

**Contenido:** [Contexto](#1-contexto) · [Solución](#2-solución) · [Perfiles](#3-perfiles) · [Arquitectura](#4-arquitectura) · [Persistencia](#5-persistencia) · [Backend y API externa](#6-backend-y-api-externa) · [Instalación](#7-instalación-y-ejecución) · [Pruebas](#8-pruebas) · [APK firmado](#9-apk-firmado) · [Permisos y seguridad](#10-permisos-y-seguridad) · [Limitaciones](#11-limitaciones-y-mejoras-futuras)

## 1. Contexto

Las actividades de consolidación de contenidos se realizan principalmente en papel. La revisión manual dispersa los datos, lo que provoca:

- Falta de trazabilidad inmediata del nivel de logro por Objetivo de Aprendizaje (OA).
- Dificultad para identificar qué contenidos necesitan refuerzo.
- Dificultad para adaptar instrucciones y materiales al ritmo de cada estudiante.

## 2. Solución

La app reúne contenidos, actividades, recompensas coleccionables y avance del estudiante en una interfaz pensada para educación básica. Incluye una unidad por asignatura, vinculada a OA del Currículum Nacional: Lenguaje y Comunicación, Matemática, Ciencias Naturales, e Historia, Geografía y Ciencias Sociales.

## 3. Perfiles

**Estudiante**
- Avanza por lecciones que se desbloquean en orden, con animación y corrección inmediata.
- Escucha el audio de apoyo de la clase (pausar, adelantar, retroceder).
- Gana medallas Pokémon y las revisa en la vitrina de su perfil.
- Cambia su foto (cámara o galería), activa recordatorios y ajusta la app: mascota, colores, temas, tamaño de letra, lector de voz y *Toca y escucha*.

**Todos los perfiles**
- Cierran sesión desde el perfil.
- Pueden **eliminar su cuenta** desde el perfil, con confirmación previa. Se borran el perfil, la foto, las medallas, los ajustes y el avance guardado en el dispositivo.

**Docente**
- Gestiona las lecciones de las cuatro asignaturas: OA, título, descripción e instrucciones.
- Sube audios desde el teléfono para cada lección, con vista previa.
- Revisa y valida el informe pedagógico.

**Jefatura UTP**
- Revisa solicitudes de los docentes y las filtra por asignatura.
- Escucha el audio adjunto y aprueba el OA o solicita cambios.

## 4. Arquitectura

La app sigue el patrón MVVM: las pantallas dibujan y envían eventos, los ViewModel validan y exponen el estado con `StateFlow`, y los repositorios deciden de dónde salen los datos.

```
app/src/main/java/cl/duoc/mpazpro/
├── ui/          pantallas, componentes, ajustes, navegación y tema
├── viewmodel/   lógica de presentación
├── data/        repositorios
│   ├── local/   Room (entidades, DAO y base de datos)
│   └── remote/  Retrofit (API propia y PokeAPI)
├── domain/      modelos y reglas de validación y avance
├── model/       modelo de Pokémon
└── nativo/      cámara, galería, audio, notificaciones y lector de voz
```

MVVM está aplicado en autenticación, perfil, lecciones, medallas y UTP. Las pantallas de docente y ajustes todavía no usan ViewModel.

**Tecnologías:** Kotlin 2.2.10, Jetpack Compose, Material 3, Navigation Compose, Room 2.7.1 (KSP), Retrofit 2 con Gson, OkHttp, Coil, JUnit y MockK.

## 5. Persistencia

| Dato | Dónde se guarda |
| :--- | :--- |
| Avance de lecciones | Room, tabla `progreso_leccion` (solo en el dispositivo) |
| Ajustes | Room, tabla `ajustes_usuario`, y sincronización con el servidor |
| Sesión | SharedPreferences |
| Medallas y foto de perfil | Servidor (PostgreSQL) |
| Audios del docente | Almacenamiento del dispositivo |

La base local está en la versión 2; la migración desde la versión 1 conserva los ajustes.

## 6. Backend y API externa

El backend es una API REST en Node.js y Express con PostgreSQL, desplegada en AWS EC2. Se reutiliza el de otra asignatura, con autorización del docente.

- Repositorio: [backend-eltarugo](https://github.com/crisHermA02/backend-eltarugo)
- Documentación interactiva (Swagger): `http://54.234.154.115:3000/api-docs`

| Método | Ruta | Uso en la app |
| :--- | :--- | :--- |
| `POST` | `/api/auth/login` | Iniciar sesión |
| `POST` | `/api/auth/registro` | Crear cuenta |
| `GET` | `/api/medallas/{id_user}` | Listar medallas |
| `POST` | `/api/medallas/desbloquear` | Guardar una medalla |
| `POST` | `/api/user-img` | Guardar la foto de perfil |
| `GET` | `/api/user-img/{id_user}` | Obtener la foto de perfil |
| `GET` | `/api/usuarios/{id_user}/ajustes` | Obtener ajustes |
| `PUT` | `/api/usuarios/{id_user}/ajustes` | Guardar ajustes |
| `DELETE` | `/api/usuarios/{id_user}` | Eliminar la cuenta (requiere token) |

### Autenticación con token (JWT)

1. Al iniciar sesión, el servidor devuelve un token JWT con vigencia de 2 horas.
2. La app lo guarda en la sesión (`SharedPreferences`).
3. Un interceptor de OkHttp (`RetrofitClient` en `data/remote/Api.kt`) agrega `Authorization: Bearer <token>` a cada petición. El encabezado se oculta en el log.
4. Si el servidor responde `401` a una petición que llevaba token (sesión vencida), la app cierra la sesión y vuelve al inicio de sesión.

Las cuentas de demostración usan un token local que **nunca se envía** al servidor.

### Eliminar cuenta

`DELETE /api/usuarios/{id_user}` solo la puede ejecutar el propio usuario o un administrador. El servidor borra el usuario y sus datos asociados en una sola transacción; si algo falla, no se borra nada. Responde `403` si el token es de otro usuario, `404` si la cuenta ya no existe y `409` si tiene pedidos en el historial.

Las imágenes y datos de las recompensas vienen de [PokeAPI](https://pokeapi.co/). Si falla, la app entrega una recompensa de respaldo.

## 7. Instalación y ejecución

### Requisitos
- Android Studio compatible con Android Gradle Plugin 9.3.3.
- JDK 21 para Gradle.
- Android SDK 37.1 para compilar.
- Emulador o dispositivo con Android 9 (API 28) o superior.
- Conexión a internet y el backend encendido.

### Pasos
1. Clonar el repositorio: `git clone https://github.com/carlosneculman/MpazPro.git`
2. Abrirlo en Android Studio y esperar la sincronización de Gradle.
3. Si el servidor cambió de dirección, actualizar `BASE_URL` en `data/remote/Api.kt`.
4. Ejecutar la configuración `app` en el emulador o dispositivo.

Para usar un backend propio, seguir las instrucciones de su repositorio y aplicar los scripts de la carpeta `database/`.

### Cuentas de demostración

Funcionan sin registrarse, con la contraseña `123456`:

| Perfil | Correo |
| :--- | :--- |
| Estudiante | `estudiante@mpaz.cl` |
| Docente | `docente@mpaz.cl` |
| UTP | `utp@mpaz.cl` |

Son cuentas locales: el guardado de medallas o fotos en el servidor puede fallar y **no se pueden eliminar**. Para probar el servidor, el token o la eliminación de cuenta, crear una cuenta nueva.

## 8. Pruebas

```bash
./gradlew testDebugUnitTest
```

En Windows: `gradlew.bat testDebugUnitTest`. Las pruebas cubren validaciones, avance de lecciones y los ViewModel de inicio de sesión, registro, aprendizaje y lecciones. El repositorio se reemplaza con MockK, así que no necesitan red ni emulador. El reporte queda en `app/build/reports/tests/testDebugUnitTest/index.html`.

## 9. APK firmado

1. Crear un almacén de claves (`.jks`), por ejemplo desde *Build > Generate Signed App Bundle / APK*.
2. Crear `keystore.properties` en la raíz del proyecto:

```properties
storeFile=ruta/al/archivo.jks
storePassword=...
keyAlias=...
keyPassword=...
```

3. Para publicar una versión nueva, subir `versionCode` y `versionName` en `app/build.gradle.kts`. Si el número no aumenta, Android no lo instala como actualización.
4. Ejecutar `./gradlew assembleRelease`. El APK queda en `app/build/outputs/apk/release/app-release.apk`.
5. Verificar la firma con `apksigner verify --verbose app-release.apk` (viene en `build-tools` del Android SDK).

Para actualizar una app ya instalada hay que firmar con el **mismo** `.jks`; guarda una copia segura, porque si se pierde no se pueden publicar actualizaciones.

El `.jks` y `keystore.properties` están en `.gitignore` y no se deben subir.

## 10. Permisos y seguridad

- `INTERNET`: comunicación con las APIs.
- `POST_NOTIFICATIONS`: se solicita solo al activar los recordatorios (Android 13 o superior).
- La cámara se usa a través de la app del sistema y la galería a través del selector de Android, sin permisos adicionales.
- Las contraseñas no se guardan en el dispositivo: se envían al iniciar sesión y el servidor las almacena con `bcrypt`.
- Solo se guarda el token de la sesión, y se borra al cerrar sesión o al eliminar la cuenta.
