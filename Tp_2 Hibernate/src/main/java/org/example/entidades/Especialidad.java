package org.example.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@Entity
@Table(name = "Especialidades")
public class Especialidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idEspecialidad;
    @Column
    private String denominacion;
    @ManyToMany(mappedBy = "especialidades")
    private List<Medico> medicos;

    public void addMedico(Medico medico){
        if(this.medicos==null)this.medicos=new ArrayList<>();
        this.medicos.add(medico);
    }
}
