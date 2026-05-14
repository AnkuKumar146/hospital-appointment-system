package com.hospital.dao;

import com.hospital.model.Prescription;
import com.hospital.util.DBConnection;

import java.sql.*;

public class PrescriptionDAO {

    public boolean addPrescription(Prescription p) {
        String query = "INSERT INTO prescriptions (appointment_id, notes, medications) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setInt(1, p.getAppointmentId());
            stmt.setString(2, p.getNotes());
            stmt.setString(3, p.getMedications());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Prescription getPrescriptionByAppointment(int appointmentId) {
        String query = "SELECT * FROM prescriptions WHERE appointment_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setInt(1, appointmentId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Prescription p = new Prescription();
                    p.setId(rs.getInt("id"));
                    p.setAppointmentId(rs.getInt("appointment_id"));
                    p.setNotes(rs.getString("notes"));
                    p.setMedications(rs.getString("medications"));
                    p.setCreatedAt(rs.getTimestamp("created_at"));
                    return p;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
