package com.legalsystem.core.controller;

import com.legalsystem.core.model.CalendarioJudicialEntity;
import com.legalsystem.core.repository.CalendarioJudicialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/calendario")
public class CalendarioController {

    @Autowired
    private CalendarioJudicialRepository repository;

    @PostMapping("/cadastrar")
    public CalendarioJudicialEntity cadastrar(@RequestBody CalendarioJudicialEntity feriado) {
        return repository.save(feriado);
    }
}