# Guía para agentes de IA en el proyecto T02

## Arquitectura general
- Proyecto Java Spring Boot, estructura estándar: `src/main/java/com/tutoria/T02/`.
- Componentes principales:
  - `controllers/`: Controladores REST, gestionan las rutas HTTP y respuestas.
  - `models/`: Modelos de datos, por ejemplo `Estudiantemodel` y `ResponseModel`.
  - `repositories/`: Interfaces para acceso a datos, usan Spring Data JPA.
  - `services/`: Lógica de negocio, orquestan operaciones entre repositorios y controladores.
- Flujo típico: Controlador → Servicio → Repositorio → Modelo.

## Workflows críticos
- Compilación: Usar `./gradlew build` o `gradlew.bat build` en Windows.
- Ejecución: `./gradlew bootRun` o `gradlew.bat bootRun`.
- Pruebas: `./gradlew test`.
- Configuración principal en `build.gradle` y `application.properties`.

## Convenciones y patrones
- Los controladores devuelven respuestas usando `ResponseEntity` y modelos personalizados (`ResponseModel`).
- Los servicios retornan tipos simples o modelos, nunca ResponseModel directamente (ver ejemplo en `Estudianteservice.java`).
- Los repositorios extienden interfaces de Spring Data JPA.
- Los modelos deben tener constructores, getters y setters explícitos.
- Los errores se manejan con try/catch en servicios, devolviendo valores simples (boolean, null) y registrando el error en consola.

## Integraciones y dependencias
- Spring Boot y Spring Data JPA son las dependencias principales.
- No se detectan integraciones externas (APIs, microservicios) fuera de la base de datos.
- Configuración de base de datos en `application.properties`.

## Ejemplos clave
- Controlador: `Estudiantecontroller.java` muestra cómo recibir y responder peticiones HTTP.
- Servicio: `Estudianteservice.java` ejemplifica la lógica de negocio y manejo de errores.
- Modelo de respuesta: `ResponseModel.java` define la estructura estándar para respuestas personalizadas.

## Recomendaciones para agentes
- Mantener la estructura de paquetes y convenciones de nombres.
- Al agregar nuevos endpoints, seguir el patrón Controlador → Servicio → Repositorio.
- Validar tipos de retorno y manejo de errores según los ejemplos existentes.
- Actualizar `build.gradle` y `application.properties` si se agregan dependencias o configuraciones.

---
¿Hay alguna sección que requiera más detalle o información específica sobre flujos, convenciones o integración?