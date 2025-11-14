package org.example.Enums;

public enum MeatType {
    STEAK("Steak", 1.00, 2.00, 3.00),
    HAM("Ham", 1.00, 2.00, 3.00),
    SALAMI("Salami", 1.00, 2.00, 3.00),
    ROAST_BEEF("Roast Beef", 1.00, 2.00, 3.00),
    CHICKEN("Chicken", 1.00, 2.00, 3.00),
    BACON("Bacon", 1.00, 2.00, 3.00);

    private final String displayName;

    private final double price4;
    private final double price8;
    private final double price12;

    MeatType(String displayName, double price4, double price8, double price12) {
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
