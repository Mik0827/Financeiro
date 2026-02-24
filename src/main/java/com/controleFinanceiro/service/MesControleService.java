package com.controleFinanceiro.service;

import com.controleFinanceiro.model.MesControle;
import com.controleFinanceiro.repository.MesControleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.YearMonth;
import java.util.List;

@Service
public class MesControleService {
    @Autowired
    private MesControleRepository mesControleRepository;

    public MesControle buscarOuCriarMes(Integer ano, Integer mes) {
        YearMonth yearMonth = YearMonth.of(ano, mes);

        return mesControleRepository.findByAnoAndMes(ano, mes)
                .orElseGet(() -> {
                    MesControle novoMes = new MesControle();
                    novoMes.setAno(ano);
                    novoMes.setMes(mes);
                    novoMes.setNome(yearMonth.getMonth().toString() + "/" + ano);
                    return mesControleRepository.save(novoMes);
                });
    }

    public List<MesControle> listarTodos() {
        return mesControleRepository.findAll();
    }

    public MesControle buscarPorId(Long id) {
        return mesControleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mês não encontrado"));
    }
}
