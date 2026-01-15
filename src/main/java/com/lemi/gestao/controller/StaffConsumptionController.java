package com.lemi.gestao.controller;

import com.lemi.gestao.dto.ConsumptionDTO;
import com.lemi.gestao.model.StaffConsumption;
import com.lemi.gestao.service.StaffConsumptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/consumo")
// @CrossOrigin já está global no WebConfig
public class StaffConsumptionController {

    @Autowired
    private StaffConsumptionService service;

    @GetMapping
    public ResponseEntity<List<StaffConsumption>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // Endpoint para ver MEUS consumos
    @GetMapping("/meus")
    public ResponseEntity<List<StaffConsumption>> listMyConsumptions(Principal principal) {
        return ResponseEntity.ok(service.findByUser(principal.getName()));
    }

    @PostMapping
    public ResponseEntity<StaffConsumption> register(@RequestBody ConsumptionDTO dto, Principal principal) {
        // principal.getName() retorna o username do token (ex: "admin")
        return ResponseEntity.ok(service.registerConsumption(dto, principal.getName()));
    }
}