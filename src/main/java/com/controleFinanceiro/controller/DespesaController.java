package com.controleFinanceiro.controller;

import com.controleFinanceiro.dto.DespesaDTO;
import com.controleFinanceiro.model.Despesa;
import com.controleFinanceiro.model.MesControle;
import com.controleFinanceiro.model.TipoDespesa;
import com.controleFinanceiro.service.DespesaService;
import com.controleFinanceiro.service.MesControleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/despesas")
public class DespesaController {

    @Autowired
    private DespesaService despesaService;

    @Autowired
    private MesControleService mesControleService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Despesa> listarTodas() {
        return despesaService.listarTodas();
    }

    @GetMapping(value = "/mes/{mesId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, Object>> listarPorMes(@PathVariable Long mesId) {
        List<Despesa> despesas = despesaService.listarDespesasPorMes(mesId);
        Double total = despesaService.calcularTotalDespesasMes(mesId);
        MesControle mes = mesControleService.buscarPorId(mesId);

        Map<String, Object> response = new HashMap<>();
        response.put("mes", mes);
        response.put("despesas", despesas);
        response.put("total", total);

        return ResponseEntity.ok(response);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Despesa> criarDespesa(@RequestBody DespesaDTO despesaDTO) {
        System.out.println("=== RECEBENDO DESPESA VIA DTO ===");
        System.out.println("Descrição: " + despesaDTO.getDescricao());
        System.out.println("Mês ID: " + despesaDTO.getMesControleId());

        try {
            // Buscar o mês pelo ID
            MesControle mes = mesControleService.buscarPorId(despesaDTO.getMesControleId());

            // Criar a despesa
            Despesa despesa = new Despesa();
            despesa.setDescricao(despesaDTO.getDescricao());
            despesa.setValorTotal(despesaDTO.getValorTotal());
            despesa.setDataInicio(despesaDTO.getDataInicio());
            despesa.setTipo(TipoDespesa.valueOf(despesaDTO.getTipo()));
            despesa.setMesControle(mes);

            if (despesaDTO.getTipo().equals("PARCELADA")) {
                despesa.setTotalParcelas(despesaDTO.getTotalParcelas());
                despesa.setParcelasPagas(0);
            }

            Despesa novaDespesa = despesaService.salvarDespesa(despesa);
            return new ResponseEntity<>(novaDespesa, HttpStatus.CREATED);

        } catch (Exception e) {
            System.err.println("ERRO ao criar despesa:");
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Despesa> atualizarDespesa(@PathVariable Long id, @RequestBody Despesa despesa) {
        despesa.setId(id);
        Despesa despesaAtualizada = despesaService.salvarDespesa(despesa);
        return ResponseEntity.ok(despesaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirDespesa(@PathVariable Long id) {
        despesaService.excluirDespesa(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/parcela/{parcelaId}/pagar")
    public ResponseEntity<Void> pagarParcela(@PathVariable Long parcelaId) {
        despesaService.pagarParcela(parcelaId);
        return ResponseEntity.ok().build();
    }
}