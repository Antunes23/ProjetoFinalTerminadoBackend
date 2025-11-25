package com.login.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.login.entities.Pendentes;
import com.login.repository.PendentesRepository;
import java.util.List;

@Service
public class PendentesService {

    @Autowired
    private PendentesRepository repository;

    public Pendentes salvar(Pendentes tarefa) {
        return repository.save(tarefa);
    }

    public List<Pendentes> listarTodos() {
        return repository.findAll();
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}