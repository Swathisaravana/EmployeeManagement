<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Employee</title>
</head>
<body>

<h2>Add Employee Record</h2>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="newRecord">

    Employee Name:
    <input type="text" name="empName"><br><br>

    Employee Code:
    <input type="text" name="employeeCode"><br><br>

    Department:
    <input type="text" name="department"><br><br>

    Join Date:
    <input type="date" name="joinDate"><br><br>

    Salary:
    <input type="text" name="salary"><br><br>

    Remarks:
    <input type="text" name="remarks"><br><br>

    <input type="submit" value="Add Employee">

</form>

</body>
</html>