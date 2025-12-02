package com.darkcode.spring.app.producto.Controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.darkcode.spring.app.producto.Modelo.ModeloProducto;
import com.darkcode.spring.app.producto.Servicio.ServicioProducto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/productos")
@Validated
@CrossOrigin(origins = "*")
public class ControladorProducto {

    @Autowired
    private ServicioProducto servicioProducto;

    // Obtener todos los productos
    @GetMapping
    public ResponseEntity<List<ModeloProducto>> listarProductos() {
        return ResponseEntity.ok(servicioProducto.obtenerTodos());
    }

    // Obtener producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerProductoPorId(@PathVariable Long id) {

        var resultado = servicioProducto.obtenerPorId(id);

        if (resultado.isPresent()) {
            return ResponseEntity.ok(resultado.get());
        } else {
            return ResponseEntity.status(404).body("Producto no encontrado");
        }
    }

    // Crear producto
    @PostMapping
    public ResponseEntity<?> crearProducto(@Valid @RequestBody ModeloProducto producto) {

        // Validar nombre repetido (si lo deseas)
        if (servicioProducto.nombreExiste(producto.getNombre())) {
            return ResponseEntity.status(409).body("Ya existe un producto con ese nombre");
        }

        ModeloProducto nuevoProducto = servicioProducto.guardarProducto(producto);
        return ResponseEntity.status(201).body(nuevoProducto);
    }

    // Actualizar producto
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarProducto(
            @PathVariable Long id,
            @Valid @RequestBody ModeloProducto productoActualizado) {

        var resultado = servicioProducto.obtenerPorId(id);

        if (resultado.isEmpty()) {
            return ResponseEntity.status(404).body("Producto no encontrado");
        }

        ModeloProducto productoExistente = resultado.get();

        productoExistente.setNombre(productoActualizado.getNombre());
        productoExistente.setDescripcion(productoActualizado.getDescripcion());
        productoExistente.setPrecio(productoActualizado.getPrecio());
        productoExistente.setImagen(productoActualizado.getImagen());

        ModeloProducto actualizado = servicioProducto.guardarProducto(productoExistente);

        return ResponseEntity.ok(actualizado);
    }

    // Eliminar producto
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable Long id) {
        boolean eliminado = servicioProducto.eliminarPorId(id);

        if (eliminado) {
            return ResponseEntity.ok("Producto eliminado");
        } else {
            return ResponseEntity.status(404).body("Producto no encontrado");
        }
    }
}
