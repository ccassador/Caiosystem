package com.legalsystem.core.controller;

import com.legalsystem.core.service.PrazoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/prazos")
public class PrazoController {

    @Autowired
    private PrazoService prazoService;

    @GetMapping("/calcular-e-agendar")
    public Map<String, Object> calcularEAgendar(
            @RequestParam String dataInicial,
            @RequestParam int dias,
            @RequestParam String tipoRegra,
            @RequestParam String colaborador,
            @RequestParam Long clienteId) {

        LocalDate inicio = LocalDate.parse(dataInicial);

        // Chama o novo método que calcula e salva na CompromissoEntity
        LocalDate dataFinal = prazoService.calcularESalvarPrazo(inicio, dias, tipoRegra, colaborador, clienteId);

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("status", "SUCESSO");
        resposta.put("mensagem", "Prazo gravado na agenda do colaborador");
        resposta.put("dataFinal", dataFinal);
        resposta.put("responsavel", colaborador);

        return resposta;
    }
}