package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.enums.Status;
import com.example.demo.model.Tarefa;
import com.example.demo.repository.*;

@Service
public class TarefaService {
    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public Tarefa cadastrar(String titulo, boolean prioritaria) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("O título da tarefa não pode ser nulo ou vazio.");
        }

        Tarefa tarefa = new Tarefa(titulo, prioritaria);

        return tarefaRepository.save(tarefa);
    }

    public Tarefa alternarPrioridade(Long id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarefa não encontrada com o ID: " + id));

        tarefa.setPrioritaria(!tarefa.isPrioritaria());

        return tarefaRepository.save(tarefa);
    }

    public Tarefa alterarStatus(Long id, Status novoStatus) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarefa não encontrada com o ID: " + id));

        tarefa.setStatus(novoStatus);

        return tarefaRepository.save(tarefa);
    }

    public List<Tarefa> listarTarefas() {
        return tarefaRepository.findAll();
    }

    public List<Tarefa> listarTarefasPorStatus(Status status) {
        return tarefaRepository.findByStatus(status);
    }

    public List<Tarefa> pesquisar(String titulo, Status status, Boolean prioritaria) {
        if (titulo != null && !titulo.isEmpty()) {
            return tarefaRepository.findByTituloContainingIgnoreCase(titulo);
        } else if (status != null && prioritaria != null) {
            return tarefaRepository.findByStatusAndPrioritaria(status, prioritaria);
        } else if (status != null) {
            return tarefaRepository.findByStatus(status);
        } else if (prioritaria != null) {
            return tarefaRepository.findByPrioritaria(prioritaria);
        } else {
            return listarTarefas();
        }

    }
}
