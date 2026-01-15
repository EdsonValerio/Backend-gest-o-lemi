package com.lemi.gestao.service;

import com.lemi.gestao.model.User;
import com.lemi.gestao.model.UserRole;
import com.lemi.gestao.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder; // Importante para criptografia
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository  userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // Injete o encoder que criamos na config

    public User registerUser(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Este usuário já existe!");
        }

        // A MÁGICA ACONTECE AQUI:
        // Pega a senha "123", transforma em "$2a$10$EixZA...", e salva o hash
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);

        return userRepository.save(user);
    }
}