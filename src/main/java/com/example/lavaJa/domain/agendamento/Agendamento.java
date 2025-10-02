package com.example.lavaJa.domain.agendamento;

import com.example.lavaJa.domain.lavaRapido.LavaRapido;
import com.example.lavaJa.domain.servico.Servico;
import com.example.lavaJa.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity(name = "agendamentos")
@Table(name = "agendamentos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "lava_rapido_id")
    private LavaRapido lavaRapido;

    @ManyToOne
    @JoinColumn(name = "servico_id")
    private Servico servico; // Agora referencia o serviço específico

    @Column
    private LocalDateTime dataAgendamento;

    @Enumerated(EnumType.STRING)
    private AgendamentoStatus status = AgendamentoStatus.AGENDADO;
}
