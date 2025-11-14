package org.example;

import org.example.Enums.SideType;
import org.example.Interfaces.OrderItem;

import java.util.ArrayList;
import java.util.List;

public class Side implements OrderItem {

    private final SideType type;
    private final int quantity;

    public Side(SideType type) {
        this(type, 1);
    }

    public Side(SideType type, int quantity) {
        this.type = type;
        this.quantity = Math.max(1, quantity);
    }

    @Override
    public double getPrice() {
        return type.getPrice() * quantity;
    }

    @Override
    public List<String> toReceiptLines() {
        List<String> lines = new ArrayList<>();
        lines.add(String.format("Side (%s) x%d - $%.2f", type.getDisplayName(), quantity, getPrice()));
        return lines;
    }
}
