# Biblioteca API REST

---

## Caso propuesto

Se necesita un sistema para una biblioteca que permita registrar autores y los libros que han escrito, pudiendo consultar, agregar, editar y eliminar tanto autores como libros.

---

## ¿De qué trata?

API REST en Java puro con base de datos MySQL para gestionar libros y autores con operaciones de crear, consultar, actualizar y eliminar (CRUD).

Tablas en la base de datos:
- **autores** — id, nombre, nacionalidad
- **libros** — id, titulo, anio, autor_id

---

## Requisitos

- JDK 11 o superior
- MySQL corriendo en localhost
- El archivo `mysql-connector-j-9.6.0.jar` en la carpeta `lib/`

---

## Configuración

1. Ejecutar el archivo `biblioteca.sql` en MySQL Workbench para crear la base de datos
2. En `src/db/Conexion.java` cambiar la contraseña de MySQL:
```java
private static final String PASSWORD = "tu_contraseña";
```

---

## Compilar y ejecutar

```bash
javac -cp "lib/mysql-connector-j-9.6.0.jar" -d out Main.java src/db/Conexion.java src/models/Autor.java src/models/Libro.java src/dao/AutorDAO.java src/dao/LibroDAO.java src/handlers/AutorHandler.java src/handlers/LibroHandler.java

java -cp "out;lib/mysql-connector-j-9.6.0.jar" Main
```

El servidor corre en `http://localhost:8080`

---

## Endpoints

| Método | URL | Descripción |
|--------|-----|-------------|
| GET | /autores | Lista todos los autores |
| GET | /autores/{id} | Busca un autor |
| POST | /autores | Crea un autor |
| PUT | /autores/{id} | Actualiza un autor |
| DELETE | /autores/{id} | Elimina un autor |
| GET | /libros | Lista todos los libros |
| GET | /libros/{id} | Busca un libro |
| POST | /libros | Crea un libro |
| PUT | /libros/{id} | Actualiza un libro |
| DELETE | /libros/{id} | Elimina un libro |

---

## Ejemplo de uso en Postman

Crear autor:
```json
POST http://localhost:8080/autores
{"nombre":"Gabriel García Márquez","nacionalidad":"Colombiana"}
```

Crear libro:
```json
POST http://localhost:8080/libros
{"titulo":"Cien años de soledad","anio":1967,"autorId":1}
```
