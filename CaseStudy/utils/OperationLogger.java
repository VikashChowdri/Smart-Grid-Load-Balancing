package CaseStudy.utils;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class OperationLogger {
private List<String> operations;
private DateTimeFormatter timeFormatter;

public OperationLogger() {
    this.operations = new ArrayList<>();
    this.timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
}

public void log(String operation) {
    String timestamp = LocalTime.now().format(timeFormatter);
    operations.add(String.format("[%s] %s", timestamp, operation));

    if (operations.size() > 10) {
        operations.remove(0);
    }
}

public void printRecentOperations() {
    System.out.println("\n=== RECENT OPERATIONS ===");
    if (operations.isEmpty()) {
        System.out.println("No operations yet.");
    } else {
        for (String op : operations) {
            System.out.println(op);
        }
    }
}
}