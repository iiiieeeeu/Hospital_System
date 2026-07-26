package mainapp;
 
import java.util.Scanner;
import models.Patient;
import models.Service;
import controllers.MenuOptions; 
import java.util.ArrayList;

public class Main {
    private static Scanner input = new Scanner(System.in);
    private static ArrayList<Patient> activePatients = new ArrayList<>();
    private static ArrayList<Patient> dischargedPatients = new ArrayList<>();
    private static final Service[] hospitalServices = {
            new Service("General Checkup", 50),
            new Service("Blood Test", 30),
            new Service("X-Ray", 40000),
            new Service("ECG (Heart Test)", 50000),
            new Service("Surgery", 500000),
            new Service("ICU (Per Day)", 100000),
    };

    public static void main(String[] args) {
        while (true) {
            MenuOptions.printMainMenu();
            int choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1:
                    MenuOptions.addNewPatient(input, activePatients);
                    break;
                case 2:
                    MenuOptions.addServiceToPatient(input, activePatients, hospitalServices);
                    break;
                case 3:
                    MenuOptions.searchPatient(input, activePatients);
                    break;
                case 4:
                    MenuOptions.dischargePatient(input, activePatients, dischargedPatients);
                    break;
                case 5:
                    MenuOptions.hospitalDashboard(activePatients, dischargedPatients);
                    break;
                case 6:
                    System.out.println("Exiting the system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

}
