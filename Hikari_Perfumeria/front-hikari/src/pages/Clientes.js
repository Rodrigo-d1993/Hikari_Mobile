import React, { useEffect, useState } from "react";

function Clientes() {
  const [clientes, setClientes] = useState([]);
  const [cargando, setCargando] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetch("http://localhost:8081/api/clientes")
      .then((response) => {
        if (!response.ok) {
          throw new Error("No se pudo obtener la lista de clientes");
        }
        return response.json();
      })
      .then((data) => {
        setClientes(data);
        setCargando(false);
      })
      .catch((err) => {
        setError(err.message);
        setCargando(false);
      });
  }, []);

  if (cargando) return <p>Cargando clientes...</p>;
  if (error) return <p>Error: {error}</p>;

  return (
    <div className="container">
      <h2>Lista de Clientes</h2>
      <ul>
        {clientes.map((cliente, index) => (
          <li key={index}>{cliente.nombre || cliente.correo || "Cliente sin nombre"}</li>
        ))}
      </ul>
    </div>
  );
}

export default Clientes;