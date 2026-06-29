<%@ page import="com.wipro.finance.bean.TransactionBean" %>

<html>

<body>

<%

TransactionBean bean=(TransactionBean)request.getAttribute("bean");

String msg=(String)request.getAttribute("message");

if(bean!=null){

%>

<h2>Transaction Details</h2>

Transaction ID : <%=bean.getTransId()%><br><br>

Account Holder : <%=bean.getAccountHolder()%><br><br>

Transaction Date : <%=bean.getTransDate()%><br><br>

Transaction Type : <%=bean.getTransType()%><br><br>

Amount : <%=bean.getAmount()%><br><br>

Remarks : <%=bean.getRemarks()%>

<%

}

else{

%>

<h3><%=msg%></h3>

<%

}

%>

</body>

</html>