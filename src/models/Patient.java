package models;
import java.util.ArrayList;
public class Patient {
    private String name;
    private final int patientNumber;
    private static int patientCounter = 1;
    private ArrayList<Service> services;

    public Patient(String name) {
        this.name = name;
        this.patientNumber = patientCounter++;
        this.services = new ArrayList<>();
       
    }
    
    public String getName() {
        return name;
    }

    public int getPatientNumber() {
        return patientNumber;
    }

    public ArrayList<Service> getServices() {
        return services;
    }
    public void addService(Service service) {
        if (services == null) {
            services = new ArrayList<>();
        }
        services.add(service);
    }
    public double calculateTotalCost() {
        double totalCost = 0;
        if (services != null) {
            for (Service s: services) {
                totalCost += s.getPrice();          }
        }
        return totalCost;
    }
}



