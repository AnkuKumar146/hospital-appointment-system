package com.hospital.controller.doctor;

import com.hospital.dao.DoctorProfileDAO;
import com.hospital.dao.SlotDAO;
import com.hospital.model.Slot;
import com.hospital.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;

@WebServlet("/doctor/slots")
public class ManageSlotsServlet extends HttpServlet {
    private SlotDAO slotDAO = new SlotDAO();
    private DoctorProfileDAO profileDAO = new DoctorProfileDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        int doctorId = profileDAO.getDoctorIdByUserId(user.getId());
        
        String action = req.getParameter("action");
        if ("toggle".equals(action)) {
            int slotId = Integer.parseInt(req.getParameter("id"));
            boolean isAvailable = Boolean.parseBoolean(req.getParameter("available"));
            slotDAO.updateSlotStatus(slotId, isAvailable);
            resp.sendRedirect(req.getContextPath() + "/doctor/slots?success=Slot status updated");
            return;
        }

        req.setAttribute("slots", slotDAO.getDoctorSlots(doctorId));
        req.getRequestDispatcher("/WEB-INF/jsp/doctor/slots.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        int doctorId = profileDAO.getDoctorIdByUserId(user.getId());
        
        Date slotDate = Date.valueOf(req.getParameter("slot_date"));
        Time startTime = Time.valueOf(req.getParameter("start_time") + ":00");
        Time endTime = Time.valueOf(req.getParameter("end_time") + ":00");

        Slot slot = new Slot();
        slot.setDoctorId(doctorId);
        slot.setSlotDate(slotDate);
        slot.setStartTime(startTime);
        slot.setEndTime(endTime);

        if (slotDAO.addSlot(slot)) {
            resp.sendRedirect(req.getContextPath() + "/doctor/slots?success=Slot added successfully");
        } else {
            resp.sendRedirect(req.getContextPath() + "/doctor/slots?error=Failed to add slot");
        }
    }
}
