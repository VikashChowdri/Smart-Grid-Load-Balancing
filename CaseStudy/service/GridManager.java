package CaseStudy.service;

import CaseStudy.segmenttree.SegmentTree;
import CaseStudy.model.GridNode;
import CaseStudy.utils.OperationLogger;

import java.text.DecimalFormat;
import java.util.Random;
import java.util.Scanner;




public class GridManager {
private static final int GRID_SIZE = 16;
private SegmentTree segmentTree;
private GridNode[] gridNodes;
private OperationLogger logger;
private DecimalFormat df;
private Scanner scanner;
public GridManager(OperationLogger logger, Scanner scanner) {
    this.segmentTree = new SegmentTree(GRID_SIZE);
    this.gridNodes = new GridNode[GRID_SIZE];
    this.logger = logger;
    this.df = new DecimalFormat("#.##");
    this.scanner = scanner;
    initializeGrid();
}

private void initializeGrid() {
    String[] types = {"HOME", "OFFICE", "CHARGING_STATION", "INDUSTRIAL"};
    Random random = new Random();
    for (int i = 0; i < GRID_SIZE; i++) {
        double baseLoad = 2.0 + random.nextDouble() * 5.0;
        String type = types[random.nextInt(types.length)];
        int zone = i / 4;
        gridNodes[i] = new GridNode(i, baseLoad, type, zone);
        segmentTree.update(i, baseLoad);
    }
    logger.log("Grid initialized with " + GRID_SIZE + " nodes");
}



public void displayGrid() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                SMART GRID LOAD BALANCING SYSTEM ");
        System.out.println("=".repeat(80));
        
        // Grid statistics
        double totalLoad = segmentTree.getTotalLoad();
        double avgLoad = totalLoad / GRID_SIZE;
        double maxLoad = 0, minLoad = Double.MAX_VALUE;
        
        for (GridNode node : gridNodes) {
            maxLoad = Math.max(maxLoad, node.getLoad());
            minLoad = Math.min(minLoad, node.getLoad());
        }
        
        System.out.println("GRID STATISTICS:");
        System.out.println("   Total Load: " + df.format(totalLoad) + " kW");
        System.out.println("   Average Load: " + df.format(avgLoad) + " kW");
        System.out.println("   Peak Load: " + df.format(maxLoad) + " kW");
        System.out.println("   Min Load: " + df.format(minLoad) + " kW");
        
        // Grid nodes display
        System.out.println("\nGRID NODES:");
        for (int i = 0; i < GRID_SIZE; i++) {
            if (i % 4 == 0) {
                System.out.println("\n   Zone " + (i/4) + ":");
            }
            System.out.println("      " + gridNodes[i]);
        }
        
        // Zone summary
        System.out.println("\nZONE SUMMARY:");
        for (int zone = 0; zone < 4; zone++) {
            double zoneLoad = segmentTree.querySum(zone * 4, zone * 4 + 3);
            System.out.println("   Zone " + zone + ": " + df.format(zoneLoad) + " kW");
        }
}



public void performPointUpdate() {
    System.out.print("Enter node ID (0-" + (GRID_SIZE - 1) + "): ");
    int nodeId = scanner.nextInt();
    System.out.print("Enter new load (kW): ");
    double newLoad = scanner.nextDouble();

    segmentTree.update(nodeId, newLoad);
    gridNodes[nodeId].setLoad(newLoad);

    logger.log("Point Update: Node " + nodeId + " → " + df.format(newLoad) + " kW");
}

public void performRangeUpdate() {
    System.out.print("Enter range start: ");
    int start = scanner.nextInt();
    System.out.print("Enter range end: ");
    int end = scanner.nextInt();
    System.out.print("Enter load change: ");
    double change = scanner.nextDouble();

    segmentTree.rangeUpdate(start, end, change);
    for (int i = start; i <= end; i++) {
        gridNodes[i].setLoad(Math.max(0, gridNodes[i].getLoad() + change));
    }

    logger.log("Range Update: Nodes " + start + "-" + end + " by " + df.format(change));
}

public void performRangeQuery() {
    System.out.print("Enter range start: ");
    int start = scanner.nextInt();
    System.out.print("Enter range end: ");
    int end = scanner.nextInt();

    double sum = segmentTree.querySum(start, end);
    double avg = sum / (end - start + 1);

    System.out.println("Range [" + start + "-" + end + "]: " + df.format(sum) + " kW total, " + df.format(avg) + " kW avg");
    logger.log("Range Query: " + start + "-" + end + " = " + df.format(sum) + " kW");
}

public void performEmergencyLoadShedding() {
    System.out.print("Enter zone (0-3): ");
    int zone = scanner.nextInt();
    System.out.print("Enter reduction %: ");
    double reduction = scanner.nextDouble();

    int start = zone * 4, end = zone * 4 + 3;
    double zoneLoad = segmentTree.querySum(start, end);
    double reductionAmount = -(zoneLoad * reduction / 100.0) / 4;

    segmentTree.rangeUpdate(start, end, reductionAmount);
    for (int i = start; i <= end; i++) {
        gridNodes[i].setLoad(Math.max(0, gridNodes[i].getLoad() + reductionAmount));
    }

    logger.log("Emergency Load Shedding: Zone " + zone + " reduced by " + reduction + "%");
}

public void performMinMaxQuery() {
    System.out.print("Enter range start: ");
    int l = scanner.nextInt();
    System.out.print("Enter range end: ");
    int r = scanner.nextInt();
    System.out.println("Min Load = " + df.format(segmentTree.queryMin(l, r)) + " kW");
    System.out.println("Max Load = " + df.format(segmentTree.queryMax(l, r)) + " kW");
}

public void detectZonePeak() {
    int bestZone = -1;
    double peak = -1;
    for (int z = 0; z < 4; z++) {
        double zoneLoad = segmentTree.querySum(z * 4, z * 4 + 3);
        if (zoneLoad > peak) {
            peak = zoneLoad;
            bestZone = z;
        }
    }
    System.out.println("Zone " + bestZone + " has peak demand: " + df.format(peak) + " kW");
}

public SegmentTree getSegmentTree() {
    return segmentTree;
}

public GridNode[] getGridNodes() {
    return gridNodes;
}
}