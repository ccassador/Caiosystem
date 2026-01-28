package com.legalsystem.cliente.repository;

import com.legalsystem.cliente.model.FinanceiroEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FinanceiroRepository extends JpaRepository<FinanceiroEntity, Long> {
}