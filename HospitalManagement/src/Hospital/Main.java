package Hospital;

import java.util.ArrayList;
import java.util.Scanner;
import Model.Patient;
import Model.Doctor;
import Model.Appontment;

public class Main {
    private static ArrayList<Patient> patients = new ArrayList<>();
    private static ArrayList<Doctor> doctors = new ArrayList<>();
    private static ArrayList<Appontment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Hospital Management System:");
            System.out.println("1. Add Patient:");
            System.out.println("2. Add Doctor:");
            System.out.println("3. View Patient:");
            System.out.println("4.View Doctors:");
            System.out.println("5. View Appontments:");
            System.out.println("0. Exit:");
            System.out.println("Enter your choice:");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    addPatient(sc);
                    break;
                case 2:
                    addDoctor(sc);
                    break;

                case 3:
                    viewPatients();
                    break;
                case 4:
                    viewDoctors();
                    break;
                case 5:
                    viewAppointments();
                    break;
                case 0:
                    System.out.println("Exiting.........");
                    break;
                default:
                    System.out.println("Invalid choice:");
            }
        } while (choice != 0);
    }

    private static void addPatient(Scanner sc) {
        System.out.println("Enter Patient name:");
        String name = sc.nextLine();
        System.out.println("Enter Patient gender:");
        String gender = sc.nextLine();
        System.out.println("Enter Patient age:");
        int age = sc.nextInt();
        sc.nextLine();
        Patient patient = new Patient(name, gender, age);
        patients.add(patient);
        System.out.println("Patients Added successfully:");
    }

    private static void addDoctor(Scanner sc) {
        System.out.println("Enter Doctor Name:");
        String name = sc.nextLine();
        System.out.println("Enter Doctor Specialty:");
        String specialty = sc.nextLine();
        Doctor doctor = new Doctor(name, specialty);
        doctors.add(doctor);
        System.out.println("Doctor added successfully:");
    }
    // private static void scheduleAppointments(Scanner sc){
    // System.out.println("Enter Patient name:");
    // String patient=sc.nextLine();
    // System.out.println("Enter Doctor name:");
    // String doctor=sc.nextLine();
    // System.out.println("Enter date");
    // String date=sc.nextLine();
    // Appontment appointment=new Appontment(patient, doctor, date);
    // appointments.add(appointment);
    // }

    private static void viewPatients() {
        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    private static void viewDoctors() {
        for (Doctor b : doctors) {
            System.out.println(b);
        }
    }

    private static void viewAppointments() {
        for (Appontment c : appointments) {
            System.out.println(c);
        }
    }

}
