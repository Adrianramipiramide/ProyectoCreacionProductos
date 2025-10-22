package com.example.aplicacionOctubre.daos.user;

import com.example.aplicacionOctubre.classes.User;
import com.example.aplicacionOctubre.daos.BDConnector;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class DAOUserSQL implements DAOUser{
    @Override
    public void crearUsuario(String nombre, String fechaNacimiento) {

        String consulta = "insert into User (nombre,fechaNacimiento) values (?,?);";
        try{
            PreparedStatement statement = BDConnector.getInstance().prepareStatement(consulta);
            statement.setString(1,nombre);
            statement.setString(2,fechaNacimiento);

            statement.execute();
        }catch(SQLException e){
            e.printStackTrace();
        }

    }


}
