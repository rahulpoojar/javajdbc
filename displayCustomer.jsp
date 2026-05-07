<%-- 
    Document   : displayCustomer
    Created on : 17-Mar-2026, 6:26:09 am
    Author     : MSIS
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Customer List</title>
</head>
<body>

<h2>Customer List</h2>

<a href="addCustomer.jsp">Add New Customer</a>
<br><br>

<table border="1">

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Phone</th>
    <th>Address</th>
    <th>Delete</th>
    <th>Update</th>
</tr>

<%
List<Customer> list = (List<Customer>) request.getAttribute("customerList");

if(list != null){
    for(Customer c : list){
%>

<tr>
    <td><%=c.getId()%></td>
    <td><%=c.getName()%></td>
    <td><%=c.getEmail()%></td>
    <td><%=c.getPhone()%></td>
    <td><%=c.getAddress()%></td>

    <td>
        <a href="DeleteCustomerServlet?id=<%=c.getId()%>">Delete</a>
    </td>

    <td>
        <a href="updateCustomer.jsp?id=<%=c.getId()%>&name=<%=c.getName()%>&email=<%=c.getEmail()%>&phone=<%=c.getPhone()%>&address=<%=c.getAddress()%>">
            Update
        </a>
    </td>
</tr>

<%
    }
}
%>

</table>

<br>
<a href="index.html">Home</a>

</body>
</html>