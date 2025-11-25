package com.login.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tarefas") // Salva na tabela 'tarefas'
public class Pendentes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome; // No formulário do Next.js deve ser "nome"

    private String talhaoAssociado;

    private LocalDate prazo;

    private String descricao;

    private String status = "PENDENTE";

    public Pendentes() {}

    public Pendentes(String nome, String talhaoAssociado, LocalDate prazo, String descricao) {
        this.nome = nome;
        this.talhaoAssociado = talhaoAssociado;
        this.prazo = prazo;
        this.descricao = descricao;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTalhaoAssociado() { return talhaoAssociado; }
    public void setTalhaoAssociado(String talhaoAssociado) { this.talhaoAssociado = talhaoAssociado; }

    public LocalDate getPrazo() { return prazo; }
    public void setPrazo(LocalDate prazo) { this.prazo = prazo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}