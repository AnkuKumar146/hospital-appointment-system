package com.hospital.controller.admin;

import com.hospital.dao.PatientDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/patients")
public class ManagePatientsServlet extends HttpServlet {
    private PatientDAO patientDAO = new PatientDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            patientDAO.deletePatient(id);
            resp.sendRedirect(req.getContextPath() + "/admin/patients?success=Patient deleted successfully");
            return;
        }

        req.setAttribute("patients", patientDAO.getAllPatients());
        req.getRequestDispatcher("/WEB-INF/jsp/admin/patients.jsp").forward(req, resp);
    }
}
