package com.controleFinanceiro.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Adicionar esta importação

@Entity
public class MesControle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer ano;
    private Integer mes;
    private String nome;

    @OneToMany(mappedBy = "mesControle", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("mesControle") // Ignorar a referência de volta ao serializar
    private List<Despesa> despesas = new ArrayList<>();

    // Construtores
    public MesControle() {}

    public MesControle(Integer ano, Integer mes, String nome) {
        this.ano = ano;
        this.mes = mes;
        this.nome = nome;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }

    public Integer getMes() { return mes; }
    public void setMes(Integer mes) { this.mes = mes; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public List<Despesa> getDespesas() { return despesas; }
    public void setDespesas(List<Despesa> despesas) { this.despesas = despesas; }
}