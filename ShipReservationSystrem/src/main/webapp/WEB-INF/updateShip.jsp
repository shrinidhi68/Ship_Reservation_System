<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
background-image: url('../bg1.jpeg');
background-size: 115%;
}


</style>

</head>
<body >

	<header>
		<h1> Ship Reservation System</h1>
		<a href="/backMenu" class="btn btn-primary">Back</a>
	</header>
	
	<form method="post" action="/login/updateShip" >  
	<table style="padding-left: 3%; padding-right: 3%; padding-bottom: 1%">
	<tr>
		<th id="admin" colspan="2"><h2 >Update Ship</h2></th>
	</tr>
		<tr>
			<th >
				SHIP ID:
			</th>
			<td>
				<input type="text" name="shipId"  readonly="readonly"  value="${d.shipId }" required/><br/>
			</td>
			
		</tr>
		
		<tr>
			<th>
				SHIP NAME:
			</th>
			<td>
				<input  type="text"   name="shipName" value="${d.shipName }" required /><br/>  
			</td>
			
		</tr>

		<tr>
			<th>
				SHIP MODEL:
			</th>
			<td>
				<input  type="text"   name="shipModel" value="${d.shipModel }"  required /><br/>  
			</td>
			
		</tr>
		<tr>
			<th>
				SHIP CAPACITY:
			</th>
			<td>
				<input  type="number"  id="cap" name="shipCapacity" value="${d.shipCapacity }" pattern="[0-9]*" title="please enter number only" min="1" max="999"  required /><br/>  
			</td>
			
		</tr>
		
		<tr> 
			<th>
				SHIP SPEED PERKM:
			</th>
			<td>
				<input  type="number"   name="perKm" value="${d.perKm }" pattern="[0-9]*" title="please enter number only" min="1" max="60" required /><br/>  
			</td>
			
		</tr>
		<tr>
			<th  id="button" colspan="2" > 
				<input style="margin-top: 10px; margin-bottom: 10px" id="lo" class="btn btn-primary" type="submit" onclick="return confirm('Are you sure you want to Update this item?');"  value="Update"/> 
			</th> 
		</tr>
		
		
	</table>
	</form>  
<script type="text/javascript">
	var s="${msg}";
	if(s.length!=0){
	alert(s)
	s="";
	}
	</script>	


</body>
</html>