package com.example.demo.managers;

import com.example.demo.models.Producto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductoManager {
    @PersistenceContext
    EntityManager em;

    public List<Producto> getProductos(){
        String jpql = "From Producto";
        Query query = em.createQuery(jpql);
        List<Producto>productos = query.getResultList();
        return productos;
    }

    public Producto findProductoId(int id){
        String jpql = "From Producto p Where p.id = :id";
        Query query = em.createQuery(jpql);
        query.setParameter("id", id);
        Producto productoEncontrado =(Producto) query.getSingleResult();
        return productoEncontrado;
    }

    public Producto findParcial(String parcial){
        String jpql = "From Producto p Where p.nombre Like :parcial";
        Query query = em.createQuery(jpql);
        query.setParameter("parcial", "%"+parcial+"%");
        return (Producto) query.getSingleResult();
    }


    public Producto insertProducto(Producto producto){
        em.persist(producto);
        return producto;
    }

    public Producto updateProducto(int id, Producto producto){
        Producto productoEncontrado = findProductoId(id);
        productoEncontrado.setNombre(producto.getNombre());
        productoEncontrado.setMarca(producto.getMarca());
        productoEncontrado.setCategoria(producto.getCategoria());
        productoEncontrado.setPrecio(producto.getPrecio());
        return productoEncontrado;
    }
}
