<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ShipReservationSystem</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/css/bootstrap.min.css">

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
border: 3px solid black;}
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
table{
margin-top:120px;
border:1px solid #C4A484; 
border-collapse:separate;
}
body{
background-image: url("bg1.jpeg");
background-size: 115%;}
</style>
</head>
<body bgcolor="lightBlue">
<header>
		<h1> Ship Reservation System</h1>
		<a href="/backMenu" class="btn btn-primary">Back</a>
</header>
	
	
	<form method="post" action="/changePassword" >  
	
	<table style="padding-left: 3%; padding-right: 3%; padding-bottom: 1%;">
	<tr>
		<th id="admin" colspan="2"><h2 >Change Password</h2></th>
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
				OLD PASSWORD:
			</th>
			<td>
				<input  type="password" id="userOldPassword" name="userOldPassword" onchange="validateOld()"   required/><br/>  
			</td>
			
		</tr>
		<tr>
			<th>
				NEW PASSWORD:
			</th>
			<td>
				<input  type="password" id="password"name="userNewPassword" pattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]).{8,}" title="Must contain at least one number and one uppercase and lowercase letter, and at least 8 or more characters" onkeyup="validateOld()"  onchange="validatePassword()"   required/><br/>  
			</td>
			
		</tr>
			<tr>
			<th>
				CONFIRM PASSWORD:
			</th>
			<td>
				<input  type="password" id="confirm_password"name="userConfirmPassword" pattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]).{8,}" title="Must contain at least one number and one uppercase and lowercase letter, and at least 8 or more characters" onkeyup="validatePassword()" required/><br/>  
			</td>
			
		</tr>
		<tr>
			<th id="button" colspan="2" > 
				<input  id="lo" type="submit" value="Submit"/> 
			</th> 
		</tr>
		<tr>
		
		
	</table>

	</form>
	
	  <script type="text/javascript">
	var s="${msg}";
	if(s.length!=0)
	alert(s)

	var password = document.getElementById("password")
  	, confirm_password = document.getElementById("confirm_password"),oldpass=document.getElementById("userOldPassword");

	function validateOld(){
		if(oldpass.value != password.value){
			password.setCustomValidity('');
		}
		else {
		  
			password.setCustomValidity("Please enter new Password");
		  }
	}
	
	function validatePassword(){
	  if(password.value != confirm_password.value) {
	    confirm_password.setCustomValidity("Passwords Don't Match");
	  } else {
	    confirm_password.setCustomValidity('');
	  }
	}
	

	</script>
	
</body>
</html>