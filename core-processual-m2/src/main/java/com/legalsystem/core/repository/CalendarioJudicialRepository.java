package com.legalsystem.core.repository;

import com.legalsystem.core.model.CalendarioJudicialEntity; // ADICIONE ESTA LINHA
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface CalendarioJudicialRepository extends JpaRepository<CalendarioJudicialEntity, Long> {
    List<CalendarioJudicialEntity> findByDataFeriadoBetween(LocalDate start, LocalDate end);
}