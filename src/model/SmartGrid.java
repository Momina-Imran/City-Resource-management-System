package model;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;


public class SmartGrid {
    private List<PowerStation> powerStations;
    private List<Consumer> consumers;
    private Map<Consumer, PowerStation> consumerConnections;
    private static double totalEnergyConsumed = 0.0;

   public static double getTotalEnergyConsumed() {
    return totalEnergyConsumed;
}

    public SmartGrid() {
        this.powerStations = new ArrayList<>();
        this.consumers = new ArrayList<>();
        this.consumerConnections = new HashMap<>();
    }

    // Add a power station to the grid
    public void addPowerStation(PowerStation ps) {
        powerStations.add(ps);
    }

    // Add a consumer (household or industry)
    public void addConsumer(Consumer c) {
        consumers.add(c);
    }

    // Connect a consumer to a power station
    public void connectConsumerToStation(Consumer c, PowerStation ps) {
        if (consumers.contains(c) && powerStations.contains(ps)) {
            consumerConnections.put(c, ps);
        } else {
            System.out.println("Consumer or PowerStation not registered in grid.");
        }
    }

    // Record energy consumption for a consumer
    public void recordConsumption(Consumer c, double units) {
        if (consumerConnections.containsKey(c)) {
            c.consumeEnergy(units);
            totalEnergyConsumed += units;
        } else {
            System.out.println("Consumer not connected to any PowerStation.");
        }
    }

    // Trigger alert for all power stations with outage
    public void alertIfOutage() {
        for (PowerStation ps : powerStations) {
            if (ps instanceof Alertable) {
                ((Alertable) ps).sendEmergencyAlert();
            }
        }
    }

    // Print usage reports for all consumers
    public void printAllConsumerReports() {
        for (Consumer c : consumers) {
            System.out.println(c.getConsumptionReport());
        }
    }

    // Get total energy consumed in the city
    public double getTotalConsumption() {
    double total = 0;
    for (Consumer c : consumers) {
        total += c.getEnergyConsumed();
    }
    return total;
}


 public List<Consumer> getConsumersByStation(PowerStation ps) {
    List<Consumer> result = new ArrayList<>();

    // Loop through all consumers
    for (Consumer c : consumerConnections.keySet()) {
        // Get the station that this consumer is connected to
        PowerStation connectedStation = consumerConnections.get(c);

        // If it matches the input station, add the consumer to the result
        if (connectedStation.equals(ps)) {
            result.add(c);
        }
    }

    return result;
}
public void saveToFile(String filename) {
    try (Writer writer = new FileWriter(filename)) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        gson.toJson(this, writer);
        System.out.println("SmartGrid saved to file: " + filename);
    } catch (IOException e) {
        System.out.println("Error saving SmartGrid: " + e.getMessage());
    }
}

public static SmartGrid loadFromFile(String filename) {
    try (Reader reader = new FileReader(filename)) {
        Gson gson = new Gson();
        SmartGrid grid = gson.fromJson(reader, SmartGrid.class);
        System.out.println("SmartGrid loaded from file: " + filename);
        return grid;
    } catch (IOException e) {
        System.out.println("Error loading SmartGrid: " + e.getMessage());
        return null;
    } catch (Exception e) {
        System.out.println("Corrupted file or invalid format.");
        return null;
    }
}


}