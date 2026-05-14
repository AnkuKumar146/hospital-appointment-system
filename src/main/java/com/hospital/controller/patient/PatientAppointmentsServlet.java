package com.hospital.controller.patient;

import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.PatientProfileDAO;
import com.hospital.dao.SlotDAO;
import com.hospital.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/patient/appointments")
public class PatientAppointmentsServlet extends HttpServlet {
    private AppointmentDAO appointmentDAO = new AppointmentDAO();
    private PatientProfileDAO profileDAO = new PatientProfileDAO();
    private SlotDAO slotDAO = new SlotDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        int patientId = profileDAO.getPatientIdByUserId(user.getId());
        
        String action = req.getParameter("action");
        if ("cancel".equals(action)) {
            int appointmentId = Integer.parseInt(req.getParameter("id"));
            int slotId = Integer.parseInt(req.getParameter("slot_id"));
            
            appointmentDAO.updateStatus(appointmentId, "cancelled");
            slotDAO.updateSlotStatus(slotId, true); // free up the slot
            
            resp.sendRedirect(req.getContextPath() + "/patient/appointments?success=Appointment cancelled successfully");
            return;
        }

        req.setAttribute("appointments", appointmentDAO.getPatientAppointments(patientId));
        req.getRequestDispatcher("/WEB-INF/jsp/patient/appointments.jsp").forward(req, resp);
    }
}
