package com.example.lavaJa.controllers;

import com.example.lavaJa.domain.agendamento.Agendamento;
import com.example.lavaJa.repositories.AgendamentoRepository;
import com.example.lavaJa.repositories.LavaRapidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {

    @Autowired
    AgendamentoRepository agendamentoRepository;

    @PostMapping
    public Agendamento adicionarAgendamento(@RequestBody Agendamento body){
        return agendamentoRepository.save(body);
    }

    @GetMapping
    public List<Agendamento> listarAgendamentos(){
        List<Agendamento> agendamentos = agendamentoRepository.findAll();
        return agendamentos;
    }


}
