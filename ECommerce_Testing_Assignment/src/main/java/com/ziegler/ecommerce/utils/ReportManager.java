package com.ziegler.ecommerce.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ReportManager {
    private static final List<String> lines = new ArrayList<>();
    private static final AtomicInteger skippedElements = new AtomicInteger(0);
    private static double totalCost = 0.0;

    public static synchronized void log(String s) {
        System.out.println("[REPORT] " + s);
        lines.add(s);
    }

    public static void addSkipped() {
        skippedElements.incrementAndGet();
    }

    public static void addCost(double cost) {
        totalCost += cost;
    }

    public static void writeOut() {
        try {
            Path p = Path.of("report.txt");
            if (!Files.exists(p)) Files.createFile(p);
            try (FileWriter fw = new FileWriter(p.toFile(), true)) {
                fw.write("\n==== Execution @ " + LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) + " ====\n");
                for (String l : lines) fw.write(l + "\n");
                fw.write("Total Product Cost: " + String.format("%.2f", totalCost) + "\n");
                fw.write("Skipped/Unavailable Elements: " + skippedElements.get() + "\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
