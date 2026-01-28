package com.legalsystem.cliente.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "documentos_cliente")
public class DocumentoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne // Vários documentos para um cliente
    @JoinColumn(name = "cliente_id")
    private ClienteEntity cliente;

    @Column(name = "tipo_documento")
    private String tipoDocumento; // EX: PROCURACAO, CONTRATO, HIPOSSUFICIENCIA

    @Column(name = "data_upload")
    private LocalDateTime dataUpload = LocalDateTime.now();

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ClienteEntity getCliente() { return cliente; }
    public void setCliente(ClienteEntity cliente) { this.cliente = cliente; }
    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }
    public LocalDateTime getDataUpload() { return dataUpload; }
}