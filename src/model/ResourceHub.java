package model;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;

public class ResourceHub{
    private String hubName;
    private List<TransportUnit> transportUnits;

    public ResourceHub(String hubName) {
        this.hubName = hubName;
        this.transportUnits = new ArrayList<>();
    }

    public void addTransportUnit(TransportUnit unit) {
        transportUnits.add(unit);
    }

    public List<TransportUnit> getTransportUnits() {
        return transportUnits;
    }

    public String getHubName() {
        return hubName;
    }

    public String generateHubReport() {
        String report = "ResourceHub: " + hubName + "\n";
        for (TransportUnit unit : transportUnits) {
            report += unit.generateUsageReport() + "\n";
        }
        return report;
    }

    @Override
    public String toString() {
        return "Hub Name: " + hubName + ", Units: " + transportUnits.size();
    }
}