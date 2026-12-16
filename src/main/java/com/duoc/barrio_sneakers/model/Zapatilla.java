package com.duoc.barrio_sneakers.model;

public abstract class Zapatilla implements IInspeccionable {

    private String sku;
    private String marca;
    private String modelo;
    private int talla;
    private int precioBase;
    private String estado;
    private int cantidad;

    public Zapatilla(String sku, String marca, String modelo, int talla, int precioBase, String estado, int cantidad) {
        this.sku = sku;
        this.marca = marca;
        this.modelo = modelo;
        this.talla = talla;
        this.precioBase = precioBase;
        this.estado = estado;
        this.cantidad = cantidad;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getTalla() {
        return talla;
    }

    public void setTalla(int talla) {
        this.talla = talla;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(int precioBase) {
        this.precioBase = precioBase;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public abstract double calcularPrecioFinal();

    public abstract String getTipo();
}
