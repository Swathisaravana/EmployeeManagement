<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.wipro.employee.bean.EmployeeBean" %>

<!DOCTYPE html>
<html>
<head>
    <title>Display Employee</title>
</head>
<body>

<h2>Employee Details</h2>

<%
    EmployeeBean emp = (EmployeeBean) request.getAttribute("employee");
    String msg = (String) request.getAttribute("msg");

    if(emp != null) {
%>

Employee ID: <%= emp.getEmpId() %><br><br>
Employee Name: <%= emp.getEmpName() %><br><br>
Employee Code: <%= emp.getEmployeeCode() %><br><br>
Department: <%= emp.getDepartment() %><br><br>
Join Date: <%= emp.getJoinDate() %><br><br>
Salary: <%= emp.getSalary() %><br><br>
Remarks: <%= emp.getRemarks() %><br><br>

<%
    } else {
%>

<h3><%= msg %></h3>

<%
    }
%>

<a href="menu.html">Back to Menu</a>

</body>
</html>
    