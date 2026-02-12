<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Add Account Record</h2>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" value ="Add Record"/>
Customer Name:<input type="text" name = "customerName"/><br><br>
Account Type: <select name="accountType">
<option value="Savings">Savings</option>
<option value="Current">Current</option>
</select><br><br>
Opening Date:<input type="date" name="openingDate"/><br><br>
Balance:<input type="text" name="balance"/><br><br>
Contact:<input type="text" name="contact"/><br><br>
Remarks:<input type="text" name="remarks"/><br><br>
<input type="submit" value="Add Record"/>
</form>
</body>
</html>