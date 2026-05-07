<%-- 
    Document   : addCustomer
    Created on : 17-Mar-2026, 6:24:38 am
    Author     : MSIS
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Customer</title>
</head>
<body>

<h2>Add Customer</h2>

<form action="InsertCustomerServlet" method="post">

    Name: <input type="text" name="name" required><br><br>
    Email: <input type="text" name="email" required><br><br>
    Phone: <input type="text" name="phone" required><br><br>
    Address: <input type="text" name="address" required><br><br>

    <input type="submit" value="Add Customer">

</form>

<br>
<a href="DisplayCustomerServlet">View Customers</a>

</body>
</html>
