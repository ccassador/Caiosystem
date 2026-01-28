package com.legalsystem.cliente.controller;

import com.legalsystem.cliente.model.DocumentoEntity;
import com.legalsystem.cliente.repository.DocumentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/documentos")
public class DocumentoController {

    @Autowired
    private DocumentoRepository repository;

    @PostMapping("/vincular")
    public DocumentoEntity vincular(@RequestBody DocumentoEntity documento) {
        // Este método salva o documento vinculado ao ID do cliente
        return repository.save(documento);
    }
}