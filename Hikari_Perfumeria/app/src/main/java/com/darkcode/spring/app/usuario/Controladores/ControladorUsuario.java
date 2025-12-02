package com.darkcode.spring.app.usuario.Controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.darkcode.spring.app.usuario.Modelo.LoginRequest;
import com.darkcode.spring.app.usuario.Modelo.ModeloUsuario;
import com.darkcode.spring.app.usuario.Modelo.RegistroRequest;
import com.darkcode.spring.app.usuario.Servicios.ServicioUsuario;

import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
@Validated
@CrossOrigin(origins = "*") // Permite que tu app Android se conecte
public class ControladorUsuario {
    @PostConstruct
    public void init() {
    System.out.println(">>> SECURITY CONFIG ACTIVADA <<<");
        }

    @Autowired
    private ServicioUsuario servicioUsuario;

    // Obtener todos los usuarios
    @GetMapping
    public ResponseEntity<List<ModeloUsuario>> listarUsuarios() {
        return ResponseEntity.ok(servicioUsuario.obtenerTodos());
    }

    // Obtener usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerUsuarioPorId(@PathVariable Long id) {

    var resultado = servicioUsuario.obtenerPorId(id);

    if (resultado.isPresent()) {
        return ResponseEntity.ok(resultado.get());
    } else {
        return ResponseEntity.status(404).body("Usuario no encontrado");
        }
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
    var usuario = servicioUsuario.obtenerPorCorreoYContrasena(req.getCorreo(), req.getContrasena());
    
    if (usuario.isPresent()) {
        return ResponseEntity.ok(usuario.get());
    } else {
        return ResponseEntity.status(401).body("Credenciales incorrectas");
    }
    }

    // Crear usuario
    @PostMapping
    public ResponseEntity<?> crearUsuario(@Valid @RequestBody RegistroRequest req) {

    if (servicioUsuario.correoExiste(req.getCorreo())) {
        return ResponseEntity.status(409).body("El correo ya está registrado");
    }

    ModeloUsuario nuevo = new ModeloUsuario(
        req.getNombre(),
        req.getApellido(),
        req.getFechaNacimiento(),
        req.getCorreo(),
        req.getContrasena(),
        req.getImagenPerfilUri()
    );

    ModeloUsuario guardado = servicioUsuario.guardarUsuario(nuevo);

    return ResponseEntity.status(201).body(guardado);
  }

    // Actualizar usuario
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarUsuario(
        @PathVariable Long id,
        @Valid @RequestBody ModeloUsuario usuarioActualizado) {

    var resultado = servicioUsuario.obtenerPorId(id);

    if (resultado.isEmpty()) {
        return ResponseEntity.status(404).body("Usuario no encontrado");
    }

    ModeloUsuario usuarioExistente = resultado.get();

    usuarioExistente.setNombre(usuarioActualizado.getNombre());
    usuarioExistente.setApellido(usuarioActualizado.getApellido());
    usuarioExistente.setFechaNacimiento(usuarioActualizado.getFechaNacimiento());
    usuarioExistente.setCorreo(usuarioActualizado.getCorreo());
    usuarioExistente.setContrasena(usuarioActualizado.getContrasena());
    usuarioExistente.setImagenPerfilUri(usuarioActualizado.getImagenPerfilUri());

    ModeloUsuario actualizado = servicioUsuario.guardarUsuario(usuarioExistente);

    return ResponseEntity.ok(actualizado);
}


    // Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarUsuario(@PathVariable Long id) {
        boolean eliminado = servicioUsuario.eliminarPorId(id);

        if (eliminado) {
            return ResponseEntity.ok("Usuario eliminado");
        } else {
            return ResponseEntity.status(404).body("Usuario no encontrado");
        }
    }
}
