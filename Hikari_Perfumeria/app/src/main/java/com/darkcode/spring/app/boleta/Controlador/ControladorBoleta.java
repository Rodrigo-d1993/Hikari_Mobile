package com.darkcode.spring.app.boleta.Controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.darkcode.spring.app.boleta.DTO.BoletaConItems;
import com.darkcode.spring.app.boleta.Modelo.ModeloBoleta;
import com.darkcode.spring.app.boleta.Servicio.ServicioBoleta;
import com.darkcode.spring.app.itemcarrito.Servicio.ServicioItemCarrito;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/boletas")
@Validated
@CrossOrigin(origins = "*")
public class ControladorBoleta {

    @Autowired
    private ServicioBoleta servicioBoleta;

    @Autowired
    private ServicioItemCarrito servicioItemCarrito;

    // Obtener todas las boletas
    @GetMapping
    public ResponseEntity<List<ModeloBoleta>> listarBoletas() {
        return ResponseEntity.ok(servicioBoleta.obtenerTodas());
    }

    // Obtener boletas por estado (pendiente, pagado, etc.)
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ModeloBoleta>> listarPorEstado(@PathVariable String estado) {
        return ResponseEntity.ok(servicioBoleta.obtenerPorEstado(estado));
    }

    // Obtener boleta por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerBoletaPorId(@PathVariable Long id) {

        var resultado = servicioBoleta.obtenerPorId(id);

        if (resultado.isPresent()) {
            return ResponseEntity.ok(resultado.get());
        } else {
            return ResponseEntity.status(404).body("Boleta no encontrada");
        }
    }

    // NUEVO: Obtener boleta + items asociados
    @GetMapping("/{id}/items")
    public ResponseEntity<?> obtenerBoletaConItems(@PathVariable Long id) {

        var resultado = servicioBoleta.obtenerPorId(id);

        if (resultado.isEmpty()) {
            return ResponseEntity.status(404).body("Boleta no encontrada");
        }

        var boleta = resultado.get();
        var items = servicioItemCarrito.obtenerItemsPorBoleta(id);

        BoletaConItems respuesta = new BoletaConItems(boleta, items);

        return ResponseEntity.ok(respuesta);
    }

    // Crear boleta
    @PostMapping
    public ResponseEntity<?> crearBoleta(@Valid @RequestBody ModeloBoleta boleta) {
        ModeloBoleta nuevaBoleta = servicioBoleta.guardarBoleta(boleta);
        return ResponseEntity.status(201).body(nuevaBoleta);
    }

    // Actualizar boleta
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarBoleta(
            @PathVariable Long id,
            @Valid @RequestBody ModeloBoleta boletaActualizada) {

        var resultado = servicioBoleta.obtenerPorId(id);

        if (resultado.isEmpty()) {
            return ResponseEntity.status(404).body("Boleta no encontrada");
        }

        ModeloBoleta boletaExistente = resultado.get();

        boletaExistente.setFecha(boletaActualizada.getFecha());
        boletaExistente.setTotal(boletaActualizada.getTotal());
        boletaExistente.setEstado(boletaActualizada.getEstado());

        ModeloBoleta actualizado = servicioBoleta.guardarBoleta(boletaExistente);

        return ResponseEntity.ok(actualizado);
    }

    // Eliminar boleta
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarBoleta(@PathVariable Long id) {
        boolean eliminado = servicioBoleta.eliminarPorId(id);

        if (eliminado) {
            return ResponseEntity.ok("Boleta eliminada");
        } else {
            return ResponseEntity.status(404).body("Boleta no encontrada");
        }
    }
}
