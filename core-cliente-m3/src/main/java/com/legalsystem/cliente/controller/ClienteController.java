package com.legalsystem.cliente.controller;

import com.legalsystem.cliente.model.ClienteEntity;
import com.legalsystem.cliente.repository.ClienteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    private final ClienteRepository repository;

    public ClienteController(ClienteRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/cadastrar")
    public ClienteEntity cadastrar(@RequestBody ClienteEntity cliente) {
        return repository.save(cliente);
    }

    @GetMapping("/listar")
    public List<ClienteEntity> listar() {
        return repository.findAll();
    }
}