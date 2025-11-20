package CaseStudy.testcases;

import CaseStudy.service.GridManager;
import CaseStudy.utils.OperationLogger;
// import CaseStudy.model.GridNode;

public class SmartGridAutomatedTests {

    public static void main(String[] args) {
        System.out.println("=== SMART GRID AUTOMATED TEST CASES ===");

        OperationLogger logger = new OperationLogger();
        GridManager manager = new GridManager(logger, null); // Scanner not needed

        // ---------------------------
        // Test Case 1: Point Update
        // ---------------------------
        System.out.println("\n--- Test Case 1: Point Update ---");
        int nodeId = 2;
        double newLoad = 9.0;
        manager.getSegmentTree().update(nodeId, newLoad);
        manager.getGridNodes()[nodeId].setLoad(newLoad);
        System.out.println("Updated Node " + nodeId + " to " + newLoad + " kW");
        manager.displayGrid();

        // ---------------------------
        // Test Case 2: Range Update
        // ---------------------------
        System.out.println("\n--- Test Case 2: Range Update ---");
        int start = 4, end = 7;
        double change = 3.0;
        manager.getSegmentTree().rangeUpdate(start, end, change);
        for (int i = start; i <= end; i++) {
            manager.getGridNodes()[i].setLoad(manager.getGridNodes()[i].getLoad() + change);
        }
        System.out.println("Increased load of nodes " + start + "-" + end + " by " + change + " kW");
        manager.displayGrid();

        // ---------------------------
        // Test Case 3: Emergency Load Shedding
        // ---------------------------
        System.out.println("\n--- Test Case 3: Emergency Load Shedding ---");
        int zone = 1; // Zone 1 -> Nodes 4-7
        double reductionPercent = 20.0;
        int zoneStart = zone * 4, zoneEnd = zoneStart + 3;
        double zoneLoad = manager.getSegmentTree().querySum(zoneStart, zoneEnd);
        double reductionAmount = -(zoneLoad * reductionPercent / 100.0) / 4;

        manager.getSegmentTree().rangeUpdate(zoneStart, zoneEnd, reductionAmount);
        for (int i = zoneStart; i <= zoneEnd; i++) {
            manager.getGridNodes()[i].setLoad(Math.max(0, manager.getGridNodes()[i].getLoad() + reductionAmount));
        }
        System.out.println("Applied " + reductionPercent + "% load shedding to Zone " + zone);
        manager.displayGrid();

        // ---------------------------
        // Test Case 4: Range Query
        // ---------------------------
        System.out.println("\n--- Test Case 4: Range Query ---");
        start = 0; end = 7;
        double sum = manager.getSegmentTree().querySum(start, end);
        double avg = sum / (end - start + 1);
        System.out.println("Range [" + start + "-" + end + "] Sum = " + sum + " kW, Avg = " + avg + " kW");

        // ---------------------------
        // Test Case 5: Min/Max Query
        // ---------------------------
        System.out.println("\n--- Test Case 5: Min/Max Query ---");
        double minLoad = manager.getSegmentTree().queryMin(0, 15);
        double maxLoad = manager.getSegmentTree().queryMax(0, 15);
        System.out.println("Grid Min Load = " + minLoad + " kW, Max Load = " + maxLoad + " kW");

        // ---------------------------
        // Test Case 6: Zone Peak Detection
        // ---------------------------
        System.out.println("\n--- Test Case 6: Zone Peak Detection ---");
        manager.detectZonePeak();

        // ---------------------------
        // Test Case 7: Invalid / Edge Cases
        // ---------------------------
        System.out.println("\n--- Test Case 7: Invalid / Edge Cases ---");
        System.out.println("Trying invalid point update node -1...");
        try {
            manager.getSegmentTree().update(-1, 5.0);
        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        System.out.println("Trying invalid range update 5-3...");
        try {
            manager.getSegmentTree().rangeUpdate(5, 3, 2.0);
        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        System.out.println("\n=== AUTOMATED TEST CASES EXECUTED ===");
    }
}