package com.example.lavaJa.dto.lavaRapidoDTOs;

import com.example.lavaJa.domain.agendamento.Agendamento;
import com.example.lavaJa.domain.lavaRapido.LavaRapido;
import com.example.lavaJa.domain.servico.Servico;

import java.util.List;


public record LavaRapidoDTO(
        String id,
        String razaoSocial,
        String email,
        String senha,
        String telefone,
        String enderecoRua,
        String enderecoNumero,
        String enderecoBairro,
        String enderecoCidade,
        String enderecoCEP,
        String enderecoUF,
        List<Servico> servicos,
        List<Agendamento> agendamentos
        ){

    public LavaRapido mapearParaLavaRapido(){
        LavaRapido lavaRapido = new LavaRapido();
        lavaRapido.setRazaoSocial(this.razaoSocial);
        lavaRapido.setEmail(this.email);
        lavaRapido.setSenha(this.senha);
        lavaRapido.setTelefone(this.telefone);
        lavaRapido.setEnderecoRua(this.enderecoRua);
        lavaRapido.setEnderecoNumero(this.enderecoNumero);
        lavaRapido.setEnderecoBairro(this.enderecoBairro);
        lavaRapido.setEnderecoCidade(this.enderecoCidade);
        lavaRapido.setEnderecoCEP(this.enderecoCEP);
        lavaRapido.setEnderecoUF(this.enderecoUF);

        return lavaRapido;
    }
}
