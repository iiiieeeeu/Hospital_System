package models;
public class MedicalService {
    private String name;
    private double price;

    public MedicalService(String name, double price) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Service name is required.");
        if (price < 0)
            throw new IllegalArgumentException("Price cannot be negative.");
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
