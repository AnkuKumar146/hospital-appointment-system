package com.hospital.model;

import java.sql.Timestamp;

public class Prescription {
    private int id;
    private int appointmentId;
    private String notes;
    private String medications;
    private Timestamp createdAt;

    public Prescription() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getAppointmentId() { return appointmentId; }
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getMedications() { return medications; }
    public void setMedications(String medications) { this.medications = medications; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
