
package model;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;

//emergency service:
public class EmergencyService extends CityResource implements Alertable, Reportable {
    private String serviceType; // Police, Fire, etc.
    private int responseTime;
    private boolean onDuty;
    private static int totalResponseTime = 0;
    private static int serviceCount = 0;

    public EmergencyService(String resourceID, String location, String status, String serviceType, int responseTime, boolean onDuty) {
        super(resourceID, location, status);
        this.serviceType = serviceType;
        this.responseTime = responseTime;
        this.onDuty = onDuty;

        totalResponseTime += responseTime;
        serviceCount++;
    }
    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }
    public String getServiceType(){
         return serviceType;
    }
      // Adjust total response time
    public void setResponseTime(int newResponseTime) {
    totalResponseTime = totalResponseTime - this.responseTime + newResponseTime;
    this.responseTime = newResponseTime;
}

    public int getResponseTime() {
        return responseTime;
    }
    public void setOnDuty(boolean onDuty) {
        this.onDuty = onDuty;
    }
    public boolean isOnDuty() {
        return onDuty;
    }
    

    @Override
    public void sendEmergencyAlert() {
        System.out.println("Emergency Alert sent from " + serviceType + " at " + location);
    }

    @Override
    public String generateUsageReport() {
        return "EmergencyService Report - Type: " + serviceType + ", Response Time: " + responseTime + "s";
    }

    @Override
    public double calculateMaintenanceCost() {
        return responseTime * 5.0; // Example logic
    }

    @Override
    public String toString() {
        return super.toString() + ", Type: " + serviceType + ", Response Time: " + responseTime + ", On Duty: " + onDuty;
    }

    public static double getAverageResponseTime() {
    return serviceCount == 0 ? 0 : (double) totalResponseTime / serviceCount;
}


    public static int getTotalServiceCount() {
        return serviceCount;
    }


    public static void saveEmergencyServicesToFile(List<EmergencyService> services, String filename) {
    try (Writer writer = new FileWriter(filename)) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        gson.toJson(services, writer);
        System.out.println("Emergency services saved to " + filename);
    } catch (IOException e) {
        System.out.println("Error saving emergency services: " + e.getMessage());
    }
}

public static List<EmergencyService> loadEmergencyServicesFromFile(String filename) {
    try (Reader reader = new FileReader(filename)) {
        Gson gson = new Gson();
        return gson.fromJson(reader, new TypeToken<List<EmergencyService>>() {}.getType());
    } catch (FileNotFoundException e) {
        System.out.println("File not found. Starting with an empty emergency service list.");
        return new ArrayList<>();
    } catch (Exception e) {
        System.out.println("Error loading emergency services: " + e.getMessage());
        return new ArrayList<>();
    }
}


}