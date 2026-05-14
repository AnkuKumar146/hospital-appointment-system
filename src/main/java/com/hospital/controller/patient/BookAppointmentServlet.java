package com.hospital.controller.patient;

import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.PatientProfileDAO;
import com.hospital.dao.SlotDAO;
import com.hospital.model.Appointment;
import com.hospital.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/patient/book")
public class BookAppointmentServlet extends HttpServlet {
    private SlotDAO slotDAO = new SlotDAO();
    private AppointmentDAO appointmentDAO = new AppointmentDAO();
    private PatientProfileDAO profileDAO = new PatientProfileDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String doctorIdStr = req.getParameter("doctor_id");
        if (doctorIdStr == null || doctorIdStr.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/patient/search");
            return;
        }
        
        int doctorId = Integer.parseInt(doctorIdStr);
        req.setAttribute("doctorId", doctorId);
        
        String dateStr = req.getParameter("date");
        if (dateStr != null && !dateStr.isEmpty()) {
            Date date = Date.valueOf(dateStr);
            req.setAttribute("selectedDate", dateStr);
            req.setAttribute("slots", slotDAO.getAvailableSlots(doctorId, date));
        }
        
        req.getRequestDispatcher("/WEB-INF/jsp/patient/book.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        int patientId = profileDAO.getPatientIdByUserId(user.getId());
        
        int doctorId = Integer.parseInt(req.getParameter("doctor_id"));
        int slotId = Integer.parseInt(req.getParameter("slot_id"));
        
        Appointment a = new Appointment();
        a.setPatientId(patientId);
        a.setDoctorId(doctorId);
        a.setSlotId(slotId);
        
        if (appointmentDAO.bookAppointment(a)) {
            slotDAO.updateSlotStatus(slotId, false);
            resp.sendRedirect(req.getContextPath() + "/patient/appointments?success=Appointment booked successfully");
        } else {
            resp.sendRedirect(req.getContextPath() + "/patient/book?doctor_id=" + doctorId + "&error=Failed to book appointment");
        }
    }
}
