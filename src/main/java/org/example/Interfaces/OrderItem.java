package org.example.Interfaces;

import java.util.List;

public interface OrderItem {
    double getPrice();
    List<String> toReceiptLines();
}
