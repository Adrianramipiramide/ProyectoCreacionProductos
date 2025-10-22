package com.example.aplicacionOctubre.controllers;

import com.example.aplicacionOctubre.daos.DAOFactory;
import com.example.aplicacionOctubre.daos.user.DAOUserSQL;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;

@Controller
public class UserController {

    @RequestMapping()
    String index() {
        return "index.html";
    }

    @PostMapping("/crearUsuario")
    String crearUsuario(String nombre, LocalDate fecha, Model model) {
        System.out.println("El usuario " + nombre + " se ha creado");
        DAOFactory.getInstance().getDaoUser().crearUsuario(nombre, String.valueOf(fecha));
        model.addAttribute("productos", DAOFactory.getInstance().getDaoProducto().mostrarProductos());
        return "index";
    }


}
