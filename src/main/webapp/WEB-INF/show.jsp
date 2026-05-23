<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>

<title>Zoho CRM</title>
</head>
<style>
div{
height:500px;
width:500px;
 color:red;
 background-size:cover;
background-color:yellow; 
}
</style>
<h1 >New Lead|Save Lead</h1>
<hr color ="red">
<body>
<div>

<form action="savedata" method="post">

	Enter the First Name:<input type="text" name="fname"/><br>
<br>
	Enter the Last  Name:<input type="text" name="lname"/><br>
<br>
	Enter the Mobile  NO:<input type="text" name="mobile"/><br>
<br>
	Enter the Email   ID:<input type="text" name="email"/><br>
<br>


					    <input type="submit" value="submit"/>
</form>

</div>
</body>
</html>