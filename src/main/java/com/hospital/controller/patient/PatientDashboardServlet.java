package com.hospital.controller.patient;

import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.PatientProfileDAO;
import com.hospital.model.Appointment;
import com.hospital.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/patient/dashboard")
public class PatientDashboardServlet extends HttpServlet {
    private AppointmentDAO appointmentDAO = new AppointmentDAO();
    private PatientProfileDAO profileDAO = new PatientProfileDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        int patientId = profileDAO.getPatientIdByUserId(user.getId());
        
        List<Appointment> appointments = appointmentDAO.getPatientAppointments(patientId);
        
        int upcoming = 0;
        for(Appointment a : appointments) {
            if("confirmed".equals(a.getStatus()) || "pending".equals(a.getStatus())) upcoming++;
        }
        
        req.setAttribute("totalAppointments", appointments.size());
        req.setAttribute("upcomingCount", upcoming);
        req.setAttribute("recentAppointments", appointments.size() > 5 ? appointments.subList(0, 5) : appointments);
        
        req.getRequestDispatcher("/WEB-INF/jsp/patient/dashboard.jsp").forward(req, resp);
    }
}
