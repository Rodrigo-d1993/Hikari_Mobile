package com.darkcode.spring.app.itemcarrito.Controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.darkcode.spring.app.itemcarrito.Modelo.ModeloItemCarrito;
import com.darkcode.spring.app.itemcarrito.Servicio.ServicioItemCarrito;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/itemcarrito")
@Validated
@CrossOrigin(origins = "*")
public class ControladorItemCarrito {

    @Autowired
    private ServicioItemCarrito servicioItemCarrito;

    // Obtener todos los ítems (carrito + boletas)
    @GetMapping
    public ResponseEntity<List<ModeloItemCarrito>> listarTodos() {
        return ResponseEntity.ok(servicioItemCarrito.obtenerTodos());
    }

    // Obtener solo los ítems del carrito (boletaId = null)
    @GetMapping("/carrito")
    public ResponseEntity<List<ModeloItemCarrito>> listarCarrito() {
        return ResponseEntity.ok(servicioItemCarrito.obtenerItemsDelCarrito());
    }

    // Obtener ítems asociados a una boleta
    @GetMapping("/boleta/{boletaId}")
    public ResponseEntity<List<ModeloItemCarrito>> listarPorBoleta(@PathVariable Long boletaId) {
        return ResponseEntity.ok(servicioItemCarrito.obtenerItemsPorBoleta(boletaId));
    }

    // Obtener un ítem por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {

        var resultado = servicioItemCarrito.obtenerPorId(id);

        if (resultado.isPresent()) {
            return ResponseEntity.ok(resultado.get());
        } else {
            return ResponseEntity.status(404).body("Ítem no encontrado");
        }
    }

    // Crear un ítem (agregar al carrito)
    @PostMapping
    public ResponseEntity<?> crearItem(@Valid @RequestBody ModeloItemCarrito item) {
        ModeloItemCarrito nuevoItem = servicioItemCarrito.guardarItem(item);
        return ResponseEntity.status(201).body(nuevoItem);
    }

    // Actualizar un ítem (cantidad, imagen, lo que sea)
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarItem(
            @PathVariable Long id,
            @Valid @RequestBody ModeloItemCarrito itemActualizado) {

        var resultado = servicioItemCarrito.obtenerPorId(id);

        if (resultado.isEmpty()) {
            return ResponseEntity.status(404).body("Ítem no encontrado");
        }

        ModeloItemCarrito itemExistente = resultado.get();

        itemExistente.setProductoId(itemActualizado.getProductoId());
        itemExistente.setNombre(itemActualizado.getNombre());
        itemExistente.setPrecio(itemActualizado.getPrecio());
        itemExistente.setImagen(itemActualizado.getImagen());
        itemExistente.setCantidad(itemActualizado.getCantidad());
        itemExistente.setBoletaId(itemActualizado.getBoletaId());

        ModeloItemCarrito actualizado = servicioItemCarrito.guardarItem(itemExistente);

        return ResponseEntity.ok(actualizado);
    }

    // Eliminar ítem
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarItem(@PathVariable Long id) {
        boolean eliminado = servicioItemCarrito.eliminarPorId(id);

        if (eliminado) {
            return ResponseEntity.ok("Ítem eliminado");
        } else {
            return ResponseEntity.status(404).body("Ítem no encontrado");
        }
    }
}
