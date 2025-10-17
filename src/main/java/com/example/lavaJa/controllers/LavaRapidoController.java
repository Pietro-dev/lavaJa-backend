package com.example.lavaJa.controllers;

import com.example.lavaJa.domain.lavaRapido.LavaRapido;
import com.example.lavaJa.dto.lavaRapidoDTOs.LavaRapidoDTO;
import com.example.lavaJa.repositories.LavaRapidoRepository;
import com.example.lavaJa.services.LavaRapidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/lava-rapidos")
public class LavaRapidoController {

    @Autowired
    LavaRapidoRepository lavaRapidoRepository;
    @Autowired
    LavaRapidoService lavaRapidoService;

    @PostMapping
    public LavaRapido criar(@RequestBody LavaRapido lavaRapido) {
        return lavaRapidoRepository.save(lavaRapido);
    }

    @GetMapping
    public List<LavaRapido> listar(){
        return lavaRapidoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LavaRapido> buscar(@PathVariable String id) {
        return lavaRapidoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable String id, @RequestBody LavaRapido body){
        try {
            body.setId(id);
            LavaRapido updated = lavaRapidoRepository.save(body);
            System.out.println("Atualizado com sucesso: " + updated.getRazaoSocial());
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            e.printStackTrace(); // Mostra o erro real no console
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable String id) {
        if (!lavaRapidoRepository.existsById(id)) return ResponseEntity.notFound().build();
        lavaRapidoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
