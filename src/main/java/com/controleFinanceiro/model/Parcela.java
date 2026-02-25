package com.controleFinanceiro.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Adicionar esta importação

@Entity
public class Parcela {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer numeroParcela;

    @Column(nullable = false)
    private Double valor;

    @Column(nullable = false)
    private LocalDate dataVencimento;

    private Boolean paga = false;
    private LocalDate dataPagamento;

    @ManyToOne
    @JoinColumn(name = "despesa_id", nullable = false)
    @JsonIgnoreProperties("parcelas") // Ignorar a lista de parcelas ao serializar a despesa
    private Despesa despesa;

    // Construtores
    public Parcela() {}

    public Parcela(Integer numeroParcela, Double valor, LocalDate dataVencimento, Despesa despesa) {
        this.numeroParcela = numeroParcela;
        this.valor = valor;
        this.dataVencimento = dataVencimento;
        this.despesa = despesa;
        this.paga = false;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getNumeroParcela() { return numeroParcela; }
    public void setNumeroParcela(Integer numeroParcela) { this.numeroParcela = numeroParcela; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public LocalDate getDataVencimento() { return dataVencimento; }
    public void setDataVencimento(LocalDate dataVencimento) { this.dataVencimento = dataVencimento; }

    public Boolean getPaga() { return paga; }
    public void setPaga(Boolean paga) { this.paga = paga; }

    public LocalDate getDataPagamento() { return dataPagamento; }
    public void setDataPagamento(LocalDate dataPagamento) { this.dataPagamento = dataPagamento; }

    public Despesa getDespesa() { return despesa; }
    public void setDespesa(Despesa despesa) { this.despesa = despesa; }
}