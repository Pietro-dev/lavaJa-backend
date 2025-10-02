package com.example.lavaJa.domain.lavaRapido;

import com.example.lavaJa.domain.agendamento.Agendamento;
import com.example.lavaJa.domain.servico.Servico;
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

    @Column
    private String razaoSocial;

    @Column
    private String email;

    @Column
    private String senha;

    @Column
    private String telefone;

    @Column
    private String enderecoRua;

    @Column
    private String enderecoNumero;

    @Column
    private String enderecoBairro;

    @Column
    private String enderecoCidade;

    @Column
    private String enderecoCEP;

    @Column
    private String enderecoUF;

    @OneToMany(mappedBy = "lavaRapido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Servico> servicos = new ArrayList<>();

    @OneToMany(mappedBy = "lavaRapido")
    private List<Agendamento> agendamentos = new ArrayList<>();
}
