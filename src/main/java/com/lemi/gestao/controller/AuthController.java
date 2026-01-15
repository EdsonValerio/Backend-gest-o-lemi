package com.lemi.gestao.controller;

import com.lemi.gestao.dto.LoginDTO;
import com.lemi.gestao.dto.ResponseDTO;
import com.lemi.gestao.model.User;
import com.lemi.gestao.model.UserRole;
import com.lemi.gestao.repository.UserRepository;
import com.lemi.gestao.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth") // Sugiro manter apenas /auth para simplificar
@CrossOrigin(origins = "*") // Permite que o Angular acesse
public class AuthController {

    @Autowired
    private UserRepository repository;

    @Autowired
    private TokenService tokenService; // Injete o serviço novo

    @Autowired
    private PasswordEncoder passwordEncoder; // Injete o encoder

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dados) {
        Optional<User> userOpt = repository.findByUsername(dados.username());

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (passwordEncoder.matches(dados.password(), user.getPassword())) {
                String token = tokenService.generateToken(user);

                String role = user.getRole().name();

                return ResponseEntity.ok(new ResponseDTO(user.getName(), token, role));
            }
        }
        return ResponseEntity.status(401).body("Usuário ou senha inválidos");
    }

    // --- REGISTER (CADASTRO) ---
    // Você precisa disso para criar o primeiro usuário no banco!
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User newUser) {
        // Verifica se já existe
        if (repository.findByUsername(newUser.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Usuário já existe!");
        }

        // Define role padrão se vier nula
        if (newUser.getRole() == null) {
            newUser.setRole(UserRole.USER);
        }

        // Criptografa a senha antes de salvar
        String encryptedPassword = passwordEncoder.encode(newUser.getPassword());
        newUser.setPassword(encryptedPassword);

        // Salva
        User savedUser = repository.save(newUser);
        return ResponseEntity.ok(savedUser);
    }
}