<%@ page import ="com.wipro.bank.bean.BankBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% 
  BankBean bean = (BankBean) request.getAttribute("bankBean");
  String message =(String)request.getAttribute("message");
  if(bean != null)
  {
%>
<h2>Account Details</h2>
Record ID :<%= bean.getRecordId() %><br>
Customer Name: <%= bean.getCustomerName() %><br>
Account Type: <%= bean.getAccountType() %><br>
Opening Date:<%= bean.getOpeningDate() %><br>
Balance : <%= bean.getBalance() %><br>
Contact: <%= bean.getContact() %><br>
Remarks: <%= bean.getRemarks() %><br>
<%
}
else
{
%>
<h3><%= message %></h3>
<%
}
%>
<br><a href="menu.html">Back to Menu</a>
</body>
</html>