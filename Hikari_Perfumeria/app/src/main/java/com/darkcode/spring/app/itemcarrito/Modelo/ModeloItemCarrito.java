package com.darkcode.spring.app.itemcarrito.Modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "tabla_carrito")
public class ModeloItemCarrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productoId;

    @NotBlank(message = "El nombre del producto es obligatorio")
    private String nombre;

    @Positive(message = "El precio debe ser mayor que 0")
    private Double precio;

    private String imagen;

    @Positive(message = "La cantidad debe ser mayor que 0")
    private Integer cantidad;

    // Null = todavía en el carrito
    private Long boletaId;

    public ModeloItemCarrito() {}

    // Constructor sin ID
    public ModeloItemCarrito(Long productoId, String nombre, Double precio, String imagen, Integer cantidad, Long boletaId) {
        this.productoId = productoId;
        this.nombre = nombre;
        this.precio = precio;
        this.imagen = imagen;
        this.cantidad = cantidad;
        this.boletaId = boletaId;
    }

    // Constructor completo
    public ModeloItemCarrito(Long id, Long productoId, String nombre, Double precio, String imagen, Integer cantidad, Long boletaId) {
        this.id = id;
        this.productoId = productoId;
        this.nombre = nombre;
        this.precio = precio;
        this.imagen = imagen;
        this.cantidad = cantidad;
        this.boletaId = boletaId;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public Long getBoletaId() { return boletaId; }
    public void setBoletaId(Long boletaId) { this.boletaId = boletaId; }
}
