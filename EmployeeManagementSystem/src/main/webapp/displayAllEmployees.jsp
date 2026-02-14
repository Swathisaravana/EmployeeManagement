<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.wipro.employee.bean.EmployeeBean" %>

<!DOCTYPE html>
<html>
<head>
    <title>All Employees</title>
</head>
<body>

<h2>All Employee Records</h2>

<%
    List<EmployeeBean> list =
        (List<EmployeeBean>) request.getAttribute("employeeList");

    String msg = (String) request.getAttribute("msg");

    if(list != null && !list.isEmpty()) {
%>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Code</th>
    <th>Department</th>
    <th>Join Date</th>
    <th>Salary</th>
    <th>Remarks</th>
</tr>

<%
    for(EmployeeBean emp : list) {
%>

<tr>
    <td><%= emp.getEmpId() %></td>
    <td><%= emp.getEmpName() %></td>
    <td><%= emp.getEmployeeCode() %></td>
    <td><%= emp.getDepartment() %></td>
    <td><%= emp.getJoinDate() %></td>
    <td><%= emp.getSalary() %></td>
    <td><%= emp.getRemarks() %></td>
</tr>

<%
    }
%>

</table>

<%
    } else {
%>

<h3><%= msg %></h3>

<%
    }
%>

<br>
<a href="menu.html">Back to Menu</a>

</body>
</html>
    