
package model;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;

//power station:
public class PowerStation extends CityResource implements Reportable, Alertable {
    private double energyOutput;
    private boolean hasOutage;
    private double energyRatePerUnit;

    public PowerStation(String resourceID, String location, String status, double energyOutput, boolean hasOutage, double energyRatePerUnit) {
        super(resourceID, location, status);
        this.energyOutput = energyOutput;
        this.hasOutage = hasOutage;
        this.energyRatePerUnit = energyRatePerUnit;
    }

    //setters and getters
    public void setEnergyOutput(double energyOutput) {
        this.energyOutput = energyOutput;
    }
    public void setHasOutage(boolean hasOutage) {
        this.hasOutage = hasOutage;
    }
    public double getEnergyOutput() {
        return energyOutput;
    }
    public boolean gethasOutage() {
        return hasOutage;
    }
    public double getEnergyRatePerUnit() {
        return energyRatePerUnit;
    }
    public void setEnergyRatePerUnit(double energyRatePerUnit) {
        this.energyRatePerUnit = energyRatePerUnit;
    }


    @Override
    public double calculateMaintenanceCost() {
        return energyOutput * energyRatePerUnit;
    }

    @Override
    public void sendEmergencyAlert() {
        if (hasOutage) {
            System.out.println("ALERT: Power outage at " + location + " (Station ID: " + resourceID + ")");
        }
    }
     
public static void savePowerStationsToFile(List<PowerStation> stations, String filename) {
    try (Writer writer = new FileWriter(filename)) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        gson.toJson(stations, writer);
        System.out.println(" PowerStations saved to " + filename);
    } catch (IOException e) {
        System.out.println(" Error saving power stations: " + e.getMessage());
    }
}
public static List<PowerStation> loadPowerStationsFromFile(String filename) {
    try (Reader reader = new FileReader(filename)) {
        Gson gson = new Gson();
        return gson.fromJson(reader, new TypeToken<List<PowerStation>>() {}.getType());
    } catch (FileNotFoundException e) {
        System.out.println(" File not found. Starting with an empty power station list.");
        return new ArrayList<>();
    } catch (Exception e) {
        System.out.println(" Error loading power stations: " + e.getMessage());
        return new ArrayList<>();
    }
}


    @Override
    public String generateUsageReport() {
        return "PowerStation Report - Output: " + energyOutput + " units";
    }

    @Override
    public String toString() {
        return super.toString() + ", Output: " + energyOutput + ", Outage: " + hasOutage;
    }
}
