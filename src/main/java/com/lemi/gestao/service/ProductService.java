package com.lemi.gestao.service;

import com.lemi.gestao.model.Product;
import com.lemi.gestao.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product save(Product product) {
        // Aqui no futuro podemos validar se já existe produto com mesmo nome
        return repository.save(product);
    }

    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    // Método de Atualização (PUT)
    public Product update(Long id, Product updatedProduct) {
        return repository.findById(id)
                .map(existingProduct -> {
                    // Atualizamos apenas os campos permitidos
                    existingProduct.setName(updatedProduct.getName());
                    existingProduct.setDescription(updatedProduct.getDescription());
                    existingProduct.setUnitPrice(updatedProduct.getUnitPrice());
                    existingProduct.setCurrentStock(updatedProduct.getCurrentStock());
                    existingProduct.setMinStock(updatedProduct.getMinStock());
                    return repository.save(existingProduct);
                })
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    // Método de Exclusão (DELETE)
    public void delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Produto não encontrado para exclusão");
        }
    }
}