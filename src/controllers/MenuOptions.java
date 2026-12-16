package controllers;

import java.util.Scanner;
import java.util.ArrayList;

import models.*;

import static controllers.Hospital.*;

public class MenuOptions {
    public static void printMainMenu() {
        System.out.print(
                "\n--------------------------------------------------------\n" +
                        "|                HOSPITAL MANAGEMENT SYSTEM             |\n" +
                        "--------------------------------------------------------\n" +
                        "| 1. Add New Patient                                    |\n" +
                        "| 2. Add Service to Patient                             |\n" +
                        "| 3. Search Patient                                     |\n" +
                        "| 4. Discharge Patient & Print Invoice                  |\n" +
                        "| 5. Hospital Dashboard                                 |\n" +
                        "| 6. Assign Doctor to Patient                           |\n" +
                        "| 7. Exit                                               |\n" +
                        "--------------------------------------------------------\n" +
                        "Enter your choice (1-7): ");
    }

    public static void addNewPatient(Scanner input) {
        System.out.println("\n---------------------------------------------------");
        System.out.println("|                ADD NEW PATIENT                  |");
        System.out.println("---------------------------------------------------");
        System.out.println("Enter Patient's Full Name: ");
        String name = input.nextLine();



        int age = -1;
        while (!isInRange(age, 0, 120)) {
            System.out.println("Enter Patient's Age: ");
            age = readValidNumber(input);
            if (!isInRange(age, 0, 120)) {
                System.out.println("Age must be between 0 and 120. Please try again.");
            }
        }
        Gender gender = null;
        while (gender == null) {
            System.out.println("Choose Gender (1. Male, 2. Female): ");
            if (input.hasNextInt()) {
                int choice = input.nextInt();
                input.nextLine(); // لتفريغ السطر بعد قراءة الرقم
                switch (choice) {
                    case 1:
                        gender = Gender.MALE;
                        break;
                    case 2:
                        gender = Gender.FEMALE;
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter 1 or 2.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine(); // لتفريغ النص الخاطئ ومنع التكرار اللانهائي
            }
        }
        BloodType bloodType = null;
        while (bloodType == null) {
            System.out.println("Choose Blood Type:");
            System.out.println("1. A+   2. A-   3. B+   4. B-");
            System.out.println("5. AB+  6. AB-  7. O+   8. O-");

            if (input.hasNextInt()) {
                int choice = input.nextInt();
                input.nextLine(); // لتفريغ السطر بعد قراءة الرقم
                switch (choice) {
                    case 1: bloodType = BloodType.A_POS; break;
                    case 2: bloodType = BloodType.A_NEG; break;
                    case 3: bloodType = BloodType.B_POS; break;
                    case 4: bloodType = BloodType.B_NEG; break;
                    case 5: bloodType = BloodType.AB_POS; break;
                    case 6: bloodType = BloodType.AB_NEG; break;
                    case 7: bloodType = BloodType.O_POS; break;
                    case 8: bloodType = BloodType.O_NEG; break;
                    default:
                        System.out.println("Invalid choice! Please enter a number between 1 and 8.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine(); // لتفريغ النص الخاطئ
            }
        }
        System.out.println("Enter Medical History (or press Enter for None): ");
        String medicalH = input.nextLine();

        System.out.println("Enter Drug Allergies (or press Enter for None): ");
        String drug = input.nextLine();
        try {
            Patient p = Hospital.registerPatient(name, age, gender, bloodType, medicalH, drug);
            System.out.println("Patient added successfully!");
            System.out.println("Patient Name: " + p.getName() + "\n"
                    + "Patient Number: " + p.getPatientNumber() + "\n"
                    + "Patient Age: " + p.getAge() + "\n"
                    + "Patient Gender: " + p.getGender() + "\n"
                    + "Patient Blood Type: " + p.getBloodType() + "\n"
                    + "Patient Medical History: " + p.getMedicalHistory() + "\n"
                    + "Patient Drug Allergies: " + p.getDrugAllergies());
            System.out.println("***************************************************************");
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to add patient: " + e.getMessage());}
        }

    public static void addServiceToPatient(Scanner input,
            MedicalService[] hospitalMedicalServices) {
        System.out.println("\n------------------------------------------------");
        System.out.println("|                ADD SERVICE TO PATIENT         |");
        System.out.println("------------------------------------------------");
        System.out.println("Enter Patient Number: ");
        int patientNumber = readValidNumber(input);
        Patient targetPatient = findPatient(patientNumber);
        if (targetPatient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println("\nAvailable Services:");
        for (int i = 0; i < hospitalMedicalServices.length; i++) {
            System.out.printf("%d. %-20s | %,.0f IQD\n", (i + 1),
                    hospitalMedicalServices[i].getName(), hospitalMedicalServices[i].getPrice());
        }
        System.out.println("\nSelect a service to add (1-" + hospitalMedicalServices.length + "): ");
        int serviceChoice = readValidNumber(input);
        if (!isInRange(serviceChoice, 1, hospitalMedicalServices.length)) {
            System.out.println("Invalid service choice.");
            return;
        }
        MedicalService selectedMedicalService = hospitalMedicalServices[serviceChoice - 1];
        targetPatient.addService(selectedMedicalService);
        System.out.println("Service added successfully to patient " + targetPatient + ".");}

    public static void searchPatient(Scanner input) {
        System.out.println("\n------------------------------------------------");
        System.out.println("|                SEARCH PATIENT                 |");
        System.out.println("---------------------------------------------------");
        System.out.println("Enter Patient Number: ");
        int patientNumber = readValidNumber(input);
        Patient targetPatient =  findPatient( patientNumber);
        if (targetPatient == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.println("Patient Name: " + targetPatient.getName());
        System.out.println("Patient Number: " + targetPatient.getPatientNumber());
        System.out.println("Patient ِAge: " + targetPatient.getAge());
        System.out.println("Patient Gender: " + targetPatient.getGender());
        System.out.println("Patient Blood Type: " + targetPatient.getBloodType());
        System.out.println("Patient Medical History: " + targetPatient.getMedicalHistory());
        System.out.println("Patient Drug Allergies: " + targetPatient.getDrugAllergies());
        Doctor doctor = targetPatient.getAttendingDoctor();
        System.out.println("Doctor: " + (doctor == null ? "Not assigned" : doctor));
        System.out.println("Department: "
                + (targetPatient.getDepartment() == null ? "-" : targetPatient.getDepartment()));
        System.out.println("Services Availed:");
        if (targetPatient.getServices() != null && !targetPatient.getServices().isEmpty()) {
            for (MedicalService s : targetPatient.getServices()) {
                System.out.printf("- %-20s | %,.0f IQD\n", s.getName(), s.getPrice());
            }
            System.out.printf("Total Cost: %,.0f IQD\n", targetPatient.calculateTotalCost());
        } else {
            System.out.println("No services availed yet.");
        }
    }

    public static void dischargePatient(Scanner input) {
        System.out.println("\n------------------------------------------------");
        System.out.println("|                DISCHARGE PATIENT              |");
        System.out.println("---------------------------------------------------");
        System.out.println("Enter Patient Number: ");
        int patientNumber = readValidNumber(input);
        Patient targetPatient = Hospital.dischargePatient(patientNumber);
        if (targetPatient == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.println("\n===========================================================");
        System.out.println("|                    HOSPITAL INVOICE                     |");
        System.out.println("============================================================");
        System.out.println("Patient Name   : " + targetPatient.getName());
        System.out.println("Patient Number : " + targetPatient.getPatientNumber());
        System.out.println("------------------------------------------------------------");
        System.out.printf("Total Amount Due: %,.2f IQD\n", targetPatient.calculateTotalCost());
        System.out.println("=============================================================");
        System.out.println("Patient " + targetPatient.getName()
                + " has been discharged and moved to the discharged patients list.");
    }

    public static void hospitalDashboard() {
        System.out.println("\n------------------------------------------------");
        System.out.println("|              HOSPITAL DASHBOARD               |");
        System.out.println("--------------------------------------------------");
        int activeCount =Hospital.getActiveCount();
        int dischargedCount = Hospital. getDischargedCount();
        int totalPatients = activeCount + dischargedCount;
        double totalRevenue = 0;
        for (Patient p : Hospital.getDischargedPatients()) {
            totalRevenue += p.calculateTotalCost();
        }
        System.out.println("Total Active Patients: " + activeCount);
        System.out.println("Total Discharged Patients: " + dischargedCount);
        System.out.println("Total Patients: " + totalPatients);
        System.out.printf("Total Revenue Collected  : %,.2f IQD\n", totalRevenue);
        System.out.println("============================================================");
    }
    public static void assignDoctor(Scanner input) {
        System.out.println("\n------------------------------------------------");
        System.out.println("|                ASSIGN DOCTOR                  |");
        System.out.println("------------------------------------------------");

        System.out.println("Enter Patient Number: ");
        int patientNumber = readValidNumber(input);
        Patient targetPatient = Hospital.findPatient( patientNumber);
        if ( targetPatient == null) {
            System.out.println("Patient not found.");
            return;
        }

        Department[] departments = Department.values();
        System.out.println("\nSelect a department:");
        for (int i = 0; i < departments.length; i++) {
            System.out.println((i + 1) + ". " + departments[i]);
        }
        int deptChoice = readValidNumber(input);
        if (deptChoice < 1 || deptChoice > departments.length) {
            System.out.println("Invalid department choice.");
            return;
        }
        Department department = departments[deptChoice - 1];

        ArrayList<Doctor> inDepartment = Hospital.getDoctorsIn(departments[deptChoice - 1]);

        if (inDepartment.isEmpty()) {
            System.out.println("No doctors in this department yet.");
            return;
        }

        System.out.println("\nSelect a doctor:");
        for (int i = 0; i < inDepartment.size(); i++) {
            System.out.println((i + 1) + ". " + inDepartment.get(i));
        }
        int doctorChoice = readValidNumber(input);
        if (doctorChoice < 1 || doctorChoice > inDepartment.size()) {
            System.out.println("Invalid doctor choice.");
            return;
        }

        targetPatient.assignDoctor(inDepartment.get(doctorChoice - 1));
        System.out.println("Patient " +  targetPatient.getName() + " is now assigned to "
                +  targetPatient.getAttendingDoctor() + ".");
    }


    public static int readValidNumber(Scanner input) {
        int number = 0;
        boolean isValid = false;
        while (!isValid) {
            String userInput = input.nextLine();
            try {
                number = Integer.parseInt(userInput.trim());
                isValid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number: ");
            }
        }
        return number;
    }
}
