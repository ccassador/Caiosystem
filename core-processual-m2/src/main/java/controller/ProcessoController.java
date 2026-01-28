package com.legalsystem.core.controller;

import com.legalsystem.core.model.ProcessoDTO;
import com.legalsystem.core.model.ProcessoEntity;
import com.legalsystem.core.repository.ProcessoRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/processos")
public class ProcessoController {

    private final ProcessoRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();

    public ProcessoController(ProcessoRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/capturar")
    public String capturar(@RequestBody ProcessoDTO dto) {
        String urlIA = "http://localhost:8082/api/v1/ia/analisar?numero=" +
                dto.numero() + "&sigiloso=" + dto.sigiloso() + "&tipo=" + dto.tipo();
        String analiseIA = restTemplate.getForObject(urlIA, String.class);

        ProcessoEntity entidade = new ProcessoEntity();
        entidade.setNumero(dto.numero());
        entidade.setTipo(dto.tipo());
        entidade.setSigiloso(dto.sigiloso());
        entidade.setAnaliseIA(analiseIA);

        repository.save(entidade);
        return "Processo salvo com sucesso!\n" + analiseIA;
    }

    @GetMapping("/dashboard")
    public List<ProcessoEntity> dashboardUrgencia() {
        // Filtra processos registrados na última semana para o dashboard
        return repository.findByDataCriacaoAfter(LocalDate.now().minusDays(7));
    }
} // Chave que encerra a classe (estava faltando)