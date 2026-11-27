# Employee Service

Microservicio REST para la gestión de empleados.

## Tecnologías

- Java 17
- Spring Boot 2.7 (Web, Data JPA, Validation, Security, Actuator)
- H2 (por defecto) / MySQL (perfil `mysql`)
- springdoc-openapi (Swagger UI)
- Gradle, Docker y GitHub Actions

## Estructura

```
src/main/java/org/example/test
├── config        # Seguridad, OpenAPI y log de peticiones
├── constant      # Constantes de rutas, formatos y validaciones
├── controller    # Endpoints REST
├── dto           # Objetos de entrada y salida del API
├── exception     # Excepciones propias y manejador global
├── mapper        # Conversión entre entidad y DTOs
├── model         # Entidad JPA
├── repository    # Acceso a datos
└── service       # Lógica de negocio
```

## Requisitos

- JDK 17
- Docker (opcional)

## Ejecución local

```bash
./gradlew bootRun
```

En Windows: `gradlew.bat bootRun`.

La aplicación queda disponible en `http://localhost:8080` usando una base H2 en memoria.

### Credenciales

El API usa autenticación HTTP Basic. Las credenciales se leen de variables de entorno:

| Variable       | Valor por defecto |
|----------------|-------------------|
| `API_USERNAME` | `admin`           |
| `API_PASSWORD` | `admin`           |

> Los valores por defecto son solo para desarrollo local.

### Con MySQL

```bash
export DB_URL=jdbc:mysql://localhost:3306/employees
export DB_USERNAME=employees
export DB_PASSWORD=employees
./gradlew bootRun --args='--spring.profiles.active=mysql'
```

## Ejecución con Docker

Levanta la aplicación junto con MySQL:

```bash
docker compose up --build
```

Solo la imagen de la aplicación (usa H2):

```bash
docker build -t employee-service .
docker run -p 8080:8080 employee-service
```

## Endpoints

| Método | Ruta                             | Descripción                                 | Respuesta       |
|--------|----------------------------------|---------------------------------------------|-----------------|
| GET    | `/employees`                     | Lista todos los empleados                   | 200             |
| GET    | `/employees/{id}`                | Obtiene un empleado por id                  | 200, 404        |
| POST   | `/employees`                     | Crea uno o varios empleados                 | 201, 400        |
| PUT    | `/employees/{id}`                | Actualiza todos o algunos campos            | 200, 400, 404   |
| DELETE | `/employees/{id}`                | Elimina un empleado                         | 204, 404        |
| GET    | `/employees/search?name={name}`  | Búsqueda parcial por nombre o apellidos     | 200, 400        |

Sin credenciales válidas, todos los endpoints de `/employees` responden `401`.

### Ejemplo de alta

`POST /employees` acepta un objeto o un arreglo de objetos:

```json
[
  {
    "firstName": "Juan",
    "middleName": "Carlos",
    "paternalLastName": "Pérez",
    "maternalLastName": "López",
    "age": 34,
    "sex": "MALE",
    "birthDate": "15-03-1990",
    "position": "Backend Developer"
  }
]
```

- `middleName`, `maternalLastName` y `active` son opcionales (`active` es `true` por defecto).
- `birthDate` usa el formato `dd-MM-yyyy`.
- `sex` acepta `MALE` o `FEMALE`.
- `createdAt` se genera automáticamente.

### Ejemplo de error

```json
{
  "timestamp": "27-11-2026 08:07:50",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/employees",
  "details": [
    "create.requests[0].age must be between 18 and 100",
    "create.requests[0].firstName must contain only letters and spaces"
  ]
}
```

## Documentación del API

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- Colección de Postman: `postman/employee-service.postman_collection.json`

## Health check

```
GET http://localhost:8080/actuator/health
```

## Logs

La configuración de logs está en `src/main/resources/application.yml`. Cada petición registra método, ruta,
cliente y headers; los headers `Authorization` y `Cookie` se enmascaran.

## CI

El pipeline de GitHub Actions (`.github/workflows/ci.yml`) compila el proyecto, construye la imagen Docker y
la analiza con Trivy.

## Flujo de ramas

Se sigue Git Flow:

- `main`: versiones estables.
- `develop`: integración.
- `feature/*`: nuevas funcionalidades, se integran a `develop`.
- `release/*` y `hotfix/*`: preparación de versiones y correcciones urgentes.
