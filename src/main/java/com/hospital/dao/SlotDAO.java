package com.hospital.dao;

import com.hospital.model.Slot;
import com.hospital.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SlotDAO {

    public List<Slot> getDoctorSlots(int doctorId) {
        List<Slot> list = new ArrayList<>();
        String query = "SELECT * FROM doctor_slots WHERE doctor_id = ? ORDER BY slot_date DESC, start_time ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setInt(1, doctorId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Slot s = new Slot();
                    s.setId(rs.getInt("id"));
                    s.setDoctorId(rs.getInt("doctor_id"));
                    s.setSlotDate(rs.getDate("slot_date"));
                    s.setStartTime(rs.getTime("start_time"));
                    s.setEndTime(rs.getTime("end_time"));
                    s.setAvailable(rs.getBoolean("is_available"));
                    list.add(s);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Slot> getAvailableSlots(int doctorId, Date date) {
        List<Slot> list = new ArrayList<>();
        String query = "SELECT * FROM doctor_slots WHERE doctor_id = ? AND slot_date = ? AND is_available = TRUE ORDER BY start_time ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setInt(1, doctorId);
            stmt.setDate(2, date);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Slot s = new Slot();
                    s.setId(rs.getInt("id"));
                    s.setDoctorId(rs.getInt("doctor_id"));
                    s.setSlotDate(rs.getDate("slot_date"));
                    s.setStartTime(rs.getTime("start_time"));
                    s.setEndTime(rs.getTime("end_time"));
                    s.setAvailable(rs.getBoolean("is_available"));
                    list.add(s);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean addSlot(Slot slot) {
        String query = "INSERT INTO doctor_slots (doctor_id, slot_date, start_time, end_time) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setInt(1, slot.getDoctorId());
            stmt.setDate(2, slot.getSlotDate());
            stmt.setTime(3, slot.getStartTime());
            stmt.setTime(4, slot.getEndTime());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateSlotStatus(int slotId, boolean isAvailable) {
        String query = "UPDATE doctor_slots SET is_available = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setBoolean(1, isAvailable);
            stmt.setInt(2, slotId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
