package com.wipro.employee.dao;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.wipro.employee.bean.EmployeeBean;
import com.wipro.employee.util.DBUtil;

public class EmployeeDAO {

    // ================= CREATE RECORD =================
    public String createRecord(EmployeeBean bean) {

        String status = "FAIL";
        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = DBUtil.getDBConnection();

            String query =
                "INSERT INTO EMPLOYEE_TB "
              + "(EMPID, EMPNAME, EMPLOYEECODE, DEPARTMENT, JOIN_DATE, SALARY, REMARKS) "
              + "VALUES(?,?,?,?,?,?,?)";

            ps = con.prepareStatement(query);

            ps.setString(1, bean.getEmpId());
            ps.setString(2, bean.getEmpName());
            ps.setString(3, bean.getEmployeeCode());
            ps.setString(4, bean.getDepartment());
            ps.setDate(5, new java.sql.Date(bean.getJoinDate().getTime()));
            ps.setDouble(6, bean.getSalary());
            ps.setString(7, bean.getRemarks());

            int result = ps.executeUpdate();

            if (result > 0)
                status = "SUCCESS";

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }

        return status;
    }

    // ================= GENERATE EMP ID =================
    public String generateEmpId(String employeeCode, Date joinDate) {

        String empId = null;
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        try {

            con = DBUtil.getDBConnection();

            SimpleDateFormat sdf =
                    new SimpleDateFormat("yyyyMMdd");

            String datePart = sdf.format(joinDate);
            String codePart =
                    employeeCode.substring(0, 3).toUpperCase();

            st = con.createStatement();

            rs = st.executeQuery(
                    "SELECT EMPLOYEE_SEQ.NEXTVAL FROM DUAL");

            String seq = "";
            if (rs.next()) {
                seq = rs.getString(1);
            }

            empId = codePart + datePart + seq;

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (st != null) st.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }

        return empId;
    }

    // ================= CHECK IF RECORD EXISTS =================
    public boolean recordExists(String employeeCode, Date joinDate) {

        boolean exists = false;
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = DBUtil.getDBConnection();

            String query =
              "SELECT * FROM EMPLOYEE_TB "
            + "WHERE EMPLOYEECODE=? AND JOIN_DATE=?";

            ps = con.prepareStatement(query);

            ps.setString(1, employeeCode);
            ps.setDate(2,
                    new java.sql.Date(joinDate.getTime()));

            rs = ps.executeQuery();

            if (rs.next())
                exists = true;

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }

        return exists;
    }

    // ================= FETCH SINGLE RECORD =================
    public EmployeeBean fetchRecord(String employeeCode,
                                    Date joinDate) {

        EmployeeBean bean = null;
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = DBUtil.getDBConnection();

            String query =
              "SELECT * FROM EMPLOYEE_TB "
            + "WHERE EMPLOYEECODE=? AND JOIN_DATE=?";

            ps = con.prepareStatement(query);

            ps.setString(1, employeeCode);
            ps.setDate(2,
                    new java.sql.Date(joinDate.getTime()));

            rs = ps.executeQuery();

            if (rs.next()) {

                bean = new EmployeeBean();

                bean.setEmpId(rs.getString("EMPID"));
                bean.setEmpName(rs.getString("EMPNAME"));
                bean.setEmployeeCode(rs.getString("EMPLOYEECODE"));
                bean.setDepartment(rs.getString("DEPARTMENT"));
                bean.setJoinDate(rs.getDate("JOIN_DATE"));
                bean.setSalary(rs.getDouble("SALARY"));
                bean.setRemarks(rs.getString("REMARKS"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }

        return bean;
    }

    // ================= FETCH ALL RECORDS =================
    public List<EmployeeBean> fetchAllRecords() {

        List<EmployeeBean> list = new ArrayList<>();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = DBUtil.getDBConnection();

            String query = "SELECT * FROM EMPLOYEE_TB";

            ps = con.prepareStatement(query);
            rs = ps.executeQuery();

            while (rs.next()) {

                EmployeeBean bean = new EmployeeBean();

                bean.setEmpId(rs.getString("EMPID"));
                bean.setEmpName(rs.getString("EMPNAME"));
                bean.setEmployeeCode(rs.getString("EMPLOYEECODE"));
                bean.setDepartment(rs.getString("DEPARTMENT"));
                bean.setJoinDate(rs.getDate("JOIN_DATE"));
                bean.setSalary(rs.getDouble("SALARY"));
                bean.setRemarks(rs.getString("REMARKS"));

                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }

        return list;
    }
}

