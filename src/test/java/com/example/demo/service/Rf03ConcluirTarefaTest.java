package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.enums.Status;
import com.example.demo.model.Tarefa;
import com.example.demo.repository.TarefaRepository;

@ExtendWith(MockitoExtension.class)
public class Rf03ConcluirTarefaTest {
    @Mock 
    private TarefaRepository tarefaRepository;

    @InjectMocks
    private TarefaService tarefaService;

    @Test
    public void deveConcluirTarefa() {
        Tarefa tarefa = new Tarefa("Nova Tarefa", false);
        tarefa.setId(1L);

        when(tarefaRepository.findById(1L)).thenReturn(java.util.Optional.of(tarefa));
        when(tarefaRepository.save(any(Tarefa.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Tarefa tarefaAtualizada = tarefaService.alterarStatus(1L, Status.CONCLUIDA);

        assertEquals(Status.CONCLUIDA, tarefaAtualizada.getStatus());
        verify(tarefaRepository).save(any(Tarefa.class));
    }

    @Test
    public void deveLancarExcecaoAoConcluirTarefaInexistente() {
        when(tarefaRepository.findById(1L)).thenReturn(java.util.Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            tarefaService.alterarStatus(1L, Status.CONCLUIDA);
        });
        verify(tarefaRepository).findById(1L);
        verify(tarefaRepository, never()).save(any());
    }
}
