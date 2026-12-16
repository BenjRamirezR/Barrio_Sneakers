package com.duoc.barrio_sneakers.model;

public class Running extends Zapatilla {

    private String pisada;
    private String amortiguacion;
    private String terreno;

    public Running(String sku, String marca, String modelo, int talla, int precioBase, String estado, int cantidad,
                   String pisada, String amortiguacion, String terreno) {
        super(sku, marca, modelo, talla, precioBase, estado, cantidad);
        this.pisada = pisada;
        this.amortiguacion = amortiguacion;
        this.terreno = terreno;
    }

    public String getPisada() {
        return pisada;
    }

    public void setPisada(String pisada) {
        this.pisada = pisada;
    }

    public String getAmortiguacion() {
        return amortiguacion;
    }

    public void setAmortiguacion(String amortiguacion) {
        this.amortiguacion = amortiguacion;
    }

    public String getTerreno() {
        return terreno;
    }

    public void setTerreno(String terreno) {
        this.terreno = terreno;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 1.15;
    }

    @Override
    public boolean verificarAptitudVenta() {
        return getPrecioBase() >= 30000;
    }

    @Override
    public String getTipo() {
        return "Running";
    }
}
