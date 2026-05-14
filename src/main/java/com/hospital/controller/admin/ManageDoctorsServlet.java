package com.hospital.controller.admin;

import com.hospital.dao.DepartmentDAO;
import com.hospital.dao.DoctorDAO;
import com.hospital.dao.UserDAO;
import com.hospital.model.Doctor;
import com.hospital.model.User;
import com.hospital.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/doctors")
public class ManageDoctorsServlet extends HttpServlet {
    private DoctorDAO doctorDAO = new DoctorDAO();
    private DepartmentDAO departmentDAO = new DepartmentDAO();
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            doctorDAO.deleteDoctor(id);
            resp.sendRedirect(req.getContextPath() + "/admin/doctors?success=Doctor deleted successfully");
            return;
        }

        req.setAttribute("doctors", doctorDAO.getAllDoctors());
        req.setAttribute("departments", departmentDAO.getAllDepartments());
        req.getRequestDispatcher("/WEB-INF/jsp/admin/doctors.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        int departmentId = Integer.parseInt(req.getParameter("department_id"));
        String firstName = req.getParameter("first_name");
        String lastName = req.getParameter("last_name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String qualification = req.getParameter("qualification");
        int experienceYears = Integer.parseInt(req.getParameter("experience_years"));
        double fee = Double.parseDouble(req.getParameter("consultation_fee"));

        if (userDAO.isUsernameTaken(username)) {
            resp.sendRedirect(req.getContextPath() + "/admin/doctors?error=Username is already taken");
            return;
        }

        User user = new User();
        user.setUsername(username);
        user.setPasswordHash(PasswordUtil.hashPassword(password));
        user.setRole("doctor");

        int userId = userDAO.registerUser(user);
        if (userId > 0) {
            Doctor d = new Doctor();
            d.setUserId(userId);
            d.setDepartmentId(departmentId);
            d.setFirstName(firstName);
            d.setLastName(lastName);
            d.setEmail(email);
            d.setPhone(phone);
            d.setQualification(qualification);
            d.setExperienceYears(experienceYears);
            d.setConsultationFee(fee);

            if (doctorDAO.registerDoctor(d)) {
                resp.sendRedirect(req.getContextPath() + "/admin/doctors?success=Doctor added successfully");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/doctors?error=Failed to add doctor profile");
            }
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/doctors?error=Failed to create user account");
        }
    }
}
