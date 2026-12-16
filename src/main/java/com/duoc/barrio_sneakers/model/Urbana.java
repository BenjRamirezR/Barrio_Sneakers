package com.duoc.barrio_sneakers.model;

public class Urbana extends Zapatilla {

    private String material;
    private String cana;

    public Urbana(String sku, String marca, String modelo, int talla, int precioBase, String estado, int cantidad,
                  String material, String cana) {
        super(sku, marca, modelo, talla, precioBase, estado, cantidad);
        this.material = material;
        this.cana = cana;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getCana() {
        return cana;
    }

    public void setCana(String cana) {
        this.cana = cana;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 1.12;
    }

    @Override
    public boolean verificarAptitudVenta() {
        return getPrecioBase() >= 25000;
    }

    @Override
    public String getTipo() {
        return "Urbana";
    }
}
