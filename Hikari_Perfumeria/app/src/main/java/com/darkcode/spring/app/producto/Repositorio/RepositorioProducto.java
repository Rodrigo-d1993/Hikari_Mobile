package com.darkcode.spring.app.producto.Repositorio;
import org.springframework.data.jpa.repository.JpaRepository;
import com.darkcode.spring.app.producto.Modelo.ModeloProducto;
public interface RepositorioProducto extends JpaRepository<ModeloProducto, Long> {
    // Ejemplo útil para el futuro:
    boolean existsByNombre(String nombre);
}
