
package com.mycompany.aula06;

import java.sql.*;


public class Aula06 {
    
    private static final String URL = "jdbc:mysql//localhost:3306/db_java";
    private static final String USER  = "root";
    private static final String SENHA = "1234";
    
    public static Connection conectar() {
        try {
        Connection conexao = DriverManager.getConnection(URL, USER, SENHA);
        return conexao;
        } catch (SQLException e){
            return null;
        }
        
    }
    
    public static void main(String[] args) {
        

     
        
    }
}
