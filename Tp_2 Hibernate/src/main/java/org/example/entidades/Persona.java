package org.example.entidades;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "Personas")
public abstract class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPersona;
    @Column
    private String nombre;
    @Column
    private String apellido;
    @Column(nullable = false)
    private long dni;
    @OneToOne
    @JoinColumn(name = "idDomicilio")
    private Domicilio domicilio;

}
