package com.da.entity;

import javax.persistence.*;

@Entity
@Table(name = "time_slots")
public class TimeSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "doctor_id", nullable = false)
    private int doctorId;

    @Column(nullable = false)
    private String date; // format: YYYY-MM-DD

    @Column(name = "slot_time", nullable = false)
    private String slotTime; // e.g. "09:00 AM"

    @Column(name = "is_booked")
    private boolean booked = false;

    public TimeSlot() {}

    public TimeSlot(int doctorId, String date, String slotTime) {
        this.doctorId = doctorId;
        this.date = date;
        this.slotTime = slotTime;
        this.booked = false;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getSlotTime() { return slotTime; }
    public void setSlotTime(String slotTime) { this.slotTime = slotTime; }

    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }
}
