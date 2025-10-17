package com.example.lavaJa.domain.servico;

import com.example.lavaJa.domain.lavaRapido.LavaRapido;
import com.example.lavaJa.domain.agendamento.Agendamento;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity(name = "servicos")
@Table(name = "servicos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Servico {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column
    private String nome;

    @Column
    private String descricao;

    @Column
    private BigDecimal preco;

    @Column
    private Integer duracaoEmMinutos;

    @Column
    private boolean ativo = true;

    @ManyToOne
    @JoinColumn(name = "lava_rapido_id")
    @JsonBackReference
    private LavaRapido lavaRapido;

    @OneToMany(mappedBy = "servico", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Agendamento> agendamentos = new ArrayList<>();
}
