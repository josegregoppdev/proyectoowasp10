# AGENTS.md — Pruebas OWASP

## Stack
- Java 21
- Spring Boot 3.4.4
- Maven
- Spring Web, Spring Validation

## Comandos
- `mvn spring-boot:run` — iniciar app
- `mvn test` — ejecutar tests
- `mvn clean compile` — compilar

## Estructura
```
src/main/java/com/pruebasowasp/
  PruebasOwaspApplication.java   ← entry point
src/main/resources/
  application.properties         ← configuración
src/test/java/com/pruebasowasp/
  PruebasOwaspApplicationTests.java
pom.xml
```

## Convenciones
- Paquete base: `com.pruebasowasp`
- Puerto: `8080`
- Controladores en `controller/`, servicios en `service/`, repos en `repository/`, DTOs en `dto/`
- Seguir principios OWASP: validar inputs, evitar información sensible en respuestas, usar HTTPS, parametrizar queries
