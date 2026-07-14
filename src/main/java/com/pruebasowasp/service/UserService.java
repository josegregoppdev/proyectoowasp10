package com.pruebasowasp.service;

import com.pruebasowasp.entity.User;
import com.pruebasowasp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> listarTodos() {
        return userRepository.findAll();
    }

    public Optional<User> buscarPorId(Long id) {
        return userRepository.findById(id);
    }

    public User guardar(User user) {
        return userRepository.save(user);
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
