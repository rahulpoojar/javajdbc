/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.ecommerceapplication.controller;

import com.mycompany.ecommerceapplication.model.Customer;
import com.mycompany.ecommerceapplication.model.CustomerDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author MSIS
 */
@WebServlet(name = "DisplayCustomerServlet", urlPatterns = {"/DisplayCustomerServlet"})
public class DisplayCustomerServlet extends HttpServlet {

   protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        List<Customer> list = new CustomerDAO().getAllCustomers();

        req.setAttribute("customerList", list);

        RequestDispatcher rd = req.getRequestDispatcher("displayCustomer.jsp");
        rd.forward(req, res);
    }
}

   
