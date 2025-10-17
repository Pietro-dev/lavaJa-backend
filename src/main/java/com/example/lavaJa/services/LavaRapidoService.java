package com.example.lavaJa.services;

import com.example.lavaJa.domain.lavaRapido.LavaRapido;
import com.example.lavaJa.repositories.LavaRapidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LavaRapidoService {
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private LavaRapidoRepository lavaRapidoRepository;

    public LavaRapido cadastrarLavaRapido(LavaRapido lavaRapido){
        String senhaCriptografada = passwordEncoder.encode(lavaRapido.getSenha());
        lavaRapido.setSenha(senhaCriptografada);

        return lavaRapidoRepository.save(lavaRapido);
    }

    public Optional<LavaRapido> obterPorId(String id){
        return lavaRapidoRepository.findById(id);
    }
}
