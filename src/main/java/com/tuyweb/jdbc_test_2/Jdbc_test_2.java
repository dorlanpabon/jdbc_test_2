package com.tuyweb.jdbc_test_2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Jdbc_test_2 {
    
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbc_test_2";
        String user = "root";
        String pass = "";
        
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            Statement stmt = conn.createStatement();
            
            stmt.execute("INSERT INTO `usuario` (`id`, `correo`, `clave`) "
                    + "VALUES (NULL, 'prueba@gmail.com', '321');");
            
            ResultSet rs = stmt.executeQuery("SELECT * FROM `usuario`");
            while(rs.next()){
                System.out.print(rs.getString("correo"));
                System.out.println(rs.getString("clave"));
            }
            
            stmt.execute("UPDATE `usuario` SET `correo` = 'actualizacion@gmail.com' "
                    + "WHERE `usuario`.`correo` = 'prueba@gmail.com';");
            
            stmt.execute("DELETE FROM usuario WHERE correo = 'actualizacion@gmail.com'");
        } catch (SQLException ex) {
            Logger.getLogger(Jdbc_test_2.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}