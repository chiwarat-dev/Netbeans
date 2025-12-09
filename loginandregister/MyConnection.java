package com.cpe3243.loginandregister;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;


public class MyConnection {
    
    
    // create a function to connect with mysql database
    
    public static Connection getConnection(){
     
        Connection con = null;
        
        try 
        {
            //Class.forName("com.mysql.jdbc.Driver");
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch(Exception e)
        {
            System.out.println("Error!!!!!!" + e);
        }
        try 
        {
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/java_login_register?useSSL=false","root","engineer");
            System.out.println("Connected!");       
        }
        catch(SQLException e) 
        {
            System.out.println("Error!!!!!!" + e);
        } 
       
        return con;
    }
    
}

