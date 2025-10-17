package com.example.lavaJa.controllers;

import com.example.lavaJa.domain.lavaRapido.LavaRapido;
import com.example.lavaJa.domain.servico.Servico;
import com.example.lavaJa.repositories.LavaRapidoRepository;
import com.example.lavaJa.repositories.ServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicos")
public class ServicoController {
    @Autowired
    ServicoRepository servicoRepository;
    @Autowired
    LavaRapidoRepository lavaRapidoRepository;

    @PostMapping("/lava-rapido/{lavaRapidoId}")
    public ResponseEntity<Servico> criarServico(@PathVariable String lavaRapidoId, @RequestBody Servico servico) {
        LavaRapido lavaRapido = lavaRapidoRepository.findById(lavaRapidoId).orElse(null);
        if (lavaRapido == null) return ResponseEntity.notFound().build();

        servico.setLavaRapido(lavaRapido);
        lavaRapido.getServicos().add(servico); // adição do serviço dentro do lava rápido

        Servico novoServico = servicoRepository.save(servico);
        return ResponseEntity.ok(novoServico);
    }

    @GetMapping("/lava-rapido/{lavaRapidoId}")
    public List<Servico> listarPorLavaRapido(@PathVariable String lavaRapidoId) {
        return servicoRepository.findAll()
                .stream()
                .filter(s -> s.getLavaRapido().getId().equals(lavaRapidoId))
                .toList();
    }

    @GetMapping
    public List<Servico> listarTodos() {
        return servicoRepository.findAll();
    }

    @PutMapping("/{servicoId}")
    public ResponseEntity<Servico> atualizarServico(@PathVariable String servicoId, @RequestBody Servico servico) {
        return servicoRepository.findById(servicoId)
                .map(servicoExistente -> {
                    // ✅ MANTÉM a referência do lava rápido
                    servico.setLavaRapido(servicoExistente.getLavaRapido());
                    servico.setId(servicoId);

                    Servico atualizado = servicoRepository.save(servico);
                    return ResponseEntity.ok(atualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{servicoId}")
    public ResponseEntity<Void> deletarServico(@PathVariable String servicoId) {
        if (!servicoRepository.existsById(servicoId)) {
            return ResponseEntity.notFound().build();
        }

        servicoRepository.deleteById(servicoId);
        return ResponseEntity.noContent().build();
    }
}
