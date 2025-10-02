package org.example;


import org.example.entidades.*;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Domicilio domicilio1= Domicilio.builder()
                .localidad("Ciudad")
                .calle("San Martin")
                .numero(654)
                .build();
        session.persist(domicilio1);

        Especialidad especialidad1= Especialidad.builder()
                .denominacion("Clinico")
                .build();
        session.persist(especialidad1);

        Medico medico1= Medico.builder()
                .matricula(987)
                .celular(98765425)
                .build();

        medico1.addEspecialidad(especialidad1);
        session.persist(medico1);


        Paciente paciente1= Paciente.builder()
                .nroSocio(852)
                .build();

        Paciente paciente2= Paciente.builder()
                .nroSocio(741)
                .build();

        session.persist(paciente1);
        session.persist(paciente2);

        Turno turno1 = Turno.builder()
                .fecha(new Date())
                .hora(14)
                .minutos(30)
                .build();

        Turno turno2 = Turno.builder()
                .fecha(new Date())
                .hora(15)
                .minutos(30)
                .build();

        turno1.setMedico(medico1);
        turno1.setPaciente(paciente1);

        turno2.setMedico(medico1);
        turno2.setPaciente(paciente2);

        session.persist(turno1);
        session.persist(turno2);


        tx.commit();
        session.close();
    }
}