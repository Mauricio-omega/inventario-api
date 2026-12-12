# Inventario API — Gestión de Stock y Productos

API RESTful desarrollada en **Java 21** y **Spring Boot** para la gestión de catálogo e inventario comercial, con persistencia relacional en **PostgreSQL**, autenticación *stateless* mediante **JWT**, documentación interactiva con **OpenAPI/Swagger** y pruebas unitarias automatizadas.

## Stack Tecnológico

* **Lenguaje:** Java 21 LTS (`Records`, `Streams`, `Optional`, `BigDecimal`)
* **Framework:** Spring Boot 3 (Spring Web, Spring Data JPA, Spring Security, Bean Validation)
* **Base de Datos:** PostgreSQL 16 (contenedorizada con Docker Compose)
* **Seguridad:** Autenticación *Stateless* con JSON Web Tokens (JJWT) y encriptación BCrypt
* **Testing:** JUnit 5 y Mockito
* **Documentación:** Springdoc OpenAPI / Swagger UI
* **Gestión de Dependencias:** Maven

## Arquitectura del Proyecto

El proyecto sigue una arquitectura en capas con separación estricta de responsabilidades e inyección de dependencias por constructor:

```text
src/main/java/inventario_api/
├── controller/   # Endpoints REST, códigos de estado HTTP y validación de entrada (@Valid)
├── dto/          # Contratos inmutables de entrada y salida (Records) desacoplados de la BD
├── entity/       # Entidades JPA mapeadas a PostgreSQL
├── exception/    # Excepciones de negocio y manejo global de errores (@RestControllerAdvice)
├── repository/   # Interfaces de acceso a datos con Spring Data JPA
├── security/     # Configuración de Spring Security, filtro JWT y generación de tokens
└── service/      # Lógica de negocio y control transaccional (@Transactional)