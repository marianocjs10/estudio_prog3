package com.example.demo.controllers;

import com.example.demo.models.Producto;
import com.example.demo.services.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Productos")
public class ProductoController {
    @Autowired
    ProductoService productoService;

    @GetMapping
    public List<Producto> getProductos(){
        List<Producto>productos = productoService.getProductos();
        return productos;
    }

    @GetMapping("/findid/{id}")
    public Producto findProductoId(@PathVariable int id){
        return productoService.findProductoId(id);
    }

    @GetMapping("/findparcial/{parcial}")
    public Producto findParcial(@PathVariable String parcial){
        return productoService.findParcial(parcial);
    }

    @PostMapping
    public Producto insertProducto(@RequestBody Producto producto){
        return productoService.insertProducto(producto);
    }

    @PutMapping("/{id}")
    public Producto updateProducto (@PathVariable int id, @RequestBody Producto producto){
        return productoService.updateProducto(id, producto);
    }
}
