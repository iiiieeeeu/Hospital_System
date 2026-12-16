package mainapp;

import java.util.Scanner;

import controllers.Hospital;

import models.MedicalService;
import controllers.MenuOptions; 


import models.Department;



public class Main {
    private static Scanner input = new Scanner(System.in);

    private static final MedicalService[] HOSPITAL_MEDICAL_SERVICES = {
            new MedicalService("General Checkup", 50000),
            new MedicalService("Blood Test", 30000),
            new MedicalService("X-Ray", 40000),
            new MedicalService("ECG (Heart Test)", 50000),
            new MedicalService("Surgery", 500000),
            new MedicalService("ICU (Per Day)", 100000),
    };


    public static void main(String[] args) {
      Hospital.addDoctor( "Ahmed Mohammed", Department.EMERGENCY);
        Hospital.addDoctor( "Huda Muntadher", Department.SURGERY);
        Hospital.addDoctor("Batool Mohammed", Department.PEDIATRICS);

        while (true) {
            MenuOptions.printMainMenu();
            int choice = MenuOptions.readValidNumber(input);
            switch (choice) {
                case 1:
                    MenuOptions.addNewPatient(input);
                    break;
                case 2:
                    MenuOptions.addServiceToPatient(input, HOSPITAL_MEDICAL_SERVICES);
                    break;
                case 3:
                    MenuOptions.searchPatient(input);
                    break;
                case 4:
                    MenuOptions.dischargePatient(input);
                    break;
                case 5:
                    MenuOptions.hospitalDashboard();
                    break;
                case 6:
                    MenuOptions.assignDoctor(input);
                    break;
                case 7:
                    System.out.println("Exiting the system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

}
