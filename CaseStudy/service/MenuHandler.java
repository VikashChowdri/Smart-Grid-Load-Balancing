package CaseStudy.service;

import CaseStudy.utils.OperationLogger;
import java.util.Scanner;

public class MenuHandler {
private GridManager gridManager;
private OperationLogger logger;
private Scanner scanner;
public MenuHandler(GridManager gridManager, OperationLogger logger, Scanner scanner) {
    this.gridManager = gridManager;
    this.logger = logger;
    this.scanner = scanner;
}

public void run() {
    while (true) {
        showMenu();
        int choice = scanner.nextInt();
        switch (choice) {
            case 1 -> gridManager.displayGrid();
            case 2 -> gridManager.performPointUpdate();
            case 3 -> gridManager.performRangeQuery();
            case 4 -> gridManager.performRangeUpdate();
            case 5 -> gridManager.performEmergencyLoadShedding();
            case 6 -> logger.printRecentOperations();
            case 7 -> gridManager.performMinMaxQuery();
            case 8 -> gridManager.detectZonePeak();
            case 9 -> { System.out.println("Exiting Smart Grid System..."); return; }
            default -> System.out.println("Invalid option!");
        }
    }
}

private void showMenu() {
    System.out.println("\n=== MAIN MENU ===");
    System.out.println("1. Display Grid Status");
    System.out.println("2. Point Update (Single Node)");
    System.out.println("3. Range Query (Sum/Average)");
    System.out.println("4. Range Update (Bulk Operation)");
    System.out.println("5. Emergency Load Shedding");
    System.out.println("6. View Operation Log");
    System.out.println("7. Range Min/Max Query");
    System.out.println("8. Zone Peak Detection");
    System.out.println("9. Exit");
    System.out.print("Choose option: ");
}
}