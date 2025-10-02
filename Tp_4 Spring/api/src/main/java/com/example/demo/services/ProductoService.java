package com.example.demo.services;

import com.example.demo.managers.ProductoManager;
import com.example.demo.models.Producto;
import jakarta.transaction.Transactional;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class ProductoService {
    @Autowired
    ProductoManager productoManager;

    // No lleva @Transactional porque es un GET
    public List<Producto> getProductos(){
        List<Producto>productos = productoManager.getProductos();
        if(productos.isEmpty()){
            Producto productosNull = Producto.builder()
                    .nombre("Base de datos vacía.")
                    .build();
            productos.add(productosNull);
        }
        return productos;
    }

    public Producto findProductoId(int id){
        return productoManager.findProductoId(id);
    }

    public Producto findParcial(String parcial){
        return productoManager.findParcial(parcial);
    }

    @Transactional
    public Producto insertProducto(Producto producto){
        return productoManager.insertProducto(producto);
    }

    @Transactional
    public Producto updateProducto (int id, Producto producto){
        return productoManager.updateProducto(id, producto);
    }
}
