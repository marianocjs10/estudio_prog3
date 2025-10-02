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
@Table(name = "Medicos")
public class Medico extends Persona {

    @Column
    private int matricula;
    @Column
    private long celular;
    @ManyToMany
    @JoinTable(
            name = "medico_especialidad",
            joinColumns = @JoinColumn(name = "idMedico"),
            inverseJoinColumns = @JoinColumn(name = "idEspecialidad")
    )
    private List<Especialidad>especialidades;
    @OneToMany(mappedBy = "medico")
    private List<Turno>turnos;

    public void addEspecialidad(Especialidad especialidad){
        if(this.especialidades==null)this.especialidades=new ArrayList<>();
        this.especialidades.add(especialidad);
        especialidad.addMedico(this);
    }
}
