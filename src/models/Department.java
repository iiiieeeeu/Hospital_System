package models;

public enum Department {
    EMERGENCY("Emergency"),
    SURGERY("Surgery"),
    PEDIATRICS("Pediatrics"),
    CARDIOLOGY("Cardiology"),
    INTERNAL_MEDICINE("Internal Medicine");

    private final String label;

    Department(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
