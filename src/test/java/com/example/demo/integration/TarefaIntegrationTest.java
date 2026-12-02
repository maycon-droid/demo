package com.example.demo.integration;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.enums.Status;
import com.example.demo.model.Tarefa;
import com.example.demo.repository.TarefaRepository;
import com.example.demo.service.TarefaService;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:integracao",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class TarefaIntegrationTest {

    @Autowired
    private TarefaService tarefaService;

    @Autowired
    private TarefaRepository tarefaRepository;

    @BeforeEach
    public void limparBanco() {
        tarefaRepository.deleteAll();
    }

    @Test
    public void deveCadastrarTarefaNoBanco() {
        Tarefa tarefa = tarefaService.cadastrar("Estudar", false);

        Tarefa salva = tarefaRepository
                .findById(tarefa.getId()).orElseThrow();

        assertEquals("Estudar", salva.getTitulo());
        assertEquals(Status.PENDENTE, salva.getStatus());
        assertFalse(salva.isPrioritaria());
    }

    @Test
    public void deveAlterarPrioridadeNoBanco() {
        Tarefa tarefa = tarefaService.cadastrar("Trabalho", false);

        tarefaService.alternarPrioridade(tarefa.getId());

        Tarefa salva = tarefaRepository
                .findById(tarefa.getId()).orElseThrow();

        assertTrue(salva.isPrioritaria());
    }

    @Test
    public void deveCancelarTarefaNoBanco() {
        Tarefa tarefa = tarefaService.cadastrar("Reuniao", false);

        tarefaService.alterarStatus(
                tarefa.getId(), Status.CANCELADA);

        Tarefa salva = tarefaRepository
                .findById(tarefa.getId()).orElseThrow();

        assertEquals(Status.CANCELADA, salva.getStatus());
    }

    @Test
    public void deveListarTarefasConcluidas() {
        Tarefa tarefa = tarefaService.cadastrar("Atividade", false);
        tarefaService.cadastrar("Outra atividade", false);

        tarefaService.alterarStatus(
                tarefa.getId(), Status.CONCLUIDA);

        var concluidas = tarefaService
                .listarTarefasPorStatus(Status.CONCLUIDA);

        assertEquals(1, concluidas.size());
        assertEquals(tarefa.getId(), concluidas.get(0).getId());
        assertEquals(Status.CONCLUIDA, concluidas.get(0).getStatus());
    }
}

@Test
public void devePesquisarTarefasPorTitulo() {
    tarefaService.cadastrar("Estudar Java", false);
    tarefaService.cadastrar("Comprar Material", true);

    var resultado = tarefaService.pesquisar(
            "Java", null, null);

    assertEquals(1, resultado.size());
    assertEquals("Estudar Java", resultado.get(0).getTitulo());
}