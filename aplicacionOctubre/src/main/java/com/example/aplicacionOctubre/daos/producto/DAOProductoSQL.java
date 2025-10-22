package com.example.aplicacionOctubre.daos.producto;


import com.example.aplicacionOctubre.classes.Conservacion;
import com.example.aplicacionOctubre.classes.Producto;
import com.example.aplicacionOctubre.daos.BDConnector;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DAOProductoSQL implements DAOProducto {


    @Override
    public void crearProducto(String nombre, double precio, Conservacion conservacion) {
        String consulta = "insert into Producto (nombre,precio,conservacion) values (?,?,?)";

        try {
            PreparedStatement statement = BDConnector.getInstance().prepareStatement(consulta);
            statement.setString(1, nombre);
            statement.setDouble(2, precio);
            statement.setString(3, String.valueOf(conservacion));
            statement.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Producto> mostrarProductos() {
        List<Producto> productos = new ArrayList<>();
        String consulta = "select * from Producto";

        try {
            PreparedStatement statement = BDConnector.getInstance().prepareStatement(consulta);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                Double precio = rs.getDouble("precio");
                Conservacion conservacion = Conservacion.valueOf(rs.getString("conservacion"));
                Producto p = new Producto(id, nombre, precio, conservacion);
                productos.add(p);
                System.out.println(p);
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productos;
    }

    @Override
    public List<Producto> ordenarProducto() {
        List<Producto> listaOrdenanda = new ArrayList<>();
        String consulta = "select * from Producto order by nombre ASC";
        try {
            PreparedStatement statement = BDConnector.getInstance().prepareStatement(consulta);

            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                Double precio = rs.getDouble("precio");
                Conservacion conservacion = Conservacion.valueOf(rs.getString("conservacion"));
                Producto p = new Producto(id,nombre,precio,conservacion);
                listaOrdenanda.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaOrdenanda;
    }

    @Override
    public List<Producto> filtrarPorNombre(String busqueda) {
        List<Producto> listaFiltrada = new ArrayList<>();
        String consulta = "select * from Producto where nombre like ?";
        try {
            PreparedStatement statement = BDConnector.getInstance().prepareStatement(consulta);
            statement.setString(1,"%"+busqueda+"%");
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                Double precio = rs.getDouble("precio");
                Conservacion conservacion = Conservacion.valueOf(rs.getString("conservacion"));
                Producto p = new Producto(id,nombre,precio,conservacion);
                listaFiltrada.add(p);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return listaFiltrada;
    }


}
