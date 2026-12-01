package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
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
public class Rf07PesquisarTarefasTest {

    @Mock
    private TarefaRepository tarefaRepository;

    @InjectMocks
    private TarefaService tarefaService;

    @Test
    public void devePesquisarTarefasPorTitulo() {
        Tarefa tarefa1 = new Tarefa("Tarefa de Teste", false);
        Tarefa tarefa2 = new Tarefa("Outra Tarefa de Teste", true);

        when(tarefaRepository.findByTituloContainingIgnoreCase("teste"))
                .thenReturn(Arrays.asList(tarefa1, tarefa2));

        var tarefasEncontradas = tarefaService.pesquisar("teste", null, null);

        assertEquals(2, tarefasEncontradas.size());
        assertTrue(tarefasEncontradas.stream()
                .allMatch(tarefa -> tarefa.getTitulo().toLowerCase()
                        .contains("teste")));

        verify(tarefaRepository)
                .findByTituloContainingIgnoreCase("teste");
    }

    @Test
    public void devePesquisarTarefasPorStatus() {
        Tarefa tarefa1 = new Tarefa("Tarefa 1", false);
        tarefa1.setStatus(Status.CONCLUIDA);

        Tarefa tarefa2 = new Tarefa("Tarefa 2", true);
        tarefa2.setStatus(Status.CONCLUIDA);

        when(tarefaRepository.findByStatus(Status.CONCLUIDA))
                .thenReturn(Arrays.asList(tarefa1, tarefa2));

        var tarefasEncontradas = tarefaService.pesquisar(null, Status.CONCLUIDA, null);

        assertEquals(2, tarefasEncontradas.size());
        assertTrue(tarefasEncontradas.stream()
                .allMatch(tarefa -> tarefa.getStatus() == Status.CONCLUIDA));

        verify(tarefaRepository).findByStatus(Status.CONCLUIDA);
    }

    @Test
    public void devePesquisarTarefasPrioritarias() {
        Tarefa tarefa1 = new Tarefa("Urgente 1", true);
        Tarefa tarefa2 = new Tarefa("Urgente 2", true);

        when(tarefaRepository.findByPrioritaria(true))
                .thenReturn(Arrays.asList(tarefa1, tarefa2));

        var tarefasEncontradas = tarefaService.pesquisar(null, null, true);

        assertEquals(2, tarefasEncontradas.size());
        assertTrue(tarefasEncontradas.stream()
                .allMatch(Tarefa::isPrioritaria));

        verify(tarefaRepository).findByPrioritaria(true);
    }

    @Test
    public void deveRetornarListaVaziaQuandoNaoEncontrarTarefas() {
        when(tarefaRepository.findByTituloContainingIgnoreCase("inexistente"))
                .thenReturn(Collections.emptyList());

        var tarefasEncontradas = tarefaService.pesquisar("inexistente", null, null);

        assertTrue(tarefasEncontradas.isEmpty());
        verify(tarefaRepository)
                .findByTituloContainingIgnoreCase("inexistente");
    }

    @Test
    public void deveListarTodasAsTarefasQuandoNenhumFiltroForInformado() {
        Tarefa tarefa1 = new Tarefa("Tarefa 1", false);
        Tarefa tarefa2 = new Tarefa("Tarefa 2", true);

        when(tarefaRepository.findAll())
                .thenReturn(Arrays.asList(tarefa1, tarefa2));

        var tarefasEncontradas = tarefaService.pesquisar(null, null, null);

        assertEquals(2, tarefasEncontradas.size());
        verify(tarefaRepository).findAll();
    }
}
