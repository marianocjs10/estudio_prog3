package org.example.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "HistoriasClinica")
public class HistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idHistoriaClinica;
    @Column(nullable = false)
    private int numero;
    @Column
    private Date fechaAlta;
    @OneToOne(mappedBy = "historiaClinica")
    private Paciente paciente;
    @OneToMany(mappedBy = "historiaClinica")
    private List<DetalleHistoriaClinica>detalles;
}
