package org.example.Enums;

public enum SandwichSize {
    FOURINCHES("4 inches",4, 5.50),
    EIGHTINCHES("8 Inches", 8, 7.00),
    TWELVEINCHES("12 Inches", 12, 8.50);

    private final String displayName;
    private final int inches;
    private final double basePrice;

    SandwichSize(String displayName, int inches, double basePrice) {
        this.displayName = displayName;
        this.inches = inches;
        this.basePrice = basePrice;
    }

    public String getDisplayName() {
        return displayName;
    }
    public int getInches() {
        return inches;
    }

    public double getBasePrice() {
        return basePrice;
    }

    @Override
    public String toString() {
        return inches + "\"";
    }
}
