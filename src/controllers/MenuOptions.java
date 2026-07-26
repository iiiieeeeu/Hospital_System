package controllers;

import java.util.Scanner;
import java.util.ArrayList;
import models.Patient;
import models.Service;

public class MenuOptions {
    public static void printMainMenu() {
        System.out.print(
                        "\n--------------------------------------------------------\n" +
                        "|                HOSPITAL MANAGEMENT SYSTEM             |\n" +
                        "--------------------------------------------------------\n" +
                        "| 1. Add New Patient                                    |\n" +
                        "| 2. Add Service to Patient                             |\n" +
                        "| 3. Search Patient                                     |\n" +
                        "| 4. Print Invoice                                      |\n" +
                        "| 5. Hospital Dashboard                                 |\n" +
                        "| 6. Exit                                               |" +
                        "\n--------------------------------------------------------\n" +
                        "Enter your choice (1-6): ");
    }

    public static void addNewPatient(Scanner input, ArrayList<Patient> activePatients) {
        System.out.println("\n---------------------------------------------------");
        System.out.println("|                ADD NEW PATIENT                  |");
        System.out.println("---------------------------------------------------");
        System.out.println("Enter Patient's Full Name: ");
        String name = input.nextLine();
        Patient p = new Patient(name);
        activePatients.add(p);
        System.out.println("Patient added successfully!");
        System.out.println("Patient Name: " + p.getName());
        System.out.println("Patient Number: " + p.getPatientNumber());
        System.out.println("***************************************************************");
    }

    public static void addServiceToPatient(Scanner input, ArrayList<Patient> activePatients,
            Service[] hospitalServices) {
        System.out.println("\n------------------------------------------------");
        System.out.println("|                ADD SERVICE TO PATIENT         |");
        System.out.println("------------------------------------------------");
        System.out.println("Enter Patient Number: ");
        int patientNumber = input.nextInt();
        input.nextLine();
        Patient targetPatient = findPatientById(patientNumber, activePatients);
        if (targetPatient == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.println("\nAvailable Services:");
        for (int i = 0; i < hospitalServices.length; i++) {
            System.out.printf("%d. %-20s | %s IQD\n", (i + 1),
                    hospitalServices[i].getName(), hospitalServices[i].getPrice());
        }
        System.out.println("\n Select a service to add (1-" + hospitalServices.length + "): ");
        int serviceChoice = input.nextInt();
        input.nextLine();
        if (serviceChoice < 1 || serviceChoice > hospitalServices.length) {
            System.out.println("Invalid service choice.");
            return;
        }
        Service selectedService = hospitalServices[serviceChoice - 1];
        targetPatient.addService(selectedService);
        System.out.println("Service added successfully to patient " + targetPatient.getName() + ".");
    }

    public static void searchPatient(Scanner input, ArrayList<Patient> activePatients) {
        System.out.println("\n------------------------------------------------");
        System.out.println("|                SEARCH PATIENT                 |");
        System.out.println("---------------------------------------------------");
        System.out.println("Enter Patient Number: ");
        int patientNumber = input.nextInt();
        input.nextLine();
        Patient targetPatient = findPatientById(patientNumber, activePatients);
        if (targetPatient == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.println("Patient Name: " + targetPatient.getName());
        System.out.println("Patient Number: " + targetPatient.getPatientNumber());
        System.out.println("Services Availed:");
        if (targetPatient.getServices() != null && !targetPatient.getServices().isEmpty()) {
            for (Service s : targetPatient.getServices()) {
                System.out.printf("- %-20s | %,d IQD\n", s.getName(), s.getPrice());
            }
            System.out.printf("Total Cost: %,d IQD\n", targetPatient.calculateTotalCost());
        } else {
            System.out.println("No services availed yet.");
        }
    }

    public static void dischargePatient(Scanner input, ArrayList<Patient> activePatients,
            ArrayList<Patient> dischargedPatients) {
        System.out.println("\n------------------------------------------------");
        System.out.println("|                DISCHARGE PATIENT              |");
        System.out.println("---------------------------------------------------");
        System.out.println("Enter Patient Number: ");
        int patientNumber = input.nextInt();
        input.nextLine();
        Patient targetPatient = findPatientById(patientNumber, activePatients);
        if (targetPatient == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.println("Patient " + targetPatient.getName() + " discharged successfully.");
        System.out.println("\n===========================================================");
        System.out.println("|                    HOSPITAL INVOICE                     |");
        System.out.println("============================================================");
        System.out.println("Patient Name : " + targetPatient.getName());
        System.out.println("Patient Number : " + targetPatient.getPatientNumber());
        System.out.println("------------------------------------------------------------");
        System.out.printf("Total Amount Due: %.2f IQD\n", targetPatient.calculateTotalCost());
        System.out.println("=============================================================");
        activePatients.remove(targetPatient);
        dischargedPatients.add(targetPatient);
        System.out.println("Patient " + targetPatient.getName()
                + " has been discharged and moved to the discharged patients list.");

    }

    public static void hospitalDashboard(ArrayList<Patient> activePatients, ArrayList<Patient> dischargedPatients) {
        System.out.println("\n------------------------------------------------");
        System.out.println("|              HOSPITAL DASHBOARD               |");
        System.out.println("---------------------------------------------------");
        int activeCount = activePatients.size();
        int dischargedCount = dischargedPatients.size();
        int totalPatients = activeCount + dischargedCount;
        double totalRevenue = 0;
        for (Patient p : dischargedPatients) {
            totalRevenue += p.calculateTotalCost();
        }
        System.out.println("Total Active Patients: " + activeCount);
        System.out.println("Total Discharged Patients: " + dischargedCount);
        System.out.println("Total Patients: " + totalPatients);
        System.out.printf("Total Revenue Collected  : %,.2f IQD\n", totalRevenue);
        System.out.println("============================================================");
    }

    private static Patient findPatientById(int id, ArrayList<Patient> activePatients) {
        for (Patient p : activePatients) {
            if (p.getPatientNumber() == id) {
                return p;
            }
        }
        return null;
    }

    public static int readValidNumber(Scanner input) {
        int number = 0;
        boolean isValid = false;
        while (!isValid) {
            String userInput = input.nextLine();
            try {
                number = Integer.parseInt(userInput);
                isValid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number: ");
            }
        }
        return number;
    }
}
