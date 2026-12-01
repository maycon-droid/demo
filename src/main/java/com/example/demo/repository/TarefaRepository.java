package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.enums.Status;
import com.example.demo.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    public List<Tarefa> findByStatus(Status status);

    public List<Tarefa> findByPrioritaria(boolean prioritaria);
    
    public List<Tarefa> findByStatusAndPrioritaria(Status status, boolean prioritaria);

    public List<Tarefa> findByTituloContainingIgnoreCase(String titulo);
}
