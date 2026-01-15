package com.lemi.gestao.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity; // Importante para respostas HTTP corretas
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin(origins = "*") // Libera para o Angular
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    @GetMapping
    public List<Funcionario> listar() {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<Funcionario> cadastrar(@RequestBody Funcionario funcionario) {
        // Agora chamamos o SERVICE, que tem a lógica de criar o usuário
        Funcionario novoFuncionario = service.cadastrar(funcionario);
        return ResponseEntity.ok(novoFuncionario);
    }
}