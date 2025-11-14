package org.example;

import org.example.Interfaces.OrderItem;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private final List<OrderItem> items = new ArrayList<>();
    private double totalPrice = 0.0;

    public void addItem(OrderItem item) {
        items.add(item);
        calculateTotal();
    }

    public void removeItem(OrderItem item) {
        items.remove(item);
        calculateTotal();
    }

    public List<OrderItem> getItems() { return items; }

    public double getTotalPrice() { return totalPrice; }

    private void calculateTotal() {
        totalPrice = 0.0;
        for (OrderItem item : items) totalPrice += item.getPrice();
    }

    // Returns a list of lines for the receipt
    public List<String> toReceiptLines() {
        List<String> lines = new ArrayList<>();
        lines.add("=== Order Receipt ===");
        lines.add("");
        for (OrderItem item : items) {
            lines.addAll(item.toReceiptLines());
            lines.add("");
        }
        lines.add("-----------------------");
        lines.add(String.format("TOTAL: $%.2f", totalPrice));
        return lines;
    }

    @Override
    public String toString() {
        return String.join("\n", toReceiptLines());
    }
}
