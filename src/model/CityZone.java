package model;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;

public class CityZone {
    private String zoneName;
    private List<ResourceHub> hubs;
    private List<PowerStation> powerStations;
    private List<EmergencyService> emergencyServices;

    public CityZone(String zoneName) {
        this.zoneName = zoneName;
        this.hubs = new ArrayList<>();
        this.powerStations = new ArrayList<>();
        this.emergencyServices = new ArrayList<>();
    }

    public void addHub(ResourceHub hub) {
        hubs.add(hub);
    }

    public void addPowerStation(PowerStation ps) {
        powerStations.add(ps);
    }

    public void addEmergencyService(EmergencyService es) {
        emergencyServices.add(es);
    }
    

    public String getZoneReport() {
        StringBuilder sb = new StringBuilder("Zone: " + zoneName + "\n");

        sb.append("Transport Hubs:\n");
        for (ResourceHub hub : hubs) {
            sb.append(hub.generateHubReport()).append("\n");
        }

        sb.append("Power Stations:\n");
        for (PowerStation ps : powerStations) {
            sb.append(ps.generateUsageReport()).append("\n");
        }

        sb.append("Emergency Services:\n");
        for (EmergencyService es : emergencyServices) {
            sb.append(es.generateUsageReport()).append("\n");
        }

        return sb.toString();
    }
    public void saveToFile(String filename) {
    try (Writer writer = new FileWriter(filename)) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        gson.toJson(this, writer);
        System.out.println("CityZone saved to file: " + filename);
    } catch (IOException e) {
        System.out.println("Error saving CityZone: " + e.getMessage());
    }
}

public static CityZone loadFromFile(String filename) {
    try (Reader reader = new FileReader(filename)) {
        Gson gson = new Gson();
        CityZone zone = gson.fromJson(reader, CityZone.class);
        System.out.println("CityZone loaded from file: " + filename);
        return zone;
    } catch (IOException e) {
        System.out.println("Error loading CityZone: " + e.getMessage());
        return null;
    } catch (Exception e) {
        System.out.println("Corrupted CityZone file or invalid format.");
        return null;
    }
}


    @Override
    public String toString() {
        return "CityZone: " + zoneName +
               ", Hubs: " + hubs.size() +
               ", PowerStations: " + powerStations.size() +
               ", Emergency Services: " + emergencyServices.size();
    }
}
