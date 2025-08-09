package model;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;

//transport unit:
public class TransportUnit extends CityResource implements Reportable {
    private String type; // e.g., Bus, Train
    private double fuelConsumed;
    private int passengerCount;

    public TransportUnit(String resourceID, String location, String status, String type, double fuelConsumed, int passengerCount) {
        super(resourceID, location, status);
        this.type = type;
        this.fuelConsumed = fuelConsumed;
        this.passengerCount = passengerCount;
    }

    @Override
    public double calculateMaintenanceCost() {
        return fuelConsumed * 3.5; // Example rate
    }
    public void setFuelConsumed(double fuelConsumed) {
        this.fuelConsumed = fuelConsumed;
    }
    public void setPassengerCount(int passengerCount) {
        this.passengerCount = passengerCount;
    }
    public double getFuelConsumed(){
        return fuelConsumed;
    }


    @Override
    public String generateUsageReport() {
        return "Transport Report - Type: " + type + ", Passengers: " + passengerCount;
    }

    public void updateStatusRandomly() {
    String[] statuses = {"On Time", "Delayed", "Rerouted"};
    int randomIndex = (int) (Math.random() * statuses.length);
    this.status = statuses[randomIndex];
    System.out.println("[" + type + "] ID: " + resourceID + " -> New Status: " + status);
}

public static void saveTransportUnitsToFile(List<TransportUnit> units, String filename) {
    try (Writer writer = new FileWriter(filename)) {
        Gson gson = new Gson();
        gson.toJson(units, writer);
        System.out.println("Transport units saved to: " + filename);
    } catch (IOException e) {
        System.out.println("Error saving transport units: " + e.getMessage());
    }
}


public static List<TransportUnit> loadTransportUnitsFromFile(String filename) {
    try (Reader reader = new FileReader(filename)) {
        Gson gson = new Gson();
        List<TransportUnit> units = gson.fromJson(reader, new TypeToken<List<TransportUnit>>(){}.getType());
        System.out.println("Transport units loaded from: " + filename);
        return units;
    } catch (IOException e) {
        System.out.println("Error loading transport units: " + e.getMessage());
        return null;
    }
}


    @Override
    public String toString() {
        return super.toString() + ", Type: " + type + ", Fuel: " + fuelConsumed + ", Passengers: " + passengerCount;
    }
}