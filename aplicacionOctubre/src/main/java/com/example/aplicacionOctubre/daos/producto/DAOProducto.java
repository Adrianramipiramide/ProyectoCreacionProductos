package com.example.aplicacionOctubre.daos.producto;

import com.example.aplicacionOctubre.classes.Conservacion;
import com.example.aplicacionOctubre.classes.Producto;

import java.util.List;

public interface DAOProducto  {

    public void crearProducto(String nombre, double precio, Conservacion conservacion);

    public List<Producto> mostrarProductos();

    public List<Producto> ordenarProducto();

    public List<Producto> filtrarPorNombre(String busqueda);

}
