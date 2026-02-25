package com.controleFinanceiro.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Adicionar esta importação

@Entity
public class Despesa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private Double valorTotal;

    @Column(nullable = false)
    private LocalDate dataInicio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoDespesa tipo;

    private Integer totalParcelas;
    private Integer parcelasPagas = 0;

    @OneToMany(mappedBy = "despesa", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @JsonIgnoreProperties("despesa") // Ignorar a referência de volta durante a serialização/desserialização
    private List<Parcela> parcelas = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "mes_controle_id")
    @JsonIgnoreProperties("despesas") // Ignorar a lista de despesas ao serializar o mês
    private MesControle mesControle;

    // Construtores
    public Despesa() {}

    public Despesa(String descricao, Double valorTotal, LocalDate dataInicio, TipoDespesa tipo, MesControle mesControle) {
        this.descricao = descricao;
        this.valorTotal = valorTotal;
        this.dataInicio = dataInicio;
        this.tipo = tipo;
        this.mesControle = mesControle;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }

    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }

    public TipoDespesa getTipo() { return tipo; }
    public void setTipo(TipoDespesa tipo) { this.tipo = tipo; }

    public Integer getTotalParcelas() { return totalParcelas; }
    public void setTotalParcelas(Integer totalParcelas) { this.totalParcelas = totalParcelas; }

    public Integer getParcelasPagas() { return parcelasPagas; }
    public void setParcelasPagas(Integer parcelasPagas) { this.parcelasPagas = parcelasPagas; }

    public List<Parcela> getParcelas() { return parcelas; }
    public void setParcelas(List<Parcela> parcelas) { this.parcelas = parcelas; }

    public MesControle getMesControle() { return mesControle; }
    public void setMesControle(MesControle mesControle) { this.mesControle = mesControle; }
}