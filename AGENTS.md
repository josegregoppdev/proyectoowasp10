# AGENTS.md — Pruebas OWASP

## Stack
- Java 21
- Spring Boot 3.4.4
- Maven
- Spring Web, Spring Validation, Spring Data JPA, Thymeleaf
- MySQL 8

## Comandos
- `mvn spring-boot:run` — iniciar app
- `mvn test` — ejecutar tests
- `mvn clean compile` — compilar

## Estructura
```
src/main/java/com/pruebasowasp/
  PruebasOwaspApplication.java   ← entry point
  entity/User.java               ← entidad JPA
  repository/UserRepository.java ← repositorio JPA
  service/UserService.java       ← lógica de negocio
  controller/UserController.java ← controlador MVC
src/main/resources/
  application.properties         ← configuración (DB, JPA)
  templates/user/
    list.html                    ← listado de usuarios
    form.html                    ← formulario crear/editar
src/test/java/com/pruebasowasp/
  PruebasOwaspApplicationTests.java
pom.xml
```

## Base de datos
- Nombre: `owasptop10a1`
- User: `root`
- Password en `application.properties`
- JPA ddl-auto=update (las tablas se crean automáticamente)

## Convenciones
- Paquete base: `com.pruebasowasp`
- Puerto: `8080`
- Controladores en `controller/`, servicios en `service/`, repos en `repository/`, entidades en `entity/`, DTOs en `dto/`
- Seguir principios OWASP: validar inputs, evitar información sensible en respuestas, parametrizar queries, escape en templates
