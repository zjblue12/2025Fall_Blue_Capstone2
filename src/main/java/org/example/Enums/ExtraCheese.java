package org.example.Enums;

public enum ExtraCheese {
    EXTRA_CHEESE(0.30, 0.60, 0.90);

    private final double price4;
    private final double price8;
    private final double price12;

    ExtraCheese(double price4, double price8, double price12) {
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
