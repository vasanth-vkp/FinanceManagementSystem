<%@ page language="java" %>

<html>

<head>
<title>View Transaction</title>
</head>

<body>

<h2>View Transaction Record</h2>

<form action="MainServlet" method="post">

<input type="hidden" name="operation" value="viewRecord">

Account Holder :

<input type="text" name="accountHolder">

<br><br>

Transaction Date :

<input type="date" name="transDate">

<br><br>

<input type="submit" value="Search">

</form>

</body>

</html>