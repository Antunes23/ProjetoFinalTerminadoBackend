package com.login.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.login.entities.talhao;
import com.login.service.TalhaoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/talhao")
@CrossOrigin(origins = "*") // Permite o Frontend
public class TalhaoController {

    @Autowired
    private final TalhaoService talhoesService;

    public TalhaoController(TalhaoService talhoesService) {
        this.talhoesService = talhoesService;
    }

    // --- CRIAR TALHÃO (POST) ---
    @PostMapping
    public ResponseEntity<talhao> criarTalhao(@RequestBody @Valid talhao talhoes) {
        // --- DEBUG: Veja isso no Console do Eclipse/IntelliJ ---
        System.out.println("--- TENTATIVA DE SALVAR TALHÃO ---");
        System.out.println("Nome: " + talhoes.getNomeTalhao());
        System.out.println("Cultura: " + talhoes.getCultura()); 
        System.out.println("Data Plantio: " + talhoes.getDataPlantio());
        System.out.println("----------------------------------");
        // -------------------------------------------------------

        talhao novoTalhoes = talhoesService.salvarTalhoes(talhoes);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoTalhoes);
    }

    // --- BUSCAR POR ID (GET) ---
    @GetMapping("/{idTalhao}")
    public ResponseEntity<talhao> buscarTalhoesId(@PathVariable Long idTalhao) {
        talhao talhoes = talhoesService.buscarTalhoesPorId(idTalhao);
        if (talhoes != null) {
            return ResponseEntity.ok(talhoes);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // --- BUSCAR TODOS (GET) ---
    @GetMapping
    public ResponseEntity<List<talhao>> buscarTodosTalhoes() {
        List<talhao> talhoes = talhoesService.buscarTodosTalhoes();
        return ResponseEntity.ok(talhoes);
    }

    // --- ATUALIZAR (PUT) ---
    @PutMapping("/{idTalhao}")
    public ResponseEntity<talhao> alterarTalhoes(@PathVariable Long idTalhao, @RequestBody @Valid talhao talhoes) {
        talhao atualizaTalhoes = talhoesService.atualizarTalhoes(idTalhao, talhoes);
        if (atualizaTalhoes != null) {
            return ResponseEntity.ok(atualizaTalhoes);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // --- DELETAR (DELETE) ---
    @DeleteMapping("/{idTalhao}")
    public ResponseEntity<Void> apagarTalhao(@PathVariable Long idTalhao) {
        boolean apagado = talhoesService.apagarTalhoes(idTalhao);
        if (apagado) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}