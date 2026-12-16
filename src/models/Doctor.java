package models;

public class Doctor {

    private final int id;
    private final String name;
    private final Department department;

    public Doctor(int id,String name, Department department) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Doctor name is required.");
        }
        if (department == null) {
            throw new IllegalArgumentException("Department is required.");
        }
        this.id = id;
        this.name = name.trim();
        this.department = department;
    }


    public String getName() { return name; }
    public int getId() {
        return id;
    }
    public Department getDepartment() { return department; }

    @Override
    public String toString() {
        return "Dr. " + name + " (" + department + ")";
    }

}