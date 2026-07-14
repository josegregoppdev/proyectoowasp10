package com.pruebasowasp.config;

import com.pruebasowasp.entity.User;
import com.pruebasowasp.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            log.info("Ya existen usuarios en la BD, se omite la inicialización");
            return;
        }

        log.info("Creando usuarios por defecto...");

        User admin = new User();
        admin.setNombre("Administrador");
        admin.setUsername("admin");
        admin.setEmail("admin@pruebasowasp.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole("admin");
        admin.setActivo(true);
        userRepository.save(admin);
        log.info("Admin creado: admin / admin123");

        User user = new User();
        user.setNombre("Usuario Comun");
        user.setUsername("user");
        user.setEmail("user@pruebasowasp.com");
        user.setPassword(passwordEncoder.encode("user123"));
        user.setRole("userComun");
        user.setActivo(true);
        userRepository.save(user);
        log.info("Usuario creado: user / user123");
    }
}
