/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecommerceapplication.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author MSIS
 */
public class DBUtil {
 private static final String URL = "jdbc:mysql://localhost:3306/ecommerce";
    private static final String USER = "root";   // change if needed
    private static final String PASS = "   ";   // change if needed

    public static Connection getConnection() {

        Connection con = null;

        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = (Connection) DriverManager.getConnection(URL, USER, PASS);

            System.out.println("DB Connected!");

        } catch (ClassNotFoundException | SQLException e) {
        }

        return con;
    }
}  

    

