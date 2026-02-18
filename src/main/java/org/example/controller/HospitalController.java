package org.example.controller;

import org.example.model.Patient;
import org.example.service.HospitalService;

import java.time.LocalDate;
import java.util.Scanner;

public class HospitalController {

    private static Scanner sc = new Scanner(System.in);
    private static HospitalService service = new HospitalService();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Delete Patient");
            System.out.println("4. Add Doctor");
            System.out.println("5. Book Appointment");
            System.out.println("6. Cancel Appointment");
            System.out.println("7. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Address: ");
                    String address = sc.nextLine();

                    Patient patient = new Patient(name, age, gender, phone, address);
                    service.addPatient(patient);
                    break;

                case 2:
                    service.viewAllPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID to delete: ");
                    int id = sc.nextInt();
                    service.deletePatient(id);
                    break;

                case 4:
                    service.addDoctorFromInput(sc);
                    break;

                case 5:
                    service.bookAppointmentFromInput(sc);
                    break;

                case 6:
                    System.out.print("Enter Appointment ID to cancel: ");
                    int appId = sc.nextInt();
                    service.cancelAppointment(appId);
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}
