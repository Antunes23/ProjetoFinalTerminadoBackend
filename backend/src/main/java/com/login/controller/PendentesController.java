package com.login.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.login.entities.Pendentes;
import com.login.service.PendentesService;
import java.util.List;

@RestController
@RequestMapping("/pendentes") // URL: http://localhost:8080/pendentes
@CrossOrigin(origins = "*")
public class PendentesController {

    @Autowired
    private PendentesService service;

    @PostMapping
    public ResponseEntity<Pendentes> criar(@RequestBody Pendentes tarefa) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(tarefa));
    }

    @GetMapping
    public ResponseEntity<List<Pendentes>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}