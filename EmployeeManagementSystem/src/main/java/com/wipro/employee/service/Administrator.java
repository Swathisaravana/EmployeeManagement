package com.wipro.employee.service;

import java.util.Date;
import java.util.List;

import com.wipro.employee.bean.EmployeeBean;
import com.wipro.employee.dao.EmployeeDAO;
import com.wipro.employee.util.InvalidInputException;

public class Administrator {

    EmployeeDAO dao;

    public Administrator() {
        dao = new EmployeeDAO();
    }

    // ================= ADD RECORD =================
    public String addRecord(EmployeeBean bean) throws InvalidInputException {

        if (bean == null)
            throw new InvalidInputException();

        if (bean.getEmpName() == null ||
                bean.getEmpName().trim().length() < 3)
            return "INVALID EMPLOYEE NAME";

        if (bean.getEmployeeCode() == null ||
                bean.getEmployeeCode().trim().length() < 3)
            return "INVALID EMPLOYEE CODE";

        if (bean.getDepartment() == null ||
                bean.getDepartment().trim().length() < 2)
            return "INVALID DEPARTMENT";

        if (bean.getJoinDate() == null)
            return "INVALID JOIN DATE";

        if (bean.getSalary() <= 0)
            return "INVALID SALARY";

        // Check duplicate record
        if (dao.recordExists(bean.getEmployeeCode(),
                bean.getJoinDate()))
            return "ALREADY EXISTS";

        // Generate Employee ID
        String empId =
                dao.generateEmpId(bean.getEmployeeCode(),
                        bean.getJoinDate());

        if (empId == null)
            return "FAIL";

        bean.setEmpId(empId);

        return dao.createRecord(bean);
    }

    // ================= VIEW SINGLE RECORD =================
    public EmployeeBean viewRecord(String employeeCode,
                                   Date joinDate) {

        return dao.fetchRecord(employeeCode, joinDate);
    }

    // ================= VIEW ALL RECORDS =================
    public List<EmployeeBean> viewAllRecords() {

        return dao.fetchAllRecords();
    }
}
