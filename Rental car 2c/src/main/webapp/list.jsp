
<%@ page import="java.util.*" %>
<%@ page import="in.kce.wad.model.Rental" %>
<%@ page import="in.kce.wad.dao.RentalDAO" %>

<%
List<Rental> rentals = new ArrayList<>();
String error = null;

try {
    RentalDAO dao = new RentalDAO();
    rentals = dao.getAllRentals();
} catch(Exception e) {
    error = e.getMessage();
}
%>

<!DOCTYPE html>
<html>
<head>
<title>Car Rental List</title>

<style>
body {
    font-family: Arial;
    background: #eef2f7;
    padding: 30px;
}
.container {
    background: white;
    padding: 25px;
    border-radius: 8px;
}
table {
    width: 100%;
    border-collapse: collapse;
}
th, td {
    border: 1px solid #ddd;
    padding: 12px;
    text-align: center;
}
th {
    background: #dce8f1;
}
a {
    color: #24577a;
}
</style>
</head>

<body>

<div class="container">

<h2>Car Rental List (MySQL)</h2>

<% if(error != null) { %>
    <p style="color:red">
        Database Error: <%= error %>
    </p>
<% } %>

<table>

<tr>
<th>ID</th>
<th>Car Model</th>
<th>Days</th>
<th>Rate Per Day</th>
<th>Driver</th>
<th>Total Amount</th>
</tr>

<%
if(rentals.isEmpty()) {
%>

<tr>
<td colspan="6">No Records Found</td>
</tr>

<%
} else {
    for(Rental r : rentals) {
%>

<tr>
<td><%= r.getId() %></td>
<td><%= r.getCarModel() %></td>
<td><%= r.getDays() %></td>
<td>Rs. <%= r.getRatePerDay() %></td>
<td><%= r.getDriver() %></td>
<td>Rs. <%= r.getTotalAmount() %></td>
</tr>

<%
    }
}
%>

</table>

<br>

<a href="add.html">Add Another Rental</a>

<hr>

Student: 721224adda54

<br>

Server Time: <%= new java.util.Date() %>

</div>
</body>
</html>
