package org.example.model;

import java.math.BigDecimal;

public class Doctor {

    private int doctorId;
    private String name;
    private String specialization;
    private String phoneNumber;
    private BigDecimal consultationFee;

    public Doctor() {}

    public Doctor(String name, String specialization,
                  String phoneNumber, BigDecimal consultationFee) {
        this.name = name;
        this.specialization = specialization;
        this.phoneNumber = phoneNumber;
        this.consultationFee = consultationFee;
    }


    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }


    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


    public BigDecimal getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(BigDecimal consultationFee) {
        this.consultationFee = consultationFee;
    }
}
