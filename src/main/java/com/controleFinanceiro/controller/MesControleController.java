package com.controleFinanceiro.controller;

import com.controleFinanceiro.model.MesControle;
import com.controleFinanceiro.service.MesControleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/meses")
public class MesControleController {

    @Autowired
    private MesControleService mesControleService;

    @GetMapping
    public List<MesControle> listarTodos() {
        return mesControleService.listarTodos();
    }

    @GetMapping("/{ano}/{mes}")
    public ResponseEntity<MesControle> buscarOuCriarMes(@PathVariable Integer ano, @PathVariable Integer mes) {
        MesControle mesControle = mesControleService.buscarOuCriarMes(ano, mes);
        return ResponseEntity.ok(mesControle);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MesControle> buscarPorId(@PathVariable Long id) {
        MesControle mesControle = mesControleService.buscarPorId(id);
        return ResponseEntity.ok(mesControle);
    }
}