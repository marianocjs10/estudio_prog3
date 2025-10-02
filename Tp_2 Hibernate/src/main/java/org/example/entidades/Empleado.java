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
@Table(name = "Empleados")
public class Empleado extends Persona {

    @Column(nullable = false)
    private int nroLegajo;
    @Column
    private double sueldo;
}
