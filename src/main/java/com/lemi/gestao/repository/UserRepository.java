package com.lemi.gestao.repository;

import com.lemi.gestao.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // CORREÇÃO: Mudamos de findByLogin para findByUsername
    // O Spring vai buscar automaticamente pela coluna 'username' no banco
    Optional<User> findByUsername(String username);

}