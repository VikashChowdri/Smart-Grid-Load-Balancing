package CaseStudy;

import CaseStudy.service.GridManager;
import CaseStudy.service.MenuHandler;
import CaseStudy.utils.OperationLogger;

import java.util.Scanner;

public class SmartGridLoadBalancing {
public static void main(String[] args) {
    OperationLogger logger = new OperationLogger();
    Scanner scanner = new Scanner(System.in);
    GridManager gridManager = new GridManager(logger, scanner);
    MenuHandler menuHandler = new MenuHandler(gridManager, logger, scanner);

    System.out.println("Smart Grid Load Balancing System Started!");
    System.out.println("Using Segment Trees for O(log n) operations");

    menuHandler.run();
}
}