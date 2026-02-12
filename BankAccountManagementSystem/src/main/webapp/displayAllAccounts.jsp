<%@ page import="java.util.List" %>
<%@ page import="com.wipro.bank.bean.BankBean" %>
<html>
<body>
<%
List<BankBean> list =(List<BankBean>) request.getAttribute("accountList");
String message = (String) request.getAttribute("message");
    if (list != null && !list.isEmpty()) {
%>
        <h2>All Account Records</h2>
<%
        for (BankBean bean : list) {
%>
            <hr>
            Record ID: <%= bean.getRecordId() %><br>
            Customer Name: <%= bean.getCustomerName() %><br>
            Account Type: <%= bean.getAccountType() %><br>
            Opening Date: <%= bean.getOpeningDate() %><br>
            Balance: <%= bean.getBalance() %><br>
            Contact: <%= bean.getContact() %><br>
            Remarks: <%= bean.getRemarks() %><br>
<%
        }
    } else {
%>
        <h3><%= message %></h3>
<%
    }
%>

<br><a href="menu.html">Back to Menu</a>

</body>
</html>
