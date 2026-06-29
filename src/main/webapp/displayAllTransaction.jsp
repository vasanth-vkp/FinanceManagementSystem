<%@ page import="java.util.*"%>
<%@ page import="com.wipro.finance.bean.TransactionBean"%>

<html>

<body>

	<%
	List<TransactionBean> list = (List<TransactionBean>) request.getAttribute("list");

	String msg = (String) request.getAttribute("message");

	if (list != null && !list.isEmpty()) {
	%>

	<table border="1">

		<tr>

			<th>ID</th>
			<th>Holder</th>
			<th>Date</th>
			<th>Type</th>
			<th>Amount</th>
			<th>Remarks</th>

		</tr>

		<%
		for (TransactionBean bean : list) {
		%>

		<tr>

			<td><%=bean.getTransId()%></td>

			<td><%=bean.getAccountHolder()%></td>

			<td><%=bean.getTransDate()%></td>

			<td><%=bean.getTransType()%></td>

			<td><%=bean.getAmount()%></td>

			<td><%=bean.getRemarks()%></td>

		</tr>

		<%
		}
		%>

	</table>

	<%
	}

	else {
	%>

	<h3><%=msg%></h3>

	<%
	}
	%>

</body>

</html>