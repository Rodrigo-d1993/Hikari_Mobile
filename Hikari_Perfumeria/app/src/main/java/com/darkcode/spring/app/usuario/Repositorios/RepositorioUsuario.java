package com.darkcode.spring.app.usuario.Repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.darkcode.spring.app.usuario.Modelo.ModeloUsuario;

public interface RepositorioUsuario extends JpaRepository<ModeloUsuario, Long> {

    ModeloUsuario findByCorreo(String correo);

    boolean existsByCorreo(String correo);

    Optional<ModeloUsuario> findByCorreoAndContrasena(String correo, String contrasena);
}
