package org.example;

import org.example.Enums.DrinkSize;
import org.example.Enums.DrinkType;
import org.example.Interfaces.OrderItem;

import java.util.ArrayList;
import java.util.List;

public class Drink implements OrderItem {

    private DrinkType type;
    private DrinkSize size; // may be null for fixed-price drink

    public Drink(DrinkType type, DrinkSize size) {
        this.type = type;
        this.size = size;
    }

    @Override
    public double getPrice() {

        if (type.hasFixedPrice()) {
            return type.getFixedPrice();
        }

        return size.getPrice();
    }

    @Override
    public List<String> toReceiptLines() {
        List<String> lines = new ArrayList<>();

        if (type.hasFixedPrice()) {
            lines.add(String.format("Drink (%s) - $%.2f",
                    type.getDisplayName(),
                    getPrice()
            ));
        } else {
            lines.add(String.format("Drink (%s, %s) - $%.2f",
                    type.getDisplayName(),
                    size.name(),
                    getPrice()
            ));
        }

        return lines;
    }
}
