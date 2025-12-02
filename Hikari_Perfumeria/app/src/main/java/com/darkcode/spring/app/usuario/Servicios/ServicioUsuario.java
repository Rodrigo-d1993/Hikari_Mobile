package com.darkcode.spring.app.usuario.Servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.darkcode.spring.app.usuario.Modelo.ModeloUsuario;
import com.darkcode.spring.app.usuario.Repositorios.RepositorioUsuario;

@Service
public class ServicioUsuario {

    @Autowired
    private RepositorioUsuario repositorioUsuario;

    public List<ModeloUsuario> obtenerTodos() {
        return repositorioUsuario.findAll();
    }

    public ModeloUsuario guardarUsuario(ModeloUsuario usuario) {
        return repositorioUsuario.save(usuario);
    }

    public Optional<ModeloUsuario> obtenerPorId(Long id) {
        return repositorioUsuario.findById(id);
    }

    public boolean eliminarPorId(Long id) {
        if (repositorioUsuario.existsById(id)) {
            repositorioUsuario.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<ModeloUsuario> obtenerPorCorreo(String correo) {
        return Optional.ofNullable(repositorioUsuario.findByCorreo(correo));
    }

    public boolean correoExiste(String correo) {
        return repositorioUsuario.existsByCorreo(correo);
    }

    public Optional<ModeloUsuario> obtenerPorCorreoYContrasena(String correo, String contrasena) {
        return repositorioUsuario.findByCorreoAndContrasena(correo, contrasena);
    }
}
