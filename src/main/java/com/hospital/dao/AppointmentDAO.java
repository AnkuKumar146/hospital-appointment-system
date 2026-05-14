package com.hospital.dao;

import com.hospital.util.DBConnection;
import com.hospital.model.Appointment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AppointmentDAO {
    
    public int getTodayAppointmentsCount() {
        String query = "SELECT COUNT(a.id) FROM appointments a " +
                       "JOIN doctor_slots s ON a.slot_id = s.id " +
                       "WHERE s.slot_date = CURDATE()";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getTotalCount() {
        String query = "SELECT COUNT(id) FROM appointments";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public boolean bookAppointment(Appointment a) {
        String query = "INSERT INTO appointments (patient_id, doctor_id, slot_id, status) VALUES (?, ?, ?, 'confirmed')"; // confirmed upon booking
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setInt(1, a.getPatientId());
            stmt.setInt(2, a.getDoctorId());
            stmt.setInt(3, a.getSlotId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateStatus(int id, String status) {
        String query = "UPDATE appointments SET status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setString(1, status);
            stmt.setInt(2, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public java.util.List<Appointment> getPatientAppointments(int patientId) {
        java.util.List<Appointment> list = new java.util.ArrayList<>();
        String query = "SELECT a.*, d.first_name, d.last_name, s.slot_date, s.start_time, dep.name as dept_name " +
                       "FROM appointments a " +
                       "JOIN doctors d ON a.doctor_id = d.id " +
                       "JOIN doctor_slots s ON a.slot_id = s.id " +
                       "JOIN departments dep ON d.department_id = dep.id " +
                       "WHERE a.patient_id = ? ORDER BY s.slot_date DESC, s.start_time DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setInt(1, patientId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Appointment a = new Appointment();
                    a.setId(rs.getInt("id"));
                    a.setPatientId(rs.getInt("patient_id"));
                    a.setDoctorId(rs.getInt("doctor_id"));
                    a.setSlotId(rs.getInt("slot_id"));
                    a.setStatus(rs.getString("status"));
                    a.setCreatedAt(rs.getTimestamp("created_at"));
                    
                    a.setDoctorName("Dr. " + rs.getString("first_name") + " " + rs.getString("last_name"));
                    a.setDepartmentName(rs.getString("dept_name"));
                    a.setAppointmentDate(rs.getDate("slot_date"));
                    a.setAppointmentTime(rs.getTime("start_time"));
                    list.add(a);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public java.util.List<Appointment> getDoctorAppointments(int doctorId) {
        java.util.List<Appointment> list = new java.util.ArrayList<>();
        String query = "SELECT a.*, p.first_name, p.last_name, s.slot_date, s.start_time " +
                       "FROM appointments a " +
                       "JOIN patients p ON a.patient_id = p.id " +
                       "JOIN doctor_slots s ON a.slot_id = s.id " +
                       "WHERE a.doctor_id = ? ORDER BY s.slot_date DESC, s.start_time DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setInt(1, doctorId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Appointment a = new Appointment();
                    a.setId(rs.getInt("id"));
                    a.setPatientId(rs.getInt("patient_id"));
                    a.setDoctorId(rs.getInt("doctor_id"));
                    a.setSlotId(rs.getInt("slot_id"));
                    a.setStatus(rs.getString("status"));
                    a.setCreatedAt(rs.getTimestamp("created_at"));
                    
                    a.setPatientName(rs.getString("first_name") + " " + rs.getString("last_name"));
                    a.setAppointmentDate(rs.getDate("slot_date"));
                    a.setAppointmentTime(rs.getTime("start_time"));
                    list.add(a);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
