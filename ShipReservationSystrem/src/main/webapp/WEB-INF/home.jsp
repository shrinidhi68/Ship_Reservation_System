<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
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
border:0.5px solid 	#C4A484; 
border-collapse:separate;
border-spacing: inherit;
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
background-image: url("../bg1.jpeg");
background-size: 115%;}

</style>

</head>
<body >
<p>
	<header>
		<h1> Ship Reservation System</h1>
	</header>
	
	
	<form method="post" action="/login" >  
	<table style="padding-left: 3%; padding-right: 3%; padding-bottom: 1%;">
	<tr>
		<th id="admin" colspan="2"><h2 >Admin Login</h2></th>
	</tr>
		<tr>
			<th >
				USER NAME:
			</th>
			<td>
				<input type="text" name="userName"  required/><br/>
			</td>
			
		</tr>
		
		<tr>
			<th>
				PASSWORD:
			</th>
			<td>
				<input  type="password"   name="userPassword" required /><br/>  
			</td>
			
		</tr>
		<tr>
			<th id="button" colspan="2" > 
				<input  id="lo" class="btn btn-primary" type="submit" value="Login"/> 
			</th> 
		</tr>
		
	
		
	</table>
	</form>  
	
	<script type="text/javascript">
	var s="${msg}";
	if(s.length!=0)
	alert(s)
	</script>
</p>
</body>
</html>