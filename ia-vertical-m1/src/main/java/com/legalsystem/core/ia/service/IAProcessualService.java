package com.legalsystem.core.ia.service;

import org.springframework.stereotype.Service;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Set;

@Service
public class IAProcessualService {

    // Simulação de lista de feriados nacionais 2026
    private final Set<LocalDate> feriados = Set.of(
            LocalDate.of(2026, 1, 1),   // Confraternização Universal
            LocalDate.of(2026, 2, 16),  // Carnaval
            LocalDate.of(2026, 2, 17),  // Carnaval
            LocalDate.of(2026, 4, 3)    // Sexta-feira Santa
    );

    public String analisarProcesso(String numero, boolean sigiloso, String tipo) {
        LocalDate disponibilizacao = LocalDate.now();
        LocalDate inicioPrazo = disponibilizacao.plusDays(1);

        // Garante que o início do prazo seja um dia útil
        while (isFimDeSemanaOuFeriado(inicioPrazo)) {
            inicioPrazo = inicioPrazo.plusDays(1);
        }

        LocalDate dataFatal = "PENAL".equalsIgnoreCase(tipo)
                ? inicioPrazo.plusDays(5)
                : adicionarDiasUteis(inicioPrazo, 15);

        return String.format("Regra: %s. Prazo Fatal: %s",
                tipo, dataFatal.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }

    private LocalDate adicionarDiasUteis(LocalDate data, int dias) {
        LocalDate resultado = data;
        int adicionados = 0;
        while (adicionados < dias) {
            resultado = resultado.plusDays(1);
            if (!isFimDeSemanaOuFeriado(resultado)) {
                adicionados++;
            }
        }
        return resultado;
    }

    private boolean isFimDeSemanaOuFeriado(LocalDate data) {
        return data.getDayOfWeek() == DayOfWeek.SATURDAY ||
                data.getDayOfWeek() == DayOfWeek.SUNDAY ||
                feriados.contains(data);
    }
}