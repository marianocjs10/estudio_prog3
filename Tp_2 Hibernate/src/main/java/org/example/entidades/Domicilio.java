package org.example.entidades;

import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@Entity
@Table(name = "Domicilios")
public class Domicilio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDomicilio;
    @Column
    private String localidad;
    @Column
    private String calle;
    @Column
    private int numero;
    @OneToOne(mappedBy = "domicilio")
    private Persona persona;
}
