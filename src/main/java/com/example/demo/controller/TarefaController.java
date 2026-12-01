package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.enums.Status;
import com.example.demo.model.Tarefa;
import com.example.demo.service.TarefaService;

@Controller
public class TarefaController {

    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @GetMapping("/")
    public String home(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Boolean prioritaria,
            @RequestParam(required = false, defaultValue = "false") boolean apenasConcluidas,
            Model model) {

        Status statusEnum = null;
        if (status != null && !status.isBlank()) {
            try {
                statusEnum = Status.valueOf(status.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                model.addAttribute("mensagemErro", "Status inválido.");
            }
        }

        List<Tarefa> tarefas;
        if (apenasConcluidas) {
            tarefas = tarefaService.listarTarefasPorStatus(Status.CONCLUIDA);
        } else if ((titulo != null && !titulo.isBlank()) || statusEnum != null || prioritaria != null) {
            tarefas = tarefaService.pesquisar(titulo, statusEnum, prioritaria);
        } else {
            tarefas = tarefaService.listarTarefas();
        }

        model.addAttribute("tarefas", tarefas);
        return "index";
    }

    @PostMapping("/cadastrar")
    public String cadastrar(
            @RequestParam String titulo,
            @RequestParam(required = false, defaultValue = "false") boolean prioritaria) {
        tarefaService.cadastrar(titulo, prioritaria);
        return "redirect:/";
    }

    @PostMapping("/prioridade/{id}")
    public String alternarPrioridade(@PathVariable Long id) {
        tarefaService.alternarPrioridade(id);
        return "redirect:/";
    }

    @PostMapping("/cancelar/{id}")
    public String cancelar(@PathVariable Long id) {
        tarefaService.alterarStatus(id, Status.CANCELADA);
        return "redirect:/";
    }

    @PostMapping("/concluir/{id}")
    public String concluir(@PathVariable Long id) {
        tarefaService.alterarStatus(id, Status.CONCLUIDA);
        return "redirect:/";
    }
}