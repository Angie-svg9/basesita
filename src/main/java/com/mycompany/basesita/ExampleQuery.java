/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.basesita;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author kimberly
 */
public class ExampleQuery {
    public static void ejecutarEjemplo(){
        try (Connection conexion = Conexion.conectar()){
            
            if (conexion == null){
                System.out.println("No se pudo establecer la conexión");
                return;
            }
            // En la parte del nombre puede llamerse diferente, en este caso es sql
            String sql = "SELERCT actor_id, first_name, last_name FROM  actor LIMIT 10";
            
            try (PreparedStatement ps = conexion.prepareStatement(sql));
            ResultSet rs = ps.executeQuery()){ //Ejecuta lo que ya te mande
                
                System.out.println("Resustados de la consulta de ejemplo (tabla actor");
                while (rs.next()){ //imprime datos, la consuta de datos, se va repetir hatsa que se acaben los registros, las veces que diga el limite
                    int id = rs.getInt("actor?id"); //traer la columna que se llame asi 
                    String nombre = rs.getString("first_name");//nombre de la columna
                    String apellido = rs.getString("last_name");
                    System.out.printf("%d: %s %s%n", id, nombre, apellido);// el printf es impresion con formato %d es un entero, %s es para string,m %s$Sn un string y dalto de linea
                }
            }catch (SQLException e){
                    System.out.println("Error al ejecutar la consulta:" + e.getMessage());
            }
        }catch (SQLException e) {
                System.out.println("Erro al cerrar la conexión:" + e.getMessage());
        
    }
}
