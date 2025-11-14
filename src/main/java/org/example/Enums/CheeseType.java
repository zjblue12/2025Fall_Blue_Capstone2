package org.example.Enums;

public enum CheeseType {
    AMERICAN("American", 0.75, 1.50, 2.25),
    PROVOLONE("Provolone", 0.75, 1.50, 2.25),
    CHEDDAR("Cheddar", 0.75, 1.50, 2.25),
    SWISS("Swiss", 0.75, 1.50, 2.25);

    private final String displayName;

    private final double price4;
    private final double price8;
    private final double price12;

    CheeseType(String displayName, double price4, double price8, double price12) {
        this.displayName = displayName;
        this.price4 = price4;
        this.price8 = price8;
        this.price12 = price12;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getPriceForSize(SandwichSize size) {
        return switch (size) {
            case FOURINCHES -> price4;
            case EIGHTINCHES -> price8;
            case TWELVEINCHES -> price12;
        };
    }

    @Override
    public String toString() {
        return displayName;
    }
}
