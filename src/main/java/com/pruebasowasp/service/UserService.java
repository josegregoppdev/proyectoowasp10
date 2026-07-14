package com.pruebasowasp.service;

import com.pruebasowasp.entity.User;
import com.pruebasowasp.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> listarTodos() {
        return userRepository.findAll();
    }

    public Optional<User> buscarPorId(Long id) {
        return userRepository.findById(id);
    }

    public User guardar(User user) {
        if (user.getId() == null) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return userRepository.save(user);
    }

    public User actualizar(User dbUser, User formUser) {
        dbUser.setNombre(formUser.getNombre());
        dbUser.setUsername(formUser.getUsername());
        dbUser.setEmail(formUser.getEmail());
        dbUser.setRole(formUser.getRole());
        dbUser.setActivo(formUser.getActivo());
        if (formUser.getPassword() != null && !formUser.getPassword().isBlank()) {
            dbUser.setPassword(passwordEncoder.encode(formUser.getPassword()));
        }
        return userRepository.save(dbUser);
    }

    public void eliminar(Long id) {
        userRepository.deleteById(id);
    }

    public boolean usernameYaExiste(String username) {
        return userRepository.existsByUsername(username);
    }

    public boolean emailYaExiste(String email) {
        return userRepository.existsByEmail(email);
    }
}
