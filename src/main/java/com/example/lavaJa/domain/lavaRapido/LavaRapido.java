package com.example.lavaJa.domain.usuario;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "lava_rapidos")
@Table(name = "lava_rapidos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class LavaRapido{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(unique = true, nullable = false)
    private String razaoSocial;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true, nullable = false)
    private String senha;

    @Column(unique = true, nullable = false)
    private String telefone;

    @Column(unique = true)
    private String enderecoRua;

    @Column(unique = true)
    private String enderecoNumero;

    @Column(unique = true)
    private String enderecoBairro;

    @Column(unique = true)
    private String enderecoCidade;

    @Column(unique = true)
    private String enderecoCEP;

    @Column(unique = true)
    private String enderecoUF;

    @OneToMany(mappedBy = "lavaRapido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Servico> servicos = new ArrayList<>();

    @OneToMany(mappedBy = "lavaRapido")
    private List<Agendamento> agendamentos = new ArrayList<>();
}
