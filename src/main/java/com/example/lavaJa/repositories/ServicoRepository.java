package com.example.lavaJa.repositories;

import com.example.lavaJa.domain.servico.Servico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServicoRepository extends JpaRepository <Servico, String> {
    List<Servico> findByLavaRapidoId(String id);
}
