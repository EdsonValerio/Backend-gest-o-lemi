package com.lemi.gestao.model;

import jakarta.persistence.*;
import lombok.Data; // Se estiver usando Lombok
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "users") // Nome exato da tabela no SQL
@Data // Faz Getters, Setters, HashCode, etc (Lombok)
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String username; // Antigo email/login

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING) // Salva como texto ("ADMIN", "USER") no banco
    @Column(nullable = false)
    private UserRole role;
}