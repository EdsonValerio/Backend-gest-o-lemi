package com.lemi.gestao.repository;

import com.lemi.gestao.model.Product; // Mude para a classe certa
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}