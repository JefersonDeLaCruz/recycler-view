package com.example.recycler_view.models;

public class Producto {

    private int imagen;
    private String nombre;

    private double precio;

    public Producto(int imagen, String nombre, double precio) {
        this.imagen = imagen;
        this.nombre = nombre;
        this.precio = precio;
    }


    public int getImagen() {
        return imagen;
    }

    public void setImagen(int imagen) {
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
