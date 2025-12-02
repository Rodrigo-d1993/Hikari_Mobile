package com.darkcode.spring.app.producto.Servicio;

import com.darkcode.spring.app.producto.Modelo.ModeloProducto;
import com.darkcode.spring.app.producto.Repositorio.RepositorioProducto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioProducto {

    @Autowired
    private RepositorioProducto repositorioProducto;

    // Obtener todos los productos
    public List<ModeloProducto> obtenerTodos() {
        return repositorioProducto.findAll();
    }

    // Obtener producto por ID
    public Optional<ModeloProducto> obtenerPorId(Long id) {
        return repositorioProducto.findById(id);
    }

    // Guardar producto nuevo o actualizar existente
    public ModeloProducto guardarProducto(ModeloProducto producto) {
        return repositorioProducto.save(producto);
    }

    // Eliminar producto por ID
    public boolean eliminarPorId(Long id) {
        if (repositorioProducto.existsById(id)) {
            repositorioProducto.deleteById(id);
            return true;
        }
        return false;
    }

    // Verificar si existe un producto con cierto nombre
    public boolean nombreExiste(String nombre) {
        return repositorioProducto.existsByNombre(nombre);
    }
}
