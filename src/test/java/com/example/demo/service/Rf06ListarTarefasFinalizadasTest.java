package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.enums.Status;
import com.example.demo.model.Tarefa;
import com.example.demo.repository.TarefaRepository;

@ExtendWith(MockitoExtension.class)
public class Rf06ListarTarefasFinalizadasTest {

    @Mock
    private TarefaRepository tarefaRepository;

    @InjectMocks
    private TarefaService tarefaService;

    @Test
    public void deveListarTarefasConcluidas() {
        Tarefa tarefa1 = new Tarefa("Tarefa 1", false);
        tarefa1.setStatus(Status.CONCLUIDA);

        Tarefa tarefa2 = new Tarefa("Tarefa 2", true);
        tarefa2.setStatus(Status.CONCLUIDA);

        when(tarefaRepository.findByStatus(Status.CONCLUIDA))
                .thenReturn(Arrays.asList(tarefa1, tarefa2));

        var tarefasConcluidas = tarefaService.listarTarefasPorStatus(Status.CONCLUIDA);

        assertEquals(2, tarefasConcluidas.size());
        assertTrue(tarefasConcluidas.stream()
                .allMatch(tarefa -> tarefa.getStatus() == Status.CONCLUIDA));
    }

    @Test
    public void devolveListaVaziaQuandoNaoExistiremTarefasConcluidas() {
        when(tarefaRepository.findByStatus(Status.CONCLUIDA))
                .thenReturn(Collections.emptyList());

        var tarefasConcluidas = tarefaService.listarTarefasPorStatus(Status.CONCLUIDA);

        assertTrue(tarefasConcluidas.isEmpty());
    }
}