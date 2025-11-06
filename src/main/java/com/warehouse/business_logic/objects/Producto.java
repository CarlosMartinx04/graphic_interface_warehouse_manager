package com.warehouse.business_logic.objects;

public class Producto {
    private String codigo;
    private String nombre;
    private double peso;    // en kilogramos
    private double ancho;   // en cm
    private double alto;    // en cm
    private double largo;   // en cm

    public Producto(String codigo, String nombre, double peso, double ancho, double alto, double largo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.peso = peso;
        this.ancho = ancho;
        this.alto = alto;
        this.largo = largo;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPeso() { return peso; }
    public double volumen() {
        return (ancho * alto * largo) / 1_000_000.0; // volumen en m³
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public void setAlto(double alto) {
        this.alto = alto;
    }

    public void setLargo(double largo) {
        this.largo = largo;
    }

    @Override
    public String toString() {
        return nombre + " (" + codigo + ")";
    }
}
