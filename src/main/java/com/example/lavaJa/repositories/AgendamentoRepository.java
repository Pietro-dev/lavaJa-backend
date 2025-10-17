package com.example.lavaJa.repositories;

import com.example.lavaJa.domain.agendamento.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgendamentoRepository extends JpaRepository <Agendamento, String> {
    List<Agendamento> findByLavaRapidoId(String lavaRapidoId);
    List<Agendamento> findByUsuarioId(String usuarioId);
}
