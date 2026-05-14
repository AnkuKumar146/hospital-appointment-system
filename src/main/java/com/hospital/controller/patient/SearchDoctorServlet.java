package com.hospital.controller.patient;

import com.hospital.dao.DepartmentDAO;
import com.hospital.dao.DoctorDAO;
import com.hospital.model.Doctor;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/patient/search")
public class SearchDoctorServlet extends HttpServlet {
    private DoctorDAO doctorDAO = new DoctorDAO();
    private DepartmentDAO departmentDAO = new DepartmentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String deptIdParam = req.getParameter("department_id");
        String nameQuery = req.getParameter("name");
        
        List<Doctor> allDoctors = doctorDAO.getAllDoctors();
        
        // Filter in memory for simplicity
        if (deptIdParam != null && !deptIdParam.isEmpty()) {
            int deptId = Integer.parseInt(deptIdParam);
            allDoctors = allDoctors.stream().filter(d -> d.getDepartmentId() == deptId).collect(Collectors.toList());
        }
        
        if (nameQuery != null && !nameQuery.trim().isEmpty()) {
            String lowerQuery = nameQuery.toLowerCase();
            allDoctors = allDoctors.stream()
                .filter(d -> d.getFirstName().toLowerCase().contains(lowerQuery) || d.getLastName().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
        }

        req.setAttribute("doctors", allDoctors);
        req.setAttribute("departments", departmentDAO.getAllDepartments());
        req.getRequestDispatcher("/WEB-INF/jsp/patient/search_doctor.jsp").forward(req, resp);
    }
}
