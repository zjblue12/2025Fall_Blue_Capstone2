package org.example;

import org.example.Enums.*;

public class Ingredient {

    private final IngredientType type;   // MEAT, CHEESE, SAUCE, TOPPING
    private final Enum<?> value;         // The specific enum like MeatType.STEAK, CheeseType.SWISS
    private int quantity;                // 1 = normal, 2 = extra etc.

    public Ingredient(IngredientType type, Enum<?> value, int quantity) {
        this.type = type;
        this.value = value;
        this.quantity = Math.max(1, quantity);
    }

    public IngredientType getType() {
        return type;
    }
    public Enum<?> getValue() {
        return value;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = Math.max(1, quantity);
    }

    public double getPrice(SandwichSize size) {
        // Meat
        if (value instanceof MeatType m) {
            return m.getPriceForSize(size) * quantity;
        }
        // Cheese
        if (value instanceof CheeseType c) {
            return c.getPriceForSize(size) * quantity;
        }
        // Sauce
        if (value instanceof SauceType s) {
            return s.getPrice() * quantity;
        }
        // Topping
        if (value instanceof ToppingType t) {
            return t.getPrice() * quantity;
        }
        return 0.0;
    }

    public String toReceiptString(SandwichSize size) {
        String name;
        if (value instanceof MeatType m) name = m.getDisplayName();
        else if (value instanceof CheeseType c) name = c.getDisplayName();
        else if (value instanceof SauceType s) name = s.getDisplayName();
        else if (value instanceof ToppingType t) name = t.getDisplayName();
        else name = value.toString();

        double price = getPrice(size);
        if (price <= 0.0) {
            return String.format("%s (included)", name);
        } else {
            return String.format("%s x%d - $%.2f", name, quantity, price);
        }
    }
}
