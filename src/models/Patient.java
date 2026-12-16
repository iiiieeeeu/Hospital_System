package models;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Patient {
    private String name;
    private int age;
    private Gender gender;
    private BloodType bloodType;
    private String medicalHistory;
    private String drugAllergies;
    private final int patientNumber;
    private static int patientCounter = 1;

    private ArrayList<MedicalService> medicalServices;
    public List<MedicalService> getServices() {
        return Collections.unmodifiableList(medicalServices);
    }
    public Patient(String name, int age, Gender gender, BloodType bloodType,
                   String medicalHistory, String drugAllergies) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Patient name is required.");
        if (age < 0 || age > 120)
            throw new IllegalArgumentException("Age must be between 0 and 120.");
        if (gender == null || bloodType == null)
            throw new IllegalArgumentException("Gender and blood type are required.");

        this.patientNumber = patientCounter++;
        this.name = name.trim();
        this.age = age;
        this.gender = gender;
        this.bloodType = bloodType;
        this.medicalHistory = clean(medicalHistory);
        this.drugAllergies = clean(drugAllergies);
        this.medicalServices = new ArrayList<>();

    }

    private static String clean(String text) {
        return (text == null || text.isBlank()) ? "None" : text.trim();
    }
    
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public Gender getGender() {
        return gender;
    }
    public BloodType getBloodType() {
        return bloodType;
    }
    public String getMedicalHistory() {
        return medicalHistory;
    }
    public int getPatientNumber() {
        return patientNumber;
    }
    public String getDrugAllergies() {
        return drugAllergies;
    }



    public void addService(MedicalService medicalService) {
        if (medicalService == null) {
            throw new IllegalArgumentException("Medical service cannot be null.");
        }
        if (medicalServices == null) {
            medicalServices = new ArrayList<>();
        }
        medicalServices.add(medicalService);
    }
    public double calculateTotalCost() {
        double totalCost = 0;
        if (medicalServices != null) {
            for (MedicalService s: medicalServices) {
                totalCost += s.getPrice();          }
        }
        return totalCost;
    }
    private Doctor attendingDoctor;

    public void assignDoctor(Doctor doctor) {
        if (doctor == null) {
            throw new IllegalArgumentException("Doctor is required.");
        }
        this.attendingDoctor = doctor;
    }

    public Doctor getAttendingDoctor() {
        return attendingDoctor;
    }

    public Department getDepartment() {
        return attendingDoctor == null ? null : attendingDoctor.getDepartment();}
        @Override
        public String toString() {
            return name + " (ID: " + patientNumber + ")";
        }
    }






