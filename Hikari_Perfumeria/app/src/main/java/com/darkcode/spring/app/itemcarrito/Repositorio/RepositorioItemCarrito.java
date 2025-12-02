package com.darkcode.spring.app.itemcarrito.Repositorio;

import com.darkcode.spring.app.itemcarrito.Modelo.ModeloItemCarrito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepositorioItemCarrito extends JpaRepository<ModeloItemCarrito, Long> {

    // Items que aún están en el carrito (boletaId == null)
    List<ModeloItemCarrito> findByBoletaIdIsNull();

    // Items que pertenecen a una boleta específica
    List<ModeloItemCarrito> findByBoletaId(Long boletaId);

    // Eliminar todos los items de una boleta (por si necesitas)
    void deleteByBoletaId(Long boletaId);
}
