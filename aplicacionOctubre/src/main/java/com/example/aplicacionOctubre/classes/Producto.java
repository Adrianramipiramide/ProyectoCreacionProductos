package com.example.aplicacionOctubre.classes;

public class Producto {
    int id ;
    String nombre;
    double precio;

    Conservacion conservacion;

    public Producto(int id, String nombre, double precio, Conservacion conservacion) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.conservacion = conservacion;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public Conservacion getConservacion() {
        return conservacion;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", conservacion=" + conservacion +
                '}';
    }
}
