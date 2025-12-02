package com.darkcode.spring.app.boleta.Modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.util.Date;

@Entity
@Table(name = "tabla_boletas")
public class ModeloBoleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;

    @Positive(message = "El total debe ser mayor que 0")
    private Double total;

    @NotBlank(message = "El estado es obligatorio")
    private String estado;

    public ModeloBoleta() {}

    // Constructor sin ID
    public ModeloBoleta(Date fecha, Double total, String estado) {
        this.fecha = fecha;
        this.total = total;
        this.estado = estado;
    }

    // Constructor completo
    public ModeloBoleta(Long id, Date fecha, Double total, String estado) {
        this.id = id;
        this.fecha = fecha;
        this.total = total;
        this.estado = estado;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
