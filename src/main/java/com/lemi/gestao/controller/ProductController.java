package com.lemi.gestao.controller;

import com.lemi.gestao.model.Product;
import com.lemi.gestao.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
// @CrossOrigin removido pois já configuramos o WebConfig global, lembra?
public class ProductController {

    @Autowired
    private ProductService service; // Injetamos o Service, não mais o Repository

    @GetMapping
    public ResponseEntity<List<Product>> listar() {
        return ResponseEntity.ok(service.findAll());
    }

    @PostMapping
    public ResponseEntity<Product> salvar(@RequestBody Product product) {
        return ResponseEntity.ok(service.save(product));
    }

    // NOVA ROTA: Editar
    @PutMapping("/{id}")
    public ResponseEntity<Product> atualizar(@PathVariable Long id, @RequestBody Product product) {
        return ResponseEntity.ok(service.update(id, product));
    }

    // NOVA ROTA: Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); // Retorna 204 (Sucesso sem conteúdo)
    }
}