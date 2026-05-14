package com.hospital.controller.doctor;

import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.DoctorProfileDAO;
import com.hospital.model.Appointment;
import com.hospital.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/doctor/dashboard")
public class DoctorDashboardServlet extends HttpServlet {
    private AppointmentDAO appointmentDAO = new AppointmentDAO();
    private DoctorProfileDAO profileDAO = new DoctorProfileDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        int doctorId = profileDAO.getDoctorIdByUserId(user.getId());
        
        List<Appointment> appointments = appointmentDAO.getDoctorAppointments(doctorId);
        
        int pending = 0;
        for(Appointment a : appointments) {
            if("pending".equals(a.getStatus())) pending++;
        }
        
        req.setAttribute("totalAppointments", appointments.size());
        req.setAttribute("pendingCount", pending);
        req.setAttribute("recentAppointments", appointments.size() > 5 ? appointments.subList(0, 5) : appointments);
        
        req.getRequestDispatcher("/WEB-INF/jsp/doctor/dashboard.jsp").forward(req, resp);
    }
}
