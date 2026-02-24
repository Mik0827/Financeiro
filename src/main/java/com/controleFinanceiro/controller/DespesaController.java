package com.controleFinanceiro.controller;

import com.controleFinanceiro.model.Despesa;
import com.controleFinanceiro.model.MesControle;
import com.controleFinanceiro.service.DespesaService;
import com.controleFinanceiro.service.MesControleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    @GetMapping
    public List<Despesa> listarTodas() {
        return despesaService.listarTodas();
    }

    @GetMapping("/mes/{mesId}")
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

    @PostMapping
    public ResponseEntity<Despesa> criarDespesa(@RequestBody Despesa despesa) {
        Despesa novaDespesa = despesaService.salvarDespesa(despesa);
        return new ResponseEntity<>(novaDespesa, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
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