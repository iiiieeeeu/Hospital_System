package controllers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import models.BloodType;
import models.Department;
import models.Doctor;
import models.Gender;
import models.Patient;
public class Hospital {
    private static final ArrayList<Patient> activePatients = new ArrayList<>();
    private static final ArrayList<Patient> dischargedPatients = new ArrayList<>();
    private static final ArrayList<Doctor> doctors = new ArrayList<>();
    private static int nextDoctorId = 1;

    private Hospital() { }   // يمنع new Hospital()

    // ---------- المرضى ----------
    public static Patient registerPatient(String name, int age, Gender gender,
                                          BloodType bloodType, String history, String allergies) {
        Patient p = new Patient(name, age, gender, bloodType, history, allergies);
        activePatients.add(p);     // إذا رمى الـ constructor خطأ لا يصل هذا السطر
        return p;
    }

    public static Patient findPatient(int patientNumber) {
        for (Patient p : activePatients) {
            if (p.getPatientNumber() == patientNumber) {
                return p;
            }
        }
        return null;               // null تعني: غير موجود
    }

    public static Patient dischargePatient(int patientNumber) {
        Patient p = findPatient(patientNumber);
        if (p == null) {
            return null;
        }
        activePatients.remove(p);
        dischargedPatients.add(p);
        return p;
    }

    public static int getActiveCount()     { return activePatients.size(); }
    public static int getDischargedCount() { return dischargedPatients.size(); }

    public static List<Patient> getDischargedPatients() {
        return Collections.unmodifiableList(dischargedPatients);
    }

    // ---------- الأطباء ----------
    public static Doctor addDoctor(String name, Department department) {
        if (name != null) {
            for (Doctor existing : doctors) {
                if (existing.getName().equalsIgnoreCase(name.trim())
                        && existing.getDepartment() == department) {
                    throw new IllegalArgumentException("Doctor already exists in this department.");
                }
            }
        }
        Doctor d = new Doctor(nextDoctorId, name, department);
        nextDoctorId++;
        doctors.add(d);
        return d;
    }

    public static ArrayList<Doctor> getDoctorsIn(Department department) {
        ArrayList<Doctor> result = new ArrayList<>();
        for (Doctor d : doctors) {
            if (d.getDepartment() == department) {
                result.add(d);
            }
        }
        return result;
    }

    public static List<Doctor> getAllDoctors() {
        return Collections.unmodifiableList(doctors);
    }

    // ---------- فحص مدخلات ----------
    public static boolean isInRange(int value, int min, int max) {
        return value >= min && value <= max;
    }
}