package com.darkcode.spring.app.boleta.Servicio;

import com.darkcode.spring.app.boleta.Modelo.ModeloBoleta;
import com.darkcode.spring.app.boleta.Repositorio.RepositorioBoleta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioBoleta {

    @Autowired
    private RepositorioBoleta repositorioBoleta;

    // Obtener todas las boletas
    public List<ModeloBoleta> obtenerTodas() {
        return repositorioBoleta.findAll();
    }

    // Obtener boletas por estado (pendiente, pagado, etc.)
    public List<ModeloBoleta> obtenerPorEstado(String estado) {
        return repositorioBoleta.findByEstado(estado);
    }

    // Obtener boleta por ID
    public Optional<ModeloBoleta> obtenerPorId(Long id) {
        return repositorioBoleta.findById(id);
    }

    // Crear o actualizar boleta
    public ModeloBoleta guardarBoleta(ModeloBoleta boleta) {
        return repositorioBoleta.save(boleta);
    }

    // Eliminar boleta por ID
    public boolean eliminarPorId(Long id) {
        if (repositorioBoleta.existsById(id)) {
            repositorioBoleta.deleteById(id);
            return true;
        }
        return false;
    }
}
