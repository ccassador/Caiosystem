package com.legalsystem.core.model;

public record ProcessoDTO(
        String numero,
        String tribunal,
        String status,
        boolean sigiloso,
        String tipo // "CIVEL" ou "PENAL"
) {}