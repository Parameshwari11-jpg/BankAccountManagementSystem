<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Account Record</title>
</head>
<body>
<form action ="MainServlet" method ="post">
<input type="hidden" name="operation" value="viewRecord"/>
Customer Name:<input type="text" name="customerName"/><br><br>
Opening Date:<input type="date" name="openingDate"/><br><br>
<input type="submit" value="view Record"/>
</form>
</body>
</html>