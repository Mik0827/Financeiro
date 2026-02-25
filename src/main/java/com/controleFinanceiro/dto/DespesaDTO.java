package com.controleFinanceiro.dto;

import java.time.LocalDate;

public class DespesaDTO {
    private String descricao;
    private Double valorTotal;
    private LocalDate dataInicio;
    private String tipo;
    private Integer totalParcelas;
    private Integer parcelasPagas;
    private Long mesControleId;

    // Getters e Setters
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }

    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Integer getTotalParcelas() { return totalParcelas; }
    public void setTotalParcelas(Integer totalParcelas) { this.totalParcelas = totalParcelas; }

    public Integer getParcelasPagas() { return parcelasPagas; }
    public void setParcelasPagas(Integer parcelasPagas) { this.parcelasPagas = parcelasPagas; }

    public Long getMesControleId() { return mesControleId; }
    public void setMesControleId(Long mesControleId) { this.mesControleId = mesControleId; }
}
