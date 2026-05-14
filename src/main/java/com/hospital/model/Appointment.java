package com.hospital.model;

import java.sql.Timestamp;

public class Appointment {
    private int id;
    private int patientId;
    private int doctorId;
    private int slotId;
    private String status;
    private Timestamp createdAt;

    // View helpers
    private String patientName;
    private String doctorName;
    private String departmentName;
    private java.sql.Date appointmentDate;
    private java.sql.Time appointmentTime;

    public Appointment() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }

    public int getSlotId() { return slotId; }
    public void setSlotId(int slotId) { this.slotId = slotId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public java.sql.Date getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(java.sql.Date appointmentDate) { this.appointmentDate = appointmentDate; }

    public java.sql.Time getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(java.sql.Time appointmentTime) { this.appointmentTime = appointmentTime; }
}
