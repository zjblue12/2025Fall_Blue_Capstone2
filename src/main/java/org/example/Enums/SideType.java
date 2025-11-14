package org.example.Enums;

public enum SideType {
    AU_JUS("Au Jus", 0.00),
    SAUCE("Sauce", 0.00),
    CHIPS("Chips", 1.50);

    private final String displayName;
    private final double price;

    SideType(String displayName, double price) {
        this.displayName = displayName;
        this.price = price;
    }

    public String getDisplayName() { return displayName; }
    public double getPrice() { return price; }

    @Override
    public String toString() { return displayName; }
}
