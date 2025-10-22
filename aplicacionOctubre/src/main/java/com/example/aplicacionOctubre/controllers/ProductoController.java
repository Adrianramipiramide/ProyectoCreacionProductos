package com.example.aplicacionOctubre.controllers;

import com.example.aplicacionOctubre.classes.Conservacion;
import com.example.aplicacionOctubre.classes.Producto;
import com.example.aplicacionOctubre.daos.DAOFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ProductoController {

    @PostMapping("/crearProducto")
    String crearProducto(String nombre,double precio, Conservacion conservacion, Model model){

        DAOFactory.getInstance().getDaoProducto().crearProducto(nombre,precio,conservacion);
        System.out.println("El producto " + nombre + " se ha creado correctamente");
        model.addAttribute("productos",DAOFactory.getInstance().getDaoProducto().mostrarProductos());
        return "index";
    }

    @GetMapping("/mostrarProductos")
    String mostrarProductos(Model model){
     List<Producto> listaP = DAOFactory.getInstance().getDaoProducto().mostrarProductos();
        model.addAttribute("productos",listaP);


        return "index";
    }

    @GetMapping("ordenar")
    public String ordenar(Model model){

        model.addAttribute("productos", DAOFactory.getInstance().getDaoProducto().ordenarProducto());
        return "index";
    }

    @GetMapping("filtrar")
    public String filtrar(String filtrar,Model model){
        model.addAttribute("productos",DAOFactory.getInstance().getDaoProducto().filtrarPorNombre(filtrar));
        return "index";
    }
}