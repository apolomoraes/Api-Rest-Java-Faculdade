package com.example.trabalhofaculrest.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.trabalhofaculrest.model.Tarefa;
import com.example.trabalhofaculrest.repository.TarefaRepository;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {
    
    private TarefaRepository repository;

    TarefaController(TarefaRepository tarefaRepository) {
        this.repository = tarefaRepository;
    }

    // Consultar todas as tarefas
    @GetMapping
    public List<Tarefa> findAll() {
        return repository.findAll();
    }

    // Consultar uma tarefa específica pelo ID
    @GetMapping(path = "/{id}")
    public ResponseEntity<Tarefa> findById(@PathVariable long id) {
        return repository.findById(id)
                .map(record -> ResponseEntity.ok().body(record))
                .orElse(ResponseEntity.notFound().build());
    }

    // Criar uma nova tarefa
    @PostMapping
    public Tarefa create(@RequestBody Tarefa tarefa) {
        return repository.save(tarefa);
    }

    // Atualizar uma tarefa existente
    @PutMapping(value = "/{id}")
    public ResponseEntity<Tarefa> update(@PathVariable("id") long id, @RequestBody Tarefa tarefa) {
        return repository.findById(id)
                .map(record -> {
                    record.setNome(tarefa.getNome());
                    record.setDataEntrega(tarefa.getDataEntrega());
                    record.setResponsavel(tarefa.getResponsavel());
                    Tarefa updated = repository.save(record);
                    return ResponseEntity.ok().body(updated);
                }).orElse(ResponseEntity.notFound().build());
    }

    // Remover uma tarefa
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<?> delete(@PathVariable long id) {
        return repository.findById(id)
                .map(record -> {
                    repository.deleteById(id);
                    return ResponseEntity.ok().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}