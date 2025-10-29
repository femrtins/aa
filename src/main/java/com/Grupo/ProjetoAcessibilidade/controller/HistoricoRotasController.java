package com.Grupo.ProjetoAcessibilidade.controller;

import com.Grupo.ProjetoAcessibilidade.model.HistoricoRotas;
import com.Grupo.ProjetoAcessibilidade.service.HistoricoRotasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/historico")
public class HistoricoRotasController {

    private final HistoricoRotasService historicoRotaService;

    public HistoricoRotasController(HistoricoRotasService historicoRotaService) {
        this.historicoRotaService = historicoRotaService;
    }

    @PostMapping("/adicionar")
    public ResponseEntity<Void> adicionarAoHistorico(@RequestParam String usuarioId,
                                                     @RequestParam String rotaId) {
        historicoRotaService.adicionarAoHistorico(usuarioId, rotaId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<List<HistoricoRotas>> listarHistorico(@PathVariable String usuarioId) {
        return ResponseEntity.ok(historicoRotaService.listarHistorico(usuarioId));
    }
}
