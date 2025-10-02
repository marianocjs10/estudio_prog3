package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class Main {
    public static void main(String[] args) {

        EntityManager em = JpaUtil.getEntityManager(); //Crea emf y trae un em usando JpaUtil
        EntityTransaction tx = em.getTransaction(); //Crea una transaction



        tx.begin(); //Abre la transaction

        Cliente cliente1 = Cliente.builder()
                .cuit("987654")
                .razonSocial("hola mundo")
                .build();
        em.persist(cliente1); // Persiste los datos

        Cliente cliente2 = Cliente.builder()
                .cuit("852741")
                .razonSocial("HOLA MUNDO")
                .build();
        em.persist(cliente2); // Persiste los datos

        tx.commit(); // Confirma la transaction



        em.close(); // Cierra el em
        JpaUtil.close(); // Cierra el emf
    }
}