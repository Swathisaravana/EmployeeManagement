<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>View Employee</title>
</head>
<body>

<h2>View Employee Record</h2>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="viewRecord">

    Employee Code:
    <input type="text" name="employeeCode"><br><br>

    Join Date:
    <input type="date" name="joinDate"><br><br>

    <input type="submit" value="View Employee">

</form>

</body>
</html>
    