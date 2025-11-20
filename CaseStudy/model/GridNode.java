package CaseStudy.model;

import java.text.DecimalFormat;

public class GridNode {
private int id;
private double load;
private String type;
private int zone;
private String status;

public GridNode(int id, double load, String type, int zone) {
    this.id = id;
    this.load = load;
    this.type = type;
    this.zone = zone;
    this.status = "NORMAL";
}

public int getId() { return id; }
public double getLoad() { return load; }
public String getType() { return type; }
public int getZone() { return zone; }
public String getStatus() { return status; }

public void setLoad(double load) {
    this.load = load;
    updateStatus();
}

private void updateStatus() {
    if (load > 6.0) status = "HIGH";
    else if (load < 1.0) status = "LOW";
    else status = "NORMAL";
}

@Override
public String toString() {
    DecimalFormat df = new DecimalFormat("#.##");
    return String.format("Node[%d] %s: %s kW (%s) Zone-%d",
            id, type, df.format(load), status, zone);
}
}