<%@ page language="java" %>

<html>
<head>
<title>Add Transaction</title>
</head>

<body>

<h2>Add Transaction Record</h2>

<form action="MainServlet" method="post">

<input type="hidden" name="operation" value="newRecord">

Account Holder :
<input type="text" name="accountHolder"><br><br>

Transaction Date :
<input type="date" name="transDate"><br><br>

Transaction Type :
<select name="transType">
<option value="Credit">Credit</option>
<option value="Debit">Debit</option>
</select><br><br>

Amount :
<input type="text" name="amount"><br><br>

Remarks :
<input type="text" name="remarks"><br><br>

<input type="submit" value="Add">

</form>

</body>
</html>