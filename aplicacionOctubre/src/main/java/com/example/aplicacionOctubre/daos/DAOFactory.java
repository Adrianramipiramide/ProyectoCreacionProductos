package com.example.aplicacionOctubre.daos;

import com.example.aplicacionOctubre.daos.producto.DAOProducto;
import com.example.aplicacionOctubre.daos.producto.DAOProductoSQL;
import com.example.aplicacionOctubre.daos.user.DAOUser;
import com.example.aplicacionOctubre.daos.user.DAOUserSQL;

public class DAOFactory {
    private static DAOFactory daoFactory;

    private DAOUser daoUser;

    private DAOProducto daoProducto;

    public static DAOFactory getInstance() {
        if (daoFactory == null) {
            daoFactory = new DAOFactory();
        }
        return daoFactory;
    }

    public DAOUser getDaoUser(){
        if(this.daoUser == null){
            daoUser = new DAOUserSQL();
        }
        return daoUser;
    }

    public DAOProducto getDaoProducto(){
        if(this.daoProducto == null){
            daoProducto = new DAOProductoSQL();
        }
        return daoProducto;
    }
}
