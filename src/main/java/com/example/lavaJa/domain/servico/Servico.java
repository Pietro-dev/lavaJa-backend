package com.example.lavaJa.domain.usuario;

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
    private String ig;

    @Column(unique = true,nullable = false)
    private String nome;

    @Column(unique = true,nullable = false)
    private String descricao;

    @Column(unique = true,nullable = false)
    private BigDecimal preco;

    @Column(unique = true,nullable = false)
    private Integer duracaoEmMinutos;

    @Column(unique = true, nullable = false)
    private boolean ativo = true;

    @ManyToOne
    @JoinColumn(name = "lava_rapido_id")
    private LavaRapido lavaRapido;

    @OneToMany(mappedBy = "servico")
    private List<Agendamento> agendamentos = new ArrayList<>();
}
