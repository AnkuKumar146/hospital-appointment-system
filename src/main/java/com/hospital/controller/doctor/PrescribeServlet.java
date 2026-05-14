package com.hospital.controller.doctor;

import com.hospital.dao.PrescriptionDAO;
import com.hospital.model.Prescription;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/doctor/prescribe")
public class PrescribeServlet extends HttpServlet {
    private PrescriptionDAO prescriptionDAO = new PrescriptionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int appointmentId = Integer.parseInt(req.getParameter("id"));
        Prescription p = prescriptionDAO.getPrescriptionByAppointment(appointmentId);
        
        req.setAttribute("appointmentId", appointmentId);
        req.setAttribute("prescription", p);
        req.getRequestDispatcher("/WEB-INF/jsp/doctor/prescribe.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int appointmentId = Integer.parseInt(req.getParameter("appointment_id"));
        String notes = req.getParameter("notes");
        String medications = req.getParameter("medications");
        
        // Prevent duplicate prescriptions
        if (prescriptionDAO.getPrescriptionByAppointment(appointmentId) != null) {
            resp.sendRedirect(req.getContextPath() + "/doctor/prescribe?id=" + appointmentId + "&error=Prescription already exists");
            return;
        }
        
        Prescription p = new Prescription();
        p.setAppointmentId(appointmentId);
        p.setNotes(notes);
        p.setMedications(medications);
        
        if (prescriptionDAO.addPrescription(p)) {
            new com.hospital.dao.AppointmentDAO().updateStatus(appointmentId, "completed");
            resp.sendRedirect(req.getContextPath() + "/doctor/appointments?success=Prescription saved successfully");
        } else {
            resp.sendRedirect(req.getContextPath() + "/doctor/prescribe?id=" + appointmentId + "&error=Failed to save prescription");
        }
    }
}
