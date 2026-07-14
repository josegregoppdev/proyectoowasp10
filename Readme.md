# Pruebas OWASP

Sistema para aprender y aplicar principios OWASP en desarrollo de aplicaciones con Spring Boot.

## Stack

- Java 21, Spring Boot 3.4.4, Maven
- Spring Web, Validation, Data JPA, Security, Thymeleaf
- MySQL 8, Lombok, DevTools (solo desarrollo)

## Inicio rápido

```bash
mvn spring-boot:run
```

Usuarios por defecto:
- **admin** / `admin123` — rol admin
- **user** / `user123` — rol userComun

Login en `http://localhost:8080/login`

## Perfiles

| Perfil | Cómo activarlo | Secure cookie | DevTools |
|---|---|---|---|
| `dev` | `mvn spring-boot:run` (por defecto) | false | Sí |
| `prod` | `-Dspring-boot.run.profiles=prod` | true | No |

## Estructura del proyecto

```
src/main/java/com/pruebasowasp/
  config/        → SecurityConfig, DataInitializer
  entity/        → User (JPA)
  repository/    → UserRepository
  service/       → UserService, CustomUserDetailsService, UserPrincipal
  controller/    → UserController, LoginController
src/main/resources/
  templates/     → login.html, user/list.html, user/form.html
```

## Seguridad implementada

- BCrypt para contraseñas
- Login personalizado con roles (admin / userComun)
- Cookies HttpOnly + SameSite=Strict
- Session timeout: 2 minutos de inactividad
- Session fixation protegido, 1 sesión máxima por usuario
- CRUD protegido por roles (solo admin elimina)

## Recursos

- [OWASP Top 10](https://owasp.org/www-project-top-ten/)
- [Spring Security](https://spring.io/projects/spring-security)
