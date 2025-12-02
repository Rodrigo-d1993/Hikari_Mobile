import React, { useState } from "react";
import '../PruebaEstilos.css';
function Registro() {
  const [correo, setCorreo] = useState("");
  const [password, setPassword] = useState("");
  const [mensaje, setMensaje] = useState("");

  const handleRegistro = async (e) => {
  e.preventDefault();

  // ✅ Validación simple para evitar envíos vacíos
  if (!correo.trim() || !password.trim()) {
    setMensaje("Por favor completa todos los campos.");
    return;
  }

  const nuevoUsuario = {
    correo: correo,
    passwordHash: password,
    cliente: null // o un objeto si tienes datos de cliente
  };

  try {
    const response = await fetch("http://localhost:8081/api/auth/registrar", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(nuevoUsuario),
    });

    const data = await response.json();

    if (response.ok) {
      setMensaje("Registro exitoso ✅");
    } else {
      setMensaje(`Error: ${data.mensaje || "No se pudo registrar"}`);
    }
  } catch (error) {
    setMensaje("Error de conexión con el servidor 😓");
  }
};

  return (
    <div className="container">
      <h2>Registro</h2>
      <form onSubmit={handleRegistro}>
        <input
          type="email"
          placeholder="Correo"
          value={correo}
          onChange={(e) => setCorreo(e.target.value)}
        />
        <input
          type="password"
          placeholder="Contraseña"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />
        <button className="btn btn-primary" type="submit">
            <span>Registrarse</span>
        </button>
      </form>
      <p>{mensaje}</p>
    </div>
  );
}

export default Registro;