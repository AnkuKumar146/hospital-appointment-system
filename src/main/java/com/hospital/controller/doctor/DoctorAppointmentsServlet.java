package com.hospital.controller.doctor;

import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.DoctorProfileDAO;
import com.hospital.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/doctor/appointments")
public class DoctorAppointmentsServlet extends HttpServlet {
    private AppointmentDAO appointmentDAO = new AppointmentDAO();
    private DoctorProfileDAO profileDAO = new DoctorProfileDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        int doctorId = profileDAO.getDoctorIdByUserId(user.getId());
        
        String action = req.getParameter("action");
        if ("update".equals(action)) {
            int appointmentId = Integer.parseInt(req.getParameter("id"));
            String status = req.getParameter("status"); // confirmed, completed, cancelled
            appointmentDAO.updateStatus(appointmentId, status);
            resp.sendRedirect(req.getContextPath() + "/doctor/appointments?success=Status updated");
            return;
        }

        req.setAttribute("appointments", appointmentDAO.getDoctorAppointments(doctorId));
        req.getRequestDispatcher("/WEB-INF/jsp/doctor/appointments.jsp").forward(req, resp);
    }
}
