package com.xautomations.apirest.apirest.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xautomations.apirest.apirest.Repositories.ProductoRepository;

import com.xautomations.apirest.apirest.Entities.Producto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


/* 
 * Aqui van todas las direcciones que va a consumir el cliente (los endpoints)
 */
@RestController
@RequestMapping("/productos") 
public class ProductoController {

    // Aqui inyectamos una instacia de nuestro repositorio
    @Autowired
    private ProductoRepository productoRepository;

    // GET ALL
    @GetMapping("/todos")
    public List<Producto> getAllProductos(){
        // Aqui con ayuda de JPA trae herramientas para conectarse a la base de datos
        // Traemos todos productos de la base de datos
        return productoRepository.findAll();
    }

    // POST
    @PostMapping("/crear")
    public Producto createProducto(@RequestBody Producto producto) {
        return productoRepository.save(producto); // con esto guardamos en la db nuestro registro de producto
    }

    // GET INDIVIDUAL
    @GetMapping("/producto/{id}")
    public Producto getProductoById(@PathVariable Long id){
        return productoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("No se encontró el producto con el ID: " + id));
    }

    // PUT
    @PutMapping("/actualizar/{id}")
    public Producto updateProducto(@PathVariable Long id, @RequestBody Producto productoDetails){
        // Buscar si existe el producto para actualizarlo
        Producto producto =  productoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("No se encontró el producto con el ID: " + id));

        // Actualizar los datos del producto
        producto.setNombre(productoDetails.getNombre());
        producto.setPrecio(productoDetails.getPrecio());

        // Regresa el producto ya actualizado (guardar en la db)
        return productoRepository.save(producto);
    } 
    
    @DeleteMapping("/eliminar/{id}")
    public String deleteProducto(@PathVariable Long id){
        // Buscar el producto mediante su ID
        Producto producto =  productoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("No se encontró el producto con el ID: " + id));
        
        // Borrar el producto encontrado
        productoRepository.delete(producto);

        return "El producto con el ID: " + id + " fue eliminado correctamente";
    }
}
