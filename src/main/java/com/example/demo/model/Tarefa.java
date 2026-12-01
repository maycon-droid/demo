package com.example.demo.model;
import com.example.demo.enums.Status;

import jakarta.persistence.*;

@Entity 
public class Tarefa {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String titulo;

    private boolean prioritaria;

    private Status status;
    
    public Tarefa() {
    }
    public Tarefa(String titulo, boolean prioritaria) {
        this.titulo = titulo;
        this.prioritaria = prioritaria;
        this.status = Status.PENDENTE;
    }
//Getters
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public boolean isPrioritaria() {
        return prioritaria;
    }
    public Status getStatus() {
        return status;
    }
//Setters

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public void setPrioritaria(boolean prioritaria) {
        this.prioritaria = prioritaria;
    }
    public void setStatus(Status status) {
        this.status = status;
    }
}
