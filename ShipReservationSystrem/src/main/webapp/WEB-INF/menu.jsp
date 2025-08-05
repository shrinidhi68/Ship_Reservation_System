<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
font-style: oblique;
}
body {
	background-color: lightblue;
}
th{
text-align: center;
}
body{
background-image: url("bg1.jpeg");
background-size: 115%;}

nav {
border-radius: 62px;
display: flex;
align-items: center;
background-color:black; }
nav ul {
flex:1;
text-align: right;
margin: 0px 22px;}
nav ul li{
display: inline-block;
list-style: none;
margin: 10px 10px}
nav ul li a{
font-weight: bold;
font-size: 20px;
text-decoration: none;
color: orange;}
tbody{
box-shadow: 0 0 20px rgb(11 11 11 / 15%);}
.table{
width: 90vw;
margin: 20px 20px 20px 73px;}
#logo{
font-weight: bold;
font-size: 200%;
    margin: 0px 0px 0px 35px;
color: orange;}
#container{
margin: 20px;}

</style>
</head>

<body>

<div id="container">
<nav> 
<div id="logo">
Ship Reservation
</div>
<ul>
<li><a href="/login/addship" >Add Ship</a></li>
<li><a href="/login/viewShip" >View Ships</a></li>
<li><a href="/viewBookingPage" >View BookingDetails</a></li>
<li><a href="/logout" >Logout</a></li>
<li><a href="/changePasswordPage">Change Password</a></li>

</ul>
</nav>
</div>

<c:if test="${list.size()>0}">
<h1>Ship List</h1>
<table class="table table-bordered table-striped" >
<tr>
<th>Ship Id</th>
<th>Ship Name</th>
<th>Ship Model</th>
<th>ShipCapacity</th>
<th>Ship Speed per hour</th>
<th colspan="2">Actions</th>
</tr>
 <c:forEach items="${list}" var="ship">
    <tr>
      <td>${ship.shipId}</td>
      <td>${ship.shipName}</td>
      <td>${ship.shipModel }</td>
      <td>${ship.shipCapacity }</td>
      <td>${ship.perKm }</td>
      <td><a href="/delete?id=${ship.shipId }" class="btn btn-danger" onclick="return confirm('Are you sure you want to delete this ${ship.shipId }?');">Delete</a></td>
      <td ><a href="/login/updatePage?id=${ship.shipId}&name=${ship.shipName}&model=${ship.shipModel}&capacity=${ship.shipCapacity}&km=${ship.perKm}" class="btn btn-primary">Update</a></td>
    </tr>
</c:forEach>
</table>
</c:if>
<script type="text/javascript">
	var s="${msg}";
	if(s.length!=0){
	alert(s)
	s="";
	}
	</script>
</body>
</html>