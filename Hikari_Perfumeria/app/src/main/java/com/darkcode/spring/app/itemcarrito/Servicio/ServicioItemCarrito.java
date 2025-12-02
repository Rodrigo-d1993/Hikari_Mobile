package com.darkcode.spring.app.itemcarrito.Servicio;

import com.darkcode.spring.app.itemcarrito.Modelo.ModeloItemCarrito;
import com.darkcode.spring.app.itemcarrito.Repositorio.RepositorioItemCarrito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioItemCarrito {

    @Autowired
    private RepositorioItemCarrito repositorioItemCarrito;

    // Obtener todos los ítems (carrito + boletas)
    public List<ModeloItemCarrito> obtenerTodos() {
        return repositorioItemCarrito.findAll();
    }

    // Obtener ítems que aún están en el carrito (boletaId = null)
    public List<ModeloItemCarrito> obtenerItemsDelCarrito() {
        return repositorioItemCarrito.findByBoletaIdIsNull();
    }

    // Obtener ítems asociados a una boleta
    public List<ModeloItemCarrito> obtenerItemsPorBoleta(Long boletaId) {
        return repositorioItemCarrito.findByBoletaId(boletaId);
    }

    // Obtener ítem por ID
    public Optional<ModeloItemCarrito> obtenerPorId(Long id) {
        return repositorioItemCarrito.findById(id);
    }

    // Guardar o actualizar un ítem
    public ModeloItemCarrito guardarItem(ModeloItemCarrito item) {
        return repositorioItemCarrito.save(item);
    }

    // Eliminar un ítem por ID
    public boolean eliminarPorId(Long id) {
        if (repositorioItemCarrito.existsById(id)) {
            repositorioItemCarrito.deleteById(id);
            return true;
        }
        return false;
    }

    // Eliminar todos los ítems de una boleta
    public void eliminarItemsPorBoleta(Long boletaId) {
        repositorioItemCarrito.deleteByBoletaId(boletaId);
    }
}
