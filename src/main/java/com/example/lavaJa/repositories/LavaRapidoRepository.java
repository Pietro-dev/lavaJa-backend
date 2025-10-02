package com.example.lavaJa.repositories;

import com.example.lavaJa.domain.lavaRapido.LavaRapido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LavaRapidoRepository extends JpaRepository <LavaRapido, String> {
}
