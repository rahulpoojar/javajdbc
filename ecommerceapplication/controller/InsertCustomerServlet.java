/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.ecommerceapplication.controller;

import com.mycompany.ecommerceapplication.model.Customer;
import com.mycompany.ecommerceapplication.model.CustomerDAO;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author MSIS
 */
@WebServlet(name = "InsertCustomerServlet", urlPatterns = {"/InsertCustomerServlet"})

public class InsertCustomerServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String address = req.getParameter("address");

        Customer c = new Customer(name, email, phone, address);

        new CustomerDAO().insertCustomer(c);

        res.sendRedirect("DisplayCustomerServlet");
    }
}          
   
