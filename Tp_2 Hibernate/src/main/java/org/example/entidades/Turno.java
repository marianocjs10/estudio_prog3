package org.example.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@Entity
@Table(name = "Turnos")
public class Turno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idTurno;
    @Column
    private Date fecha;
    @Column
    private int hora;
    @Column
    private int minutos;
    @ManyToOne
    @JoinColumn(name = "idMedico")
    private Medico medico;
    @ManyToOne
    @JoinColumn(name = "idPaciente")
    private Paciente paciente;
}
