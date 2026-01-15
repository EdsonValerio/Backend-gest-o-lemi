package com.lemi.gestao.dto;
// O Front vai receber: { "name": "...", "token": "ey..." }
public record ResponseDTO(String name, String token, String role) { }