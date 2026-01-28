package com.legalsystem.core.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "compromissos")
public class CompromissoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo; // Ex: "Prazo Contestação"
    private String descricao;
    private LocalDate dataPrazo;
    private String colaboradorResponsavel;
    private Long clienteId; // Vínculo com o M3 (ex: ID do Joaquim)

    @Column(name = "data_registro")
    private LocalDateTime dataRegistro = LocalDateTime.now();

    private String status; // Ex: "PENDENTE", "CONCLUIDO"

    // Getters e Setters (Use Alt + Insert no IntelliJ)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public LocalDate getDataPrazo() { return dataPrazo; }
    public void setDataPrazo(LocalDate dataPrazo) { this.dataPrazo = dataPrazo; }
    public String getColaboradorResponsavel() { return colaboradorResponsavel; }
    public void setColaboradorResponsavel(String colaboradorResponsavel) { this.colaboradorResponsavel = colaboradorResponsavel; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}