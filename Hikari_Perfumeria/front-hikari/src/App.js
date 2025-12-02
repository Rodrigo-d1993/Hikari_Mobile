import { BrowserRouter as Router, Routes, Route, Link } from "react-router-dom";
import Login from "./pages/Login";
import Registro from "./pages/Registro";
import Clientes from "./pages/Clientes";
import './PruebaEstilos.css';

function App() {
  return (
    <Router>
      <nav className="nav-rosa">
        <Link to="/" className="nav-link">Registro</Link>
        <span className="nav-separator">|</span>
        <Link to="/login" className="nav-link">Iniciar sesión</Link>
      </nav>
      <Routes>
        <Route path="/" element={<Registro />} />
        <Route path="/login" element={<Login />} />
        <Route path="/clientes" element={<Clientes />} />
      </Routes>
    </Router>
  );
}

export default App;
