package org.example.Enums;

public enum ExtraMeat {
    EXTRA_MEAT(0.50, 1.00, 1.50);

    private final double price4;
    private final double price8;
    private final double price12;

    ExtraMeat(double price4, double price8, double price12) {
        this.price4 = price4;
        this.price8 = price8;
        this.price12 = price12;
    }

    public double getPriceForSize(SandwichSize size) {
        return switch (size) {
            case FOURINCHES -> price4;
            case EIGHTINCHES -> price8;
            case TWELVEINCHES -> price12;
        };
    }
}
