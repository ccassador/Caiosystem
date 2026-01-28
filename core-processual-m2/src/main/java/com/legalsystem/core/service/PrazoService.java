package com.legalsystem.core.service;

import com.legalsystem.core.model.CalendarioJudicialEntity;
import com.legalsystem.core.model.CompromissoEntity;
import com.legalsystem.core.repository.CalendarioJudicialRepository;
import com.legalsystem.core.repository.CompromissoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PrazoService {

    @Autowired
    private CalendarioJudicialRepository calendarioRepository;

    @Autowired
    private CompromissoRepository compromissoRepository;

    public LocalDate calcularESalvarPrazo(LocalDate dataInicial, int dias, String tipoRegra, String colaborador, Long clienteId) {
        LocalDate dataFinal = calcularPrazo(dataInicial, dias, tipoRegra);

        CompromissoEntity compromisso = new CompromissoEntity();
        compromisso.setTitulo("Prazo " + tipoRegra.toUpperCase());
        compromisso.setDataPrazo(dataFinal);
        compromisso.setColaboradorResponsavel(colaborador);
        compromisso.setClienteId(clienteId);
        compromisso.setStatus("PENDENTE");

        compromissoRepository.save(compromisso);

        return dataFinal;
    }

    public LocalDate calcularPrazo(LocalDate dataInicial, int dias, String tipoRegra) {
        List<LocalDate> feriados = calendarioRepository.findAll().stream()
                .map(CalendarioJudicialEntity::getDataFeriado)
                .collect(Collectors.toList());

        LocalDate dataFinal = dataInicial;

        if ("CIVEL".equalsIgnoreCase(tipoRegra)) {
            int contagem = 0;
            while (contagem < dias) {
                dataFinal = dataFinal.plusDays(1);
                if (isDiaUtil(dataFinal, feriados)) {
                    contagem++;
                }
            }
        } else {
            dataFinal = dataFinal.plusDays(dias);
            while (!isDiaUtil(dataFinal, feriados)) {
                dataFinal = dataFinal.plusDays(1);
            }
        }
        return dataFinal;
    }

    private boolean isDiaUtil(LocalDate data, List<LocalDate> feriados) {
        DayOfWeek d = data.getDayOfWeek();
        return d != DayOfWeek.SATURDAY && d != DayOfWeek.SUNDAY && !feriados.contains(data);
    }
} // <--- ESTA É A CHAVE QUE PROVAVELMENTE ESTAVA FALTANDO