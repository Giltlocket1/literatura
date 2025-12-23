# Aplicación de Gestión de Libros

Aplicación de consola desarrollada en Java con Spring Boot y PostgreSQL para gestionar libros y autores utilizando la API de Gutendex.

## Características

- 🔍 **Buscar libros por título**: Busca libros en la API de Gutendex y los guarda en la base de datos
- 📚 **Listar libros registrados**: Muestra todos los libros almacenados en la base de datos
- 👤 **Listar autores registrados**: Muestra todos los autores únicos registrados
- 📅 **Listar autores vivos en un año**: Filtra autores que estaban vivos en un año específico
- 🌍 **Listar libros por idioma**: Filtra libros por código de idioma (ES, EN, FR, PT, etc.)

## Tecnologías

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **PostgreSQL**
- **WebClient** (para consumir la API de Gutendex)
- **Maven**

## Requisitos Previos

- Java 17 o superior
- Maven 3.6+
- PostgreSQL 12+ (o cambiar a H2 en memoria)
- Conexión a Internet (para consumir la API de Gutendex)

## Configuración

1. Clona el repositorio:
```bash
git clone <url-del-repositorio>
cd demo
```

2. Configura la base de datos PostgreSQL:
   - Crea una base de datos: `CREATE DATABASE libros_db;`
   - Ajusta las credenciales en `src/main/resources/application.properties` si es necesario

3. Configuración actual en `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/libros_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

## Ejecución

```bash
mvn spring-boot:run
```

La aplicación iniciará y mostrará un menú interactivo en la consola.

## Estructura del Proyecto

```
demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── config/          # Configuración de WebClient
│   │   │   ├── console/         # Menú de consola
│   │   │   ├── dto/             # DTOs para la API de Gutendex
│   │   │   ├── model/           # Entidades JPA (Book, Author)
│   │   │   ├── repository/      # Repositorios JPA
│   │   │   ├── service/         # Lógica de negocio
│   │   │   └── Main.java        # Clase principal
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## API Utilizada

- **Gutendex**: https://gutendex.com
  - API pública que proporciona acceso al catálogo de Project Gutenberg

## Funcionalidades Detalladas

### 1. Buscar libro por título
- El usuario ingresa el título del libro
- La aplicación busca en la API de Gutendex
- Si encuentra el libro, lo guarda en la base de datos
- Valida que el libro no exista previamente (evita duplicados)
- Muestra mensaje de error si el libro no se encuentra

### 2. Listar libros registrados
- Muestra todos los libros con:
  - Título
  - Autor(es)
  - Idioma(s)
  - Número de descargas

### 3. Listar autores registrados
- Muestra todos los autores únicos
- Incluye años de nacimiento y muerte si están disponibles

### 4. Listar autores vivos en un año
- El usuario ingresa un año
- Muestra todos los autores que estaban vivos en ese año

### 5. Listar libros por idioma
- El usuario ingresa un código de idioma (ES, EN, FR, PT, etc.)
- Muestra todos los libros disponibles en ese idioma

## Validaciones

- ✅ Evita duplicados: No permite insertar el mismo libro dos veces
- ✅ Manejo de errores: Muestra mensajes claros cuando el libro no se encuentra
- ✅ Validación de entrada: Verifica que los campos no estén vacíos

## Autor

Desarrollado como parte de un desafío de programación.

## Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

