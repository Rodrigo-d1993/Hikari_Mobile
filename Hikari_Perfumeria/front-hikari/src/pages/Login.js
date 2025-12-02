import React, { useState } from "react";
import { useNavigate } from "react-router-dom"; // ⬅️ Importar esto
import '../PruebaEstilos.css';

function Login() {
  const [correo, setCorreo] = useState("");
  const [password, setPassword] = useState("");
  const [mensaje, setMensaje] = useState("");
  const [loading, setLoading] = useState(false);

  const navigate = useNavigate(); // ⬅️ Hook para redirigir

  const handleLogin = async (e) => {
    e.preventDefault();
    setMensaje("");
    setLoading(true);

    try {
      const response = await fetch("http://localhost:8081/api/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ correo, contrasena: password }),
      });

      const data = await response.json();
      setLoading(false);
      setPassword("");

      if (response.ok) {
        setMensaje(`✅ ¡Bienvenido, ${data.correo}! ${data.mensaje || ""}`);
        navigate("/clientes"); // ⬅️ Redirige a la lista de clientes
      } else {
        setMensaje(`❌ Error: ${data.mensaje || "Credenciales incorrectas"}`);
      }
    } catch (error) {
      setLoading(false);
      setMensaje("⚠️ Error de conexión con el servidor.");
    }
  };

  return (
    <div className="container">
      <h2>Login</h2>
      <form onSubmit={handleLogin}>
        <input
          type="email"
          placeholder="Correo"
          value={correo}
          onChange={(e) => setCorreo(e.target.value)}
          required
        />
        <input
          type="password"
          placeholder="Contraseña"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
        />
        <button className="btn btn-primary" type="submit" disabled={loading}>
          {loading ? "Iniciando sesión..." : "Iniciar sesión"}
        </button>
      </form>
      {mensaje && <p>{mensaje}</p>}
    </div>
  );
}

export default Login;