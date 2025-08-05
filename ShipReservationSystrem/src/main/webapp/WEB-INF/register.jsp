<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ShipReservationSystem</title>
<style>
h1 {
text-align: center;
color: white;
background-color: black;
}
h2 {
text-align: center;
margin-bottom: 10px;}

table {
 margin-left: auto;
 margin-right: auto;
}
#re{text-align: center;
}
table{
margin-top:120px;
border:1px solid #C4A484; 
border-collapse:separate;

}
input{
width: 250px;
height: 30px;

}

#lo{
width: 100px;
height: 30px;
border-radius: revert;
}
#button{
text-align: center;}

body{
background-image: url("bg1.jpeg");
background-size: 115%;}
</style>

</head>
<body bgcolor="lightBlue">
	<header><h1> Ship Reservation System</h1>
	<h3><a href="home"><input type="submit" value="Back"/> </a></h3>
	</header>
	
	
	<form method="post" action="/register" >  
	<table style="padding-left: 3%; padding-right: 3%; padding-bottom: 1%:">
	<tr>
		<th id="admin" colspan="2"><h2 >Admin Register</h2></th>
	</tr>
		<tr>
			<th >
				USER NAME:
			</th>
			<td>
				<input type="text"  name="userName"   required/><br/>
			</td>
			
		</tr>
		<tr>
			<th>
				PASSWORD:
			</th>
			<td>
				<input  type="password" name="userPassword"   required/><br/>  
			</td>
			
		</tr>
		<tr>
			<th id="button" colspan="2" > 
				<input  id="lo" type="submit" value="Register"/> 
			</th> 
		</tr>
		<tr>
		
		
	</table>
	</form>
	  
	<script type="text/javascript">
	var s="${msg}";
	if(s.length!=0)
	alert(s)
	</script>
	

</body>
</html>