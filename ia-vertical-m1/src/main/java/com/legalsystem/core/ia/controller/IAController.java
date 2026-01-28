package com.legalsystem.core.ia.controller;

import com.legalsystem.core.ia.service.IAProcessualService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ia") // Verifique se este prefixo está correto
public class IAController {

    private final IAProcessualService iaService;

    public IAController(IAProcessualService iaService) {
        this.iaService = iaService;
    }

    // O erro 404 pode estar aqui: verifique se o nome é 'analisar'
    @GetMapping("/analisar")
    public String solicitarAnalise(
            @RequestParam String numero,
            @RequestParam boolean sigiloso,
            @RequestParam String tipo) {
        return iaService.analisarProcesso(numero, sigiloso, tipo);
    }
}