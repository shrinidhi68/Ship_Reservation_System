<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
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
color: white;

}
h1{
margin-top:20px;
text-align: center;
color: white;
}

th{

text-align: center;

}

body{
background-image: url("../bg2.jpeg");
background-size: 115%;
}
tbody{
box-shadow: 0 0 20px rgb(11 11 11 / 15%);}
.table{
width: 90vw;
margin: 20px 20px 20px 73px;}
form{
color: white;}
</style>
</head>

<body>
<header>
<h2>Ship Reservation</h2>
</header>
<a href="/backMenu" class="btn btn-primary">Back</a>

<form  action="search" method="post">
 Search Bookings by Entering Ship Name:
  <input type="search"  name="name" required="required">
  <input type="submit" value="Search">
</form>

<c:if test="${list.size()>0}">
<h1>Booking List</h1>
<table class="table table-bordered table-striped" >
<tr>
<th style="color: white;">Passenger Name</th>
<th style="color: white;">ShipId</th>
<th style="color: white;">ShipName</th>
<th style="color: white;">Source</th>
<th style="color: white;">Destination</th>
<th style="color: white;">Date</th>

</tr>
 <c:forEach items="${list}" var="book">
    <tr>
      <td style="color: white;">${book.passId.passName}</td>
      <td style="color: white;">${book.sId.shipId.shipId}</td>
      <td style="color: white;">${book.sId.shipId.shipName }</td>
      <td style="color: white;">${book.sId.rId.source }</td>
      <td style="color: white;">${book.sId.rId.destination }</td>
      <td style="color: white;">${book.sId.journeyDate }</td>
      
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