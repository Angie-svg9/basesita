/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.basesita;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author kimberly
 */
public class Conexion {
    private static final String URL = 
            "jdbc:mysql://localhost:3306/escuela";//esa es la que esta en la base de datos de sql
    private static final String USUARIO = "root"; //static no se puede mover, final es de que es statico
    private static final String CONTRASENA = "12345";
    
    public static Connection conectar(){ //Si es estatico el metodo debe de ser estatico
        try {
            Connection conexion =  DriverManager.getConnection(
            URL,
            USUARIO,
            CONTRASENA
            );
            
            System.out.println("Conexión exitosa a MySQL");
            return conexion;
        }catch (SQLException e){
            System.out.println("Error al conectar con MMySQL");
            System.out.println(e.getMessage());
            return null;
        }
    }
}
