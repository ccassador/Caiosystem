package com.legalsystem.core.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "calendario_judicial")
public class CalendarioJudicialEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tribunal;
    private LocalDate dataFeriado; // O atributo deve ter este nome exato
    private String descricao;
    private boolean suspendePrazo;

    // GETTER PARA A DATA (O Service precisa disso!)
    public LocalDate getDataFeriado() {
        return dataFeriado;
    }

    public void setDataFeriado(LocalDate dataFeriado) {
        this.dataFeriado = dataFeriado;
    }

    // Getters e Setters para os outros campos...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTribunal() { return tribunal; }
    public void setTribunal(String tribunal) { this.tribunal = tribunal; }
}