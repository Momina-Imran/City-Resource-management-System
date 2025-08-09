package model;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;


public class Consumer{
    private String consumerID;
    private String type;       // e.g., "Household" or "Industry"
    private String location;
    private double energyConsumed;

    public Consumer(String consumerID, String type, String location, double energyConsumed) {
        this.consumerID = consumerID;
        this.type = type;
        this.location = location;
        this.energyConsumed = energyConsumed;
    }

    // Method to simulate energy consumption
    public void consumeEnergy(double units) {
        this.energyConsumed += units;
    }

    // Getter
    public double getEnergyConsumed() {
        return energyConsumed;
    }
    //setter
     public void setLocation(String location){
        this.location=location;

     }
    // Optional reporting method
    public String getConsumptionReport() {
        return "Consumer ID: " + consumerID +
               ", Type: " + type +
               ", Location: " + location +
               ", Energy Consumed: " + energyConsumed + " units";
    }

    // toString override for display in GUI/tables
    @Override
    public String toString() {
        return "Consumer{" +
                "ID='" + consumerID + '\'' +
                ", Type='" + type + '\'' +
                ", Location='" + location + '\'' +
                ", EnergyConsumed=" + energyConsumed +
                '}';
    }

public static void saveConsumersToFile(List<Consumer> consumers, String filename) {
    try (Writer writer = new FileWriter(filename)) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        gson.toJson(consumers, writer);
        System.out.println("Consumers saved to file: " + filename);
    } catch (IOException e) {
        System.out.println("Error saving consumers: " + e.getMessage());
    }
}

public static List<Consumer> loadConsumersFromFile(String filename) {
    try (Reader reader = new FileReader(filename)) {
        Gson gson = new Gson();
        return gson.fromJson(reader, new TypeToken<List<Consumer>>(){}.getType());
    } catch (FileNotFoundException e) {
        System.out.println("File not found. Starting with empty consumer list.");
        return new ArrayList<>();
    } catch (Exception e) {
        System.out.println("Error loading consumers: " + e.getMessage());
        return new ArrayList<>();
    }
}


   public String getConsumerID() {
    return consumerID;
}

public void setConsumerID(String consumerID) {
    this.consumerID = consumerID;
}

public String getType() {
    return type;
}

public void setType(String type) {
    this.type = type;
}

public String getLocation() {
    return location;
}


}

