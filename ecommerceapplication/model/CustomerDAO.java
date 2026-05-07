/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecommerceapplication.model;
import com.mycompany.ecommerceapplication.util.DBUtil;
import com.mycompany.ecommerceapplication.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author MSIS
 */
public class CustomerDAO {

        // INSERT
    public void insertCustomer(Customer c) {

        try (Connection con = DBUtil.getConnection()) {

            String sql = "INSERT INTO customer(name,email,phone,address) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getPhone());
            ps.setString(4, c.getAddress());

            ps.executeUpdate();

        } catch (Exception e) {
        }
    }

    // DISPLAY
    public List<Customer> getAllCustomers() {

        List<Customer> list = new ArrayList<>();

        try (Connection con = DBUtil.getConnection()) {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM customer");

            while (rs.next()) {

                Customer c = new Customer();

                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setEmail(rs.getString("email"));
                c.setPhone(rs.getString("phone"));
                c.setAddress(rs.getString("address"));

                list.add(c);
            }

        } catch (Exception e) {
        }

        return list;
    }

    // DELETE
    public void deleteCustomer(int id) {

        try (Connection con = DBUtil.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM customer WHERE id=?");

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
        }
    }

    // UPDATE
    public void updateCustomer(Customer c) {

        try (Connection con = DBUtil.getConnection()) {

            String sql = "UPDATE customer SET name=?,email=?,phone=?,address=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getPhone());
            ps.setString(4, c.getAddress());
            ps.setInt(5, c.getId());

            ps.executeUpdate();

        } catch (Exception e) {
        }
    }
    
}
   

