package com.example.lavaJa.controllers;

import com.example.lavaJa.domain.lavaRapido.LavaRapido;
import com.example.lavaJa.repositories.LavaRapidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/lava-rapidos")
public class LavaRapidoController {

    @Autowired
    LavaRapidoRepository lavaRapidoRepository;

    @PostMapping
    public LavaRapido criarLavaRapido(@RequestBody LavaRapido body){
        return lavaRapidoRepository.save(body);
    }

    @GetMapping
    public List<LavaRapido> buscarLavaRapidos(){
        List<LavaRapido> lavaRapidos = lavaRapidoRepository.findAll();
        return lavaRapidos;
    }

    @GetMapping("{id}")
    public Optional<LavaRapido> buscarLavaRapidoPeloNome(@PathVariable String id){
        return lavaRapidoRepository.findById(id);
    }

    @PutMapping("{id}")
    public LavaRapido atualizarLavaRapido(@PathVariable String id, @RequestBody LavaRapido body){
        body.setId(id);
        return lavaRapidoRepository.save(body);
    }

    @DeleteMapping("{id}")
    public void deletarLavaRapido(@PathVariable String id){
        lavaRapidoRepository.deleteById(id);
    }
}
