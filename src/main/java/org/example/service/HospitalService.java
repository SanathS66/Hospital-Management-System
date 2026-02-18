package org.example.service;

import org.example.model.*;
import org.example.repository.HospitalRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
public class HospitalService {
    private HospitalRepository repository = new HospitalRepository();
    public void addPatient(Patient patient) {
        if (patient.getAge() <= 0) {
            System.out.println("Age must be positive!");
            return;
        }
        if (patient.getPhoneNumber().length() != 10) {
            System.out.println("Phone number must be 10 digits!");
            return;
        }
        repository.addPatient(patient);
        System.out.println("Patient added successfully.");
    }
    public void viewAllPatients() {
        List<Patient> list = repository.getAllPatients();

        if (list.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }
        list.forEach(p ->
                System.out.println(p.getPatientId() + " | " + p.getName()));
    }
    public void deletePatient(int id) {
        if (repository.getPatientById(id) == null) {
            System.out.println("Patient not found!");
            return;
        }
        repository.deletePatient(id);
        System.out.println("Patient deleted successfully.");
    }
    public void addDoctor(Doctor doctor) {
        repository.addDoctor(doctor);
        System.out.println("Doctor added successfully.");
    }
    public void addDoctorFromInput(Scanner sc) {
        System.out.print("Doctor Name: ");
        String name = sc.nextLine();
        System.out.print("Specialization: ");
        String specialization = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Consultation Fee: ");
        BigDecimal fee = sc.nextBigDecimal();
        sc.nextLine();
        if (phone.length() != 10) {
            System.out.println("Phone number must be 10 digits!");
            return;
        }
        Doctor doctor = new Doctor(name, specialization, phone, fee);
        repository.addDoctor(doctor);
        System.out.println("Doctor added successfully.");
    }
    public void bookAppointment(int patientId, int doctorId, LocalDate date) {
        if (repository.getPatientById(patientId) == null) {
            System.out.println("Invalid patient ID!");
            return;
        }
        if (repository.getDoctorById(doctorId) == null) {
            System.out.println("Invalid doctor ID!");
            return;
        }
        repository.bookAppointment(patientId, doctorId, date);
        System.out.println("Appointment booked successfully.");
    }
    public void bookAppointmentFromInput(Scanner sc) {
        System.out.print("Patient ID: ");
        int patientId = sc.nextInt();
        System.out.print("Doctor ID: ");
        int doctorId = sc.nextInt();
        sc.nextLine();
        System.out.print("Appointment Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        if (repository.getPatientById(patientId) == null) {
            System.out.println("Invalid patient ID!");
            return;
        }
        if (repository.getDoctorById(doctorId) == null) {
            System.out.println("Invalid doctor ID!");
            return;
        }
        repository.bookAppointment(patientId, doctorId, date);
        System.out.println("Appointment booked successfully.");
    }
    public void cancelAppointment(int id) {
        repository.cancelAppointment(id);
        System.out.println("Appointment cancelled.");
    }
}
