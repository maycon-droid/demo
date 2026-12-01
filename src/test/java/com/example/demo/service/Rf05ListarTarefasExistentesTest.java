package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.enums.Status;
import com.example.demo.model.Tarefa;
import com.example.demo.repository.TarefaRepository;

@ExtendWith(MockitoExtension.class)
public class Rf05ListarTarefasExistentesTest {

    @Mock
    private TarefaRepository tarefaRepository;

    @InjectMocks
    private TarefaService tarefaService;

    @Test
    public void deveListarTodasAsTarefas() {
        Tarefa tarefa1 = new Tarefa("Tarefa 1", false);
        Tarefa tarefa2 = new Tarefa("Tarefa 2", true);

        when(tarefaRepository.findAll())
                .thenReturn(Arrays.asList(tarefa1, tarefa2));

        List<Tarefa> tarefas = tarefaService.listarTarefas();

        assertEquals(2, tarefas.size());
        assertEquals("Tarefa 1", tarefas.get(0).getTitulo());
        assertEquals("Tarefa 2", tarefas.get(1).getTitulo());
        verify(tarefaRepository).findAll();
    }

    @Test
    public void deveExibirAtributosCorretosDasTarefas() {
        Tarefa tarefa = new Tarefa("Tarefa de Teste", true);
        tarefa.setStatus(Status.PENDENTE);

        when(tarefaRepository.findAll())
                .thenReturn(Arrays.asList(tarefa));

        Tarefa tarefaEncontrada = tarefaService.listarTarefas().get(0);

        assertEquals("Tarefa de Teste", tarefaEncontrada.getTitulo());
        assertTrue(tarefaEncontrada.isPrioritaria());
        assertEquals(Status.PENDENTE, tarefaEncontrada.getStatus());
        verify(tarefaRepository).findAll();
    }
}
