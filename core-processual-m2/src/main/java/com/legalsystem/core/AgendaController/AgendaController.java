package com.legalsystem.core.controller;

import com.legalsystem.core.model.CompromissoEntity;
import com.legalsystem.core.repository.CompromissoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/agenda")
public class AgendaController {

    @Autowired
    private CompromissoRepository repository;

    @GetMapping("/meus-prazos")
    public List<CompromissoEntity> listarPorColaborador(@RequestParam String colaborador) {
        // Busca na tabela 'compromissos' todos os registros do Dr_Caio, por exemplo
        return repository.findByColaboradorResponsavel(colaborador);
    }
}