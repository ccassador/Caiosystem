package com.legalsystem.core.repository;

import com.legalsystem.core.model.CompromissoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CompromissoRepository extends JpaRepository<CompromissoEntity, Long> {
    // Busca todos os prazos de um colaborador específico para a agenda
    List<CompromissoEntity> findByColaboradorResponsavel(String colaborador);
}