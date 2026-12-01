package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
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
public class Rf01CadastrarTarefaTest {
    @Mock
    private TarefaRepository tarefaRepository;

    @InjectMocks
    private TarefaService tarefaService;

    @Test
    public void tarefasDevemSerCadastradasCorretamente() {
        when(tarefaRepository.save(any(Tarefa.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Tarefa tarefa = tarefaService.cadastrar("Nova Tarefa", false);

        assertEquals("Nova Tarefa", tarefa.getTitulo());
        assertFalse(tarefa.isPrioritaria());
        assertEquals(Status.PENDENTE, tarefa.getStatus());
        verify(tarefaRepository).save(any(Tarefa.class));
    }

    @Test
    public void deveLancarExcecaoAoCadastrarTarefaComTituloNulo() {
        assertThrows(IllegalArgumentException.class, () -> {
            tarefaService.cadastrar(null, true);
        });
        verifyNoInteractions(tarefaRepository);
    }

    @Test
    public void tarefasCadastradasDevemTerStatusPendente() {
        when(tarefaRepository.save(any(Tarefa.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Tarefa tarefa = tarefaService.cadastrar("Nova Tarefa", true);

        assertEquals(Status.PENDENTE, tarefa.getStatus());
    }

    @Test
    public void tarefasPrioritariaDeveTerStatusPendente() {
        when(tarefaRepository.save(any(Tarefa.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Tarefa tarefa = tarefaService.cadastrar("Nova Tarefa", true);

        assertTrue(tarefa.isPrioritaria());
        assertEquals(Status.PENDENTE, tarefa.getStatus());
    }

    @Test 
    public void deveLancarExcecaoAoCadastrarTarefaComTituloVazio() {
        assertThrows(IllegalArgumentException.class, () -> {
            tarefaService.cadastrar("", false);
        });
        verifyNoInteractions(tarefaRepository);
    }
}
