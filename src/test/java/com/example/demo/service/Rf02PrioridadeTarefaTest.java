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

import com.example.demo.model.Tarefa;
import com.example.demo.repository.TarefaRepository;

@ExtendWith(MockitoExtension.class)
public class Rf02PrioridadeTarefaTest {
    @Mock
    private TarefaRepository tarefaRepository;

    @InjectMocks
    private TarefaService tarefaService;

    @Test
    public void deveMarcarTarefaComoPrioritaria() {
        Tarefa tarefa = new Tarefa("Nova Tarefa", false);
        tarefa.setId(1L);

        when(tarefaRepository.findById(1L)).thenReturn(java.util.Optional.of(tarefa));
        when(tarefaRepository.save(any(Tarefa.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Tarefa tarefaAtualizada = tarefaService.alternarPrioridade(1L);

        assertTrue(tarefaAtualizada.isPrioritaria());
        verify(tarefaRepository).save(any(Tarefa.class));
    }

    @Test
    public void deveDesmarcarTarefaComoPrioritaria() {
        Tarefa tarefa = new Tarefa("Nova Tarefa", true);
        tarefa.setId(1L);

        when(tarefaRepository.findById(1L)).thenReturn(java.util.Optional.of(tarefa));
        when(tarefaRepository.save(any(Tarefa.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Tarefa tarefaAtualizada = tarefaService.alternarPrioridade(1L);

        assertFalse(tarefaAtualizada.isPrioritaria());
        verify(tarefaRepository).save(any(Tarefa.class));
    }

    @Test
    public void deveLancarExcecaoAoAlternarPrioridadeDeTarefaInexistente() {
        when(tarefaRepository.findById(1L)).thenReturn(java.util.Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            tarefaService.alternarPrioridade(1L);
        });
        verify(tarefaRepository).findById(1L); // ou o ID usado no teste
        verify(tarefaRepository, never()).save(any());
    }
}
