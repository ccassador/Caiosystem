package com.legalsystem.core.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "processos")
public class ProcessoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private String tipo;
    private boolean sigiloso;

    @Column(columnDefinition = "TEXT")
    private String analiseia;

    @Column(name = "data_criacao")
    private LocalDate dataCriacao = LocalDate.now();

    // Construtor padrão obrigatório pelo Hibernate
    public ProcessoEntity() {}

    // GETTERS E SETTERS (Essenciais para resolver o erro 'cannot find symbol')
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public boolean isSigiloso() { return sigiloso; }
    public void setSigiloso(boolean sigiloso) { this.sigiloso = sigiloso; }

    public String getAnaliseIA() { return analiseia; }
    public void setAnaliseIA(String analiseia) { this.analiseia = analiseia; }

    public LocalDate getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDate dataCriacao) { this.dataCriacao = dataCriacao; }
}