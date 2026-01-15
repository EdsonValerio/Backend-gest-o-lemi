package com.lemi.gestao.service;

import com.lemi.gestao.dto.ConsumptionDTO;
import com.lemi.gestao.model.Product;
import com.lemi.gestao.model.StaffConsumption;
import com.lemi.gestao.model.User;
import com.lemi.gestao.repository.ProductRepository;
import com.lemi.gestao.repository.StaffConsumptionRepository;
import com.lemi.gestao.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StaffConsumptionService {

    @Autowired
    private StaffConsumptionRepository consumptionRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    public List<StaffConsumption> findAll() {
        return consumptionRepository.findAll();
    }

    // Buscar consumos de um usuário específico
    public List<StaffConsumption> findByUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return consumptionRepository.findByUser(user);
    }

    @Transactional // <--- ISSO É CRUCIAL: Garante que tudo acontece ou nada acontece
    public StaffConsumption registerConsumption(ConsumptionDTO dto, String username) {
        // 1. Achar o Usuário (pelo token)
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        // 2. Achar o Produto
        Product product = productRepository.findById(dto.productId())
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        // 3. Validar Estoque
        if (product.getCurrentStock() < dto.quantity()) {
            throw new RuntimeException("Estoque insuficiente para o produto: " + product.getName());
        }

        // 4. Baixar Estoque (Regra de Negócio)
        product.setCurrentStock(product.getCurrentStock() - dto.quantity());
        productRepository.save(product); // Atualiza o produto com novo estoque

        // 5. Salvar o Consumo
        StaffConsumption consumption = new StaffConsumption();
        consumption.setUser(user);
        consumption.setProduct(product);
        consumption.setQuantity(dto.quantity());
        consumption.setDate(LocalDateTime.now());

        return consumptionRepository.save(consumption);
    }
}