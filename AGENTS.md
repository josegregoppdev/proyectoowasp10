# AGENTS.md — Pruebas OWASP

## Stack
- Java 21
- Spring Boot 3.4.4
- Maven
- Spring Web, Spring Validation, Spring Data JPA, Thymeleaf, Spring Security
- Lombok, DevTools (solo desarrollo)
- MySQL 8

## Comandos
- `mvn spring-boot:run` — iniciar app (perfil dev por defecto)
- `mvn spring-boot:run -Dspring-boot.run.profiles=prod` — iniciar con perfil producción
- `mvn test` — ejecutar tests
- `mvn clean compile` — compilar
- `mvn package` — empaquetar (DevTools se excluye automáticamente)

## Estructura
```
src/main/java/com/pruebasowasp/
  PruebasOwaspApplication.java   ← entry point
  config/
    SecurityConfig.java           ← configuración Spring Security
    DataInitializer.java          ← carga usuarios por defecto
  entity/User.java               ← entidad JPA (password, role)
  repository/UserRepository.java ← repositorio JPA
  service/
    UserService.java             ← lógica de negocio
    CustomUserDetailsService.java ← UserDetailsService para autenticación
    UserPrincipal.java           ← implementa UserDetails (separa lógica de seguridad de la entidad)
  controller/
    UserController.java          ← controlador MVC usuarios
    LoginController.java         ← controlador login
src/main/resources/
  application.properties         ← configuración base (DB, JPA, cookies)
  application-dev.properties     ← perfil desarrollo (DevTools, Secure=false)
  application-prod.properties    ← perfil producción (Secure=true)
  templates/
    login.html                   ← página de login personalizada
    user/
      list.html                  ← listado de usuarios
      form.html                  ← formulario crear/editar
src/test/java/com/pruebasowasp/
  PruebasOwaspApplicationTests.java
pom.xml
```

## Usuarios por defecto (DataInitializer)
- **admin** / `admin123` — rol `admin`
- **user** / `user123` — rol `userComun`

Se crean automáticamente al iniciar si la tabla está vacía.

## Base de datos
- Nombre: `owasptop10a1`
- User: `root`
- Password en `application.properties`
- JPA ddl-auto=update (las tablas se crean automáticamente)

## Seguridad
- **BCrypt** para hashear contraseñas (PasswordEncoder bean)
- **Roles**: `admin` y `userComun` (mapeados como `ROLE_admin` / `ROLE_userComun`)
- **Login**: personalizado en `/login` con formulario propio
- **Logout**: en `/logout`
- Rutas protegidas: `/users/**` requiere autenticación y rol `admin` o `userComun`
- Solo `admin` puede eliminar usuarios (`/users/eliminar/**`)
- CustomUserDetailsService implementa `UserDetailsService` para autenticación contra BD
- Contraseña se hashea al crear usuario y al actualizar si se proporciona una nueva
- **Cookies de sesión**: HttpOnly=true, SameSite=Strict, Secure=true (producción) / false (desarrollo)
- **Session timeout**: 120 segundos (2 minutos) de inactividad
- **Redirección por sesión expirada**: `/login?expired` con mensaje informativo
- **Protección contra Session Fixation**: `sessionFixation().migrateSession()`
- **Máximo 1 sesión por usuario**: si inicia sesión en otro lado, la anterior se invalida
- **Logout**: invalida sesión y elimina cookie `JSESSIONID`
- **Perfiles**: `dev` activo por defecto (via `spring.profiles.active=dev`)

## Convenciones
- Paquete base: `com.pruebasowasp`
- Puerto: `8080`
- Controladores en `controller/`, servicios en `service/`, repos en `repository/`, entidades en `entity/`, DTOs en `dto/`, config en `config/`
- Seguir principios OWASP: validar inputs, evitar información sensible en respuestas, parametrizar queries, escape en templates, contraseñas hasheadas con BCrypt
