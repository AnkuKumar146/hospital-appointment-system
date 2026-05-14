package com.hospital.dao;

import com.hospital.model.Doctor;
import com.hospital.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    public List<Doctor> getAllDoctors() {
        List<Doctor> list = new ArrayList<>();
        String query = "SELECT d.*, u.username, dep.name as department_name FROM doctors d " +
                       "JOIN users u ON d.user_id = u.id " +
                       "JOIN departments dep ON d.department_id = dep.id " +
                       "ORDER BY d.first_name ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
             
            while (rs.next()) {
                Doctor d = new Doctor();
                d.setId(rs.getInt("id"));
                d.setUserId(rs.getInt("user_id"));
                d.setDepartmentId(rs.getInt("department_id"));
                d.setFirstName(rs.getString("first_name"));
                d.setLastName(rs.getString("last_name"));
                d.setEmail(rs.getString("email"));
                d.setPhone(rs.getString("phone"));
                d.setQualification(rs.getString("qualification"));
                d.setExperienceYears(rs.getInt("experience_years"));
                d.setConsultationFee(rs.getDouble("consultation_fee"));
                
                d.setDepartmentName(rs.getString("department_name"));
                d.setUsername(rs.getString("username"));
                
                list.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean registerDoctor(Doctor doctor) {
        String query = "INSERT INTO doctors (user_id, department_id, first_name, last_name, email, phone, qualification, experience_years, consultation_fee) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setInt(1, doctor.getUserId());
            stmt.setInt(2, doctor.getDepartmentId());
            stmt.setString(3, doctor.getFirstName());
            stmt.setString(4, doctor.getLastName());
            stmt.setString(5, doctor.getEmail());
            stmt.setString(6, doctor.getPhone());
            stmt.setString(7, doctor.getQualification());
            stmt.setInt(8, doctor.getExperienceYears());
            stmt.setDouble(9, doctor.getConsultationFee());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteDoctor(int doctorId) {
        // Deleting doctor cascade deletes from users due to foreign keys, or vice-versa.
        // Wait, schema says foreign key from doctors to users has ON DELETE CASCADE.
        // So we should delete from `users` and `doctors` will be deleted automatically.
        // To do that, we first need user_id.
        String query = "DELETE FROM users WHERE id = (SELECT user_id FROM doctors WHERE id = ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setInt(1, doctorId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public int getTotalCount() {
        String query = "SELECT COUNT(id) FROM doctors";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
