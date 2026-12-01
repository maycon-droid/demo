package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.enums.Status;
import com.example.demo.model.Tarefa;
import com.example.demo.repository.TarefaRepository;

@ExtendWith(MockitoExtension.class)
public class Rf04CancelarTarefaTest {
    @Mock 
    private TarefaRepository tarefaRepository;

    @InjectMocks
    private TarefaService tarefaService;

    @Test
    public void deveCancelarTarefa() {
        Tarefa tarefa = new Tarefa("Nova Tarefa", false);
        tarefa.setId(1L);
        
        when(tarefaRepository.findById(1L)).thenReturn(java.util.Optional.of(tarefa));
        when(tarefaRepository.save(any(Tarefa.class))).thenAnswer(invocation -> invocation.getArgument(0));

        tarefaService.alterarStatus(1L, Status.CANCELADA);

        assertEquals(Status.CANCELADA, tarefa.getStatus());
        verify(tarefaRepository).save(any(Tarefa.class));
    }

    @Test 
    public void deveLancarExcecaoAoCancelarTarefaInexistente() {
        when(tarefaRepository.findById(1L)).thenReturn(java.util.Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            tarefaService.alterarStatus(1L, Status.CANCELADA);
        });
        verify(tarefaRepository).findById(1L);
        verify(tarefaRepository, never()).save(any());
    }
}
