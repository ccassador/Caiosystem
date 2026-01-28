package com.legalsystem.core.repository;

import com.legalsystem.core.model.ProcessoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ProcessoRepository extends JpaRepository<ProcessoEntity, Long> {
    // O nome do método DEVE conter o nome do campo da Entity (dataCriacao)
    List<ProcessoEntity> findByDataCriacaoAfter(LocalDate data);
}