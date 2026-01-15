package com.lemi.gestao.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(name = "current_stock", nullable = false)
    private Integer currentStock;

    @Column(name = "min_stock", nullable = false)
    private Integer minStock;

    @Column(name = "unit_price")
    private BigDecimal unitPrice;

    // Relacionamento com Categoria (Criaremos a classe Category depois)
    // Por enquanto pode comentar ou deixar como ID simples se preferir
    // @ManyToOne
    // @JoinColumn(name = "category_id")
    // private Category category;
}