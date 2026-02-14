package com.wipro.employee.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.wipro.employee.bean.EmployeeBean;
import com.wipro.employee.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    Administrator admin = new Administrator();

    public MainServlet() {
        super();
    }

    // ADD RECORD
    public String addRecord(HttpServletRequest request) {

        String status = "FAIL";

        try {
            String empName = request.getParameter("empName");
            String employeeCode = request.getParameter("employeeCode");
            String department = request.getParameter("department");
            String joinDateStr = request.getParameter("joinDate");
            String salaryStr = request.getParameter("salary");
            String remarks = request.getParameter("remarks");

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date joinDate = sdf.parse(joinDateStr);
            double salary = Double.parseDouble(salaryStr);

            EmployeeBean bean = new EmployeeBean();
            bean.setEmpName(empName);
            bean.setEmployeeCode(employeeCode);
            bean.setDepartment(department);
            bean.setJoinDate(joinDate);
            bean.setSalary(salary);
            bean.setRemarks(remarks);

            status = admin.addRecord(bean);

        } catch (Exception e) {
        	 e.printStackTrace();
            status = "FAIL";
        }

        return status;
    }

    // VIEW SINGLE RECORD
    public EmployeeBean viewRecord(HttpServletRequest request) {

        EmployeeBean bean = null;

        try {
            String empCode = request.getParameter("employeeCode");
            String joinDateStr = request.getParameter("joinDate");

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date joinDate = sdf.parse(joinDateStr);

            bean = admin.viewRecord(empCode, joinDate);

        } catch (Exception e) {
        	
            e.printStackTrace();
        }

        return bean;
    }

    // VIEW ALL RECORDS
    public List<EmployeeBean> viewAllRecords(HttpServletRequest request) {
        return admin.viewAllRecords();
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        if (operation.equals("newRecord")) {

            String result = addRecord(request);

            if (result.equals("SUCCESS"))
                response.sendRedirect("success.html");
            else
                response.sendRedirect("error.html");
        }

        else if (operation.equals("viewEmployee")) {

            EmployeeBean bean = viewRecord(request);

            if (bean == null) {
                request.setAttribute("msg",
                        "No matching records exists! Please try again!");
                RequestDispatcher rd =
                        request.getRequestDispatcher("/displayEmployee.jsp");
                rd.forward(request, response);
            } else {
                request.setAttribute("employee", bean);
                RequestDispatcher rd =
                        request.getRequestDispatcher("/displayEmployee.jsp");
                rd.forward(request, response);
            }
        }

        else if (operation.equals("viewAllEmployees")) {

            List<EmployeeBean> list = viewAllRecords(request);

            if (list == null || list.isEmpty()) {
                request.setAttribute("msg", "No records available!");
            } else {
                request.setAttribute("employeeList", list);
            }

            RequestDispatcher rd =
                    request.getRequestDispatcher("/displayAllEmployees.jsp");
            rd.forward(request, response);
        }
    }
}
