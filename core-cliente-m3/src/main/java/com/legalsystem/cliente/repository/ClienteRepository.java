package com.legalsystem.cliente.repository;

import com.legalsystem.cliente.model.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {
    // O JpaRepository já traz os métodos save, findAll e findById prontos
}