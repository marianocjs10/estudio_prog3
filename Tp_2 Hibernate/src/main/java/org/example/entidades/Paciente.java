package org.example.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "Pacientes")
public class Paciente extends Persona{

    @Column(nullable = false)
    private int nroSocio;
    @OneToOne
    @JoinColumn(name = "idHistoriaClinica")
    private HistoriaClinica historiaClinica;
    @OneToMany(mappedBy = "paciente")
    private List<Turno>turno;
}
