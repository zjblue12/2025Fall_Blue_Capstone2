package org.example;

import org.example.Enums.*;
import org.example.Interfaces.OrderItem;

import org.example.Enums.*;
import java.util.ArrayList;
import java.util.List;

public class Sandwich implements OrderItem {

    private final BreadType bread;
    SandwichSize size;
    private boolean toasted;
    private final List<Ingredient> ingredients = new ArrayList<>();

    public Sandwich(BreadType bread, SandwichSize size, boolean toasted) {
        this.bread = bread;
        this.size = size;
        this.toasted = toasted;
    }

    public SandwichSize getSize() {
        return size;
    }

    public BreadType getBread() {
        return bread;
    }

    public boolean isToasted() {
        return toasted;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public void addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }

    @Override
    public double getPrice() {
        double price = size.getBasePrice();
        for (Ingredient ing : ingredients) {
            price += ing.getPrice(size);
        }
        return price;
    }

    @Override
    public List<String> toReceiptLines() {
        List<String> lines = new ArrayList<>();
        lines.add(toReceiptLine());
        return lines;
    }

    public String toReceiptLine() {
        StringBuilder sb = new StringBuilder();
        sb.append(size.getDisplayName())
                .append(" Sandwich on ")
                .append(bread.getDisplayName());

        if (toasted) sb.append(" (Toasted)");
        sb.append("\n");

        for (Ingredient ing : ingredients) {
            sb.append("  - ")
                    .append(ing.getValue().toString().replace("_", " "))
                    .append(" x").append(ing.getQuantity())
                    .append(" ($").append(String.format("%.2f", ing.getPrice(size))).append(")")
                    .append("\n");
        }

        sb.append("  Sandwich Total: $")
                .append(String.format("%.2f", getPrice()))
                .append("\n");

        return sb.toString();
    }

    @Override
    public String toString() {
        return "Sandwich (" + size.getDisplayName() + " on " + bread.getDisplayName() + ")";
    }
}
