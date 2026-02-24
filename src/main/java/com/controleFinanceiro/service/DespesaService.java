package com.controleFinanceiro.service;

import com.controleFinanceiro.model.Despesa;
import com.controleFinanceiro.model.Parcela;
import com.controleFinanceiro.model.MesControle;
import com.controleFinanceiro.model.TipoDespesa;
import com.controleFinanceiro.repository.DespesaRepository;
import com.controleFinanceiro.repository.ParcelaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class DespesaService {

    @Autowired
    private DespesaRepository despesaRepository;

    @Autowired
    private ParcelaRepository parcelaRepository;

    public List<Despesa> listarTodas() {
        return despesaRepository.findAll();
    }

    @Transactional
    public Despesa salvarDespesa(Despesa despesa) {
        // Validar dados
        validarDespesa(despesa);

        // Se for despesa parcelada, gerar as parcelas
        if (despesa.getTipo() == TipoDespesa.PARCELADA) {
            if (despesa.getTotalParcelas() == null || despesa.getTotalParcelas() < 1) {
                throw new RuntimeException("Número de parcelas inválido para despesa parcelada");
            }
            gerarParcelas(despesa);
        }

        return despesaRepository.save(despesa);
    }

    private void gerarParcelas(Despesa despesa) {
        List<Parcela> parcelas = new ArrayList<>();
        double valorParcela = despesa.getValorTotal() / despesa.getTotalParcelas();
        LocalDate dataVencimento = despesa.getDataInicio();

        for (int i = 1; i <= despesa.getTotalParcelas(); i++) {
            Parcela parcela = new Parcela();
            parcela.setNumeroParcela(i);
            parcela.setValor(valorParcela);
            parcela.setDataVencimento(dataVencimento.plusMonths(i - 1));
            parcela.setPaga(false);
            parcela.setDespesa(despesa);
            parcelas.add(parcela);
        }

        despesa.setParcelas(parcelas);
    }

    @Transactional
    public void pagarParcela(Long parcelaId) {
        Parcela parcela = parcelaRepository.findById(parcelaId)
                .orElseThrow(() -> new RuntimeException("Parcela não encontrada"));

        parcela.setPaga(true);
        parcela.setDataPagamento(LocalDate.now());
        parcelaRepository.save(parcela);

        // Atualiza contador de parcelas pagas na despesa
        Despesa despesa = parcela.getDespesa();
        long parcelasPagas = parcelaRepository.countParcelasPagasByDespesaId(despesa.getId());
        despesa.setParcelasPagas((int) parcelasPagas);

        despesaRepository.save(despesa);
    }

    @Transactional
    public void excluirDespesa(Long id) {
        Despesa despesa = despesaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Despesa não encontrada"));
        despesaRepository.delete(despesa);
    }


    public List<Despesa> listarDespesasPorMes(Long mesId) {
        MesControle mes = new MesControle();
        mes.setId(mesId);
        return despesaRepository.findByMesControle(mes);
    }

    public Double calcularTotalDespesasMes(Long mesId) {
        MesControle mes = new MesControle();
        mes.setId(mesId);
        Double total = despesaRepository.totalDespesasPorMes(mes);
        return total != null ? total : 0.0;
    }

    private void validarDespesa(Despesa despesa) {
        if (despesa.getDescricao() == null || despesa.getDescricao().trim().isEmpty()) {
            throw new RuntimeException("Descrição é obrigatória");
        }
        if (despesa.getValorTotal() == null || despesa.getValorTotal() <= 0) {
            throw new RuntimeException("Valor total deve ser maior que zero");
        }
        if (despesa.getDataInicio() == null) {
            throw new RuntimeException("Data de início é obrigatória");
        }
        if (despesa.getTipo() == null) {
            throw new RuntimeException("Tipo de despesa é obrigatório");
        }
    }
}
