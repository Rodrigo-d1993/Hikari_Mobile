package com.darkcode.spring.app.boleta.Repositorio;

import com.darkcode.spring.app.boleta.Modelo.ModeloBoleta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepositorioBoleta extends JpaRepository<ModeloBoleta, Long> {

    // Buscar por estado (opcional pero útil)
    List<ModeloBoleta> findByEstado(String estado);
}
