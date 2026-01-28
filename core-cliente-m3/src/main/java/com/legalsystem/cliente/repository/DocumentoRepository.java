package com.legalsystem.cliente.repository;

import com.legalsystem.cliente.model.DocumentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentoRepository extends JpaRepository<DocumentoEntity, Long> {
    // Aqui o Spring já cria automaticamente os comandos de INSERT e SELECT
}