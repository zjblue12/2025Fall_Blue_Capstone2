package org.example.Enums;

public enum DrinkType {
    COKE("Coke"),
    DIET_COKE("Diet Coke"),
    SPRITE("Sprite"),
    WATER("Water", 1.00),
    LEMONADE("Lemonade");

    private final String displayName;
    private final Double fixedPrice; // null -> size-based

    DrinkType(String displayName) {
        this.displayName = displayName;
        this.fixedPrice = null;
    }

    DrinkType(String displayName, double fixedPrice) {
        this.displayName = displayName;
        this.fixedPrice = fixedPrice;
    }

    public String getDisplayName() { return displayName; }

    public boolean hasFixedPrice() {
        return fixedPrice != null;
    }

    public double getFixedPrice() {
        return fixedPrice == null ? 0.0 : fixedPrice;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
