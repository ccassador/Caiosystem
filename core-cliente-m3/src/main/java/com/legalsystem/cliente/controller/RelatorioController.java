package com.legalsystem.cliente.controller;

import com.legalsystem.cliente.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/relatorios")
public class RelatorioController {

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping("/inadimplencia")
    public List<Map<String, Object>> buscarInadimplentes() {
        return clienteRepository.findAll().stream().map(cliente -> {
            Map<String, Object> report = new HashMap<>();
            report.put("cliente", cliente.getNome());

            // Lógica para Documentos Pendentes
            boolean temDocumentos = !cliente.getDocumentos().isEmpty(); // Requer @OneToMany na Entity
            report.put("documentacao", temDocumentos ? "OK" : "PENDENTE (Sem Procuração/Contrato)");

            // Lógica para Financeiro Pendente
            boolean temPagamentoPendente = cliente.getFinanceiro().stream()
                    .anyMatch(f -> "PENDENTE".equals(f.getStatus()));
            report.put("financeiro", temPagamentoPendente ? "INADIMPLENTE" : "EM DIA");

            return report;
        }).collect(Collectors.toList());
    }
}