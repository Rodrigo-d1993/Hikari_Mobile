package com.darkcode.spring.app.boleta.DTO;

import com.darkcode.spring.app.boleta.Modelo.ModeloBoleta;
import com.darkcode.spring.app.itemcarrito.Modelo.ModeloItemCarrito;

import java.util.List;

public class BoletaConItems {

    private ModeloBoleta boleta;
    private List<ModeloItemCarrito> items;

    public BoletaConItems() {}

    public BoletaConItems(ModeloBoleta boleta, List<ModeloItemCarrito> items) {
        this.boleta = boleta;
        this.items = items;
    }

    public ModeloBoleta getBoleta() { return boleta; }
    public void setBoleta(ModeloBoleta boleta) { this.boleta = boleta; }

    public List<ModeloItemCarrito> getItems() { return items; }
    public void setItems(List<ModeloItemCarrito> items) { this.items = items; }
}
