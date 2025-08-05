<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false" %>
 <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ShipReservation</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/css/bootstrap.min.css">
<style type="text/css">
header{
	text-align: center;
	background-color: black;
}
h2{
color: white}
h1{
margin-top:20px;
text-align: center;
}
body {
	background-color: lightblue;
}
th{
text-align: center;
}
body{
background-image: url("../bg1.jpeg");
background-size: 115%;}
tbody{
box-shadow: 0 0 20px rgb(11 11 11 / 15%);}
.table{
width: 90vw;
margin: 20px 20px 20px 73px;}
</style>
</head>

<body>
<header>
<h2>Ship Reservation</h2>
</header>
<a href="/backMenu" class="btn btn-primary">Back</a>
<c:if test="${list.size()>0}">
<h1>Ship List</h1>
<table class="table table-bordered table-striped" >
<tr>
<th>Ship Id</th>
<th>Ship Name</th>
<th>Ship Model</th>
<th>ShipCapacity</th>
<th>Ship Speed per hour</th>
</tr>
 <c:forEach items="${list}" var="ship">
    <tr>
      <td>${ship.shipId}</td>
      <td>${ship.shipName}</td>
      <td>${ship.shipModel }</td>
      <td>${ship.shipCapacity }</td>
      <td style="font: bold;">${ship.perKm }</td>
    </tr>
</c:forEach>
</table>
</c:if>
</body>
</html>