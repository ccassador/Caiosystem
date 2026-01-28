package com.legalsystem.cliente.controller;

import com.legalsystem.cliente.model.FinanceiroEntity;
import com.legalsystem.cliente.repository.FinanceiroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/financeiro")
public class FinanceiroController {

    @Autowired
    private FinanceiroRepository repository;

    @PostMapping("/lancar")
    public FinanceiroEntity lancar(@RequestBody FinanceiroEntity financeiro) {
        return repository.save(financeiro);
    }
}