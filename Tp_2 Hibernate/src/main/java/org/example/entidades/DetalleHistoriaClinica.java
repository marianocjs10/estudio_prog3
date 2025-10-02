package org.example.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "DetallesHistoriaClinica")
public class DetalleHistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDetalleHC;
    @Column
    private Date fechaAtencion;
    @Column
    private String sintomas;
    @Column
    private String diagnostico;
    @Column
    private String observaciones;
    @ManyToOne
    @JoinColumn(name = "idHistoriaClinica")
    private HistoriaClinica historiaClinica;
}
