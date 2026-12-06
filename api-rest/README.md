# API REST – Gestión Veterinaria (UD6)

Ampliación del proyecto UD2. La aplicación JavaFX original se mantiene y esta API se ejecuta como un proyecto Spring Boot independiente dentro de `api-rest/`.

## Requisitos
- JDK 25.
- Maven 3.9+ (o Maven Wrapper, si se incorpora).
- MySQL 8.3 o compatible.
- Base de datos `proyecto_ud2` creada y con registros. Ejecutar previamente `../Proyecto_UD2_MySQL.sql` únicamente si aún no existe y está vacía.

## Preparación
Desde esta carpeta (`api-rest`), configura las variables de entorno:

**PowerShell**
```powershell
$env:DB_USER="root"
$env:DB_PASSWORD="TU_CONTRASEÑA"
```

**Ubuntu**
```bash
export DB_USER="root"
read -rsp "Contraseña MySQL: " DB_PASSWORD; export DB_PASSWORD; echo
```

Opcionalmente, define `DB_URL` si MySQL no está en `localhost:3306`. La configuración usa `ddl-auto=validate`: Hibernate comprueba el esquema existente y no crea ni elimina tablas.

Arrancar:
```bash
mvn spring-boot:run
```

URL base: `http://localhost:8080/gestion-veterinaria`

## Recursos y operaciones

Cada recurso ofrece GET (todos), POST (crear), GET/{id}, PUT/{id} y DELETE/{id}.

| Tabla | Ruta |
|---|---|
| Cliente | `/cliente` |
| Mascota | `/mascota` |
| Consulta | `/consulta` |

Ejemplos completos:
- `GET /gestion-veterinaria/cliente`
- `POST /gestion-veterinaria/cliente`
- `GET /gestion-veterinaria/cliente/1`
- `PUT /gestion-veterinaria/cliente/1`
- `DELETE /gestion-veterinaria/cliente/1`

Sustituye `cliente` por `mascota` o `consulta` para el resto de rutas.

## Ejemplos de cuerpos JSON

### POST Cliente
```json
{
  "dniNif": "12345678Z",
  "nombre": "Ana",
  "apellidos": "García López",
  "telefono": "+34600111222",
  "direccion": "Calle Mayor 10",
  "email": "ana@example.com"
}
```

### POST Mascota
```json
{
  "clienteId": 1,
  "nombre": "Toby",
  "raza": "Labrador",
  "fechaNacimiento": "2021-05-10",
  "fechaDefuncion": null,
  "numChip": "CHIP-UD6-001",
  "peso": 18.50,
  "estado": "Buen estado"
}
```

### POST Consulta
```json
{
  "clienteId": 1,
  "mascotaId": 1,
  "idVeterinario": 1,
  "fecha": "2026-12-10T10:30:00",
  "nota": "Revisión general",
  "estado": "Pendiente"
}
```

En Mascota y Consulta, las referencias se indican mediante los campos clienteId y mascotaId, con identificadores de registros que ya existan. La mascota indicada en una consulta debe pertenecer al cliente indicado. Los valores permitidos para estado son `Pendiente`, `Asistida` y `No asistida`.

## Respuestas HTTP
- `200 OK`: consulta o actualización correcta.
- `201 Created`: registro creado.
- `204 No Content`: eliminación correcta.
- `400 Bad Request`: JSON o datos no válidos.
- `404 Not Found`: identificador inexistente.
- `409 Conflict`: duplicados o restricciones de integridad (por ejemplo, claves foráneas).
- `500 Internal Server Error`: error inesperado.

Los errores devuelven un JSON con fecha, código HTTP, descripción y mensaje.

## Relaciones y recursividad JSON
Se utilizan `@JsonManagedReference` y `@JsonBackReference` con nombres distintos para las relaciones Cliente–Mascota, Cliente–Consulta y Mascota–Consulta. La referencia administrada se serializa y la referencia inversa se omite, evitando ciclos infinitos al convertir entidades relacionadas a JSON.

## Postman
Se incluye la colección `postman/Proyecto-UD2-API-REST.postman_collection.json`. Importa el archivo en Postman y define la variable de colección `baseUrl` como `http://localhost:8080/gestion-veterinaria`. Antes de probar POST/PUT/DELETE, comprueba los datos e identificadores existentes en tu base de datos. Ejecuta las pruebas en un entorno de desarrollo: DELETE elimina realmente registros.

## Estado de las pruebas
La implementación y los ejemplos quedan preparados, pero las pruebas reales deben ejecutarse con la base de datos del equipo. No se declaran como superadas hasta disponer de las respuestas de Postman y verificar la ejecución local.
