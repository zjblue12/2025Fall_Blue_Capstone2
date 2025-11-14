package org.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptFileManager {

    private static final String DIRECTORY = "src/main/resources/receipts";

    public static void saveReceipt(String receiptText) {
        File dir = new File(DIRECTORY);
        if (!dir.exists()) dir.mkdirs();

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        String filename = DIRECTORY + "/receipt_" + timestamp + ".txt";

        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(receiptText);
            System.out.println("Receipt saved to: " + filename);
        } catch (IOException e) {
            System.out.println("Error writing receipt: " + e.getMessage());
        }
    }
}
