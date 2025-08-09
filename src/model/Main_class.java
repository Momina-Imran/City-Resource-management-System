package model;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;


public class Main_class{
    public static void main(String[] args) {
        List<TransportUnit> transportUnits = TransportUnit.loadTransportUnitsFromFile("transport_units.json");
    if (transportUnits == null) {
        transportUnits = new ArrayList<>();
    }

    // Create and add new transport units
    TransportUnit bus1 = new TransportUnit("T1", "Zone A", "On Time", "Bus", 10.0, 50);
    TransportUnit train1 = new TransportUnit("T2", "Zone B", "On Time", "Train", 20.0, 120);
    transportUnits.add(bus1);
    transportUnits.add(train1);
    TransportUnit Train2 = new TransportUnit("T4", "Zone c", "Delay", "Train", 27.0, 130);
    
transportUnits.add(Train2);
        TransportScheduler scheduler = new TransportScheduler(transportUnits);
        Thread schedulerThread = new Thread(scheduler);
        schedulerThread.start();

        // Let it run for 15 seconds then stop
        try {
            Thread.sleep(15000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        scheduler.stop();
        System.out.println("Traffic simulation ended.");

        TransportUnit.saveTransportUnitsToFile(transportUnits, "transport_units.json");
        // --- Create Resource Hub and add transport units ---
        ResourceHub hub1 = new ResourceHub("Central Hub");
        hub1.addTransportUnit(bus1);
        hub1.addTransportUnit(train1);
        hub1.addTransportUnit(Train2);


        // --- Create Emergency Service ---
        List<EmergencyService> services = EmergencyService.loadEmergencyServicesFromFile("emergency_services.json");
        if (services == null) {
            services = new ArrayList<>();
        }
        EmergencyService fireService = new EmergencyService("E001", "Zone 1", "Ready", "Fire", 5, true);
        services.add(fireService);
        EmergencyService.saveEmergencyServicesToFile(services, "emergency_services.json");



        // --- Create Power Station ---
     List<PowerStation> stations = PowerStation.loadPowerStationsFromFile("power_stations.json");
    if (stations == null) {
        stations = new ArrayList<>();
    }

    // Create new power stations
     PowerStation ps1 = new PowerStation("P001", "Grid A", "Online", 1000, true, 2.5);
    PowerStation ps2 = new PowerStation("PS2", "Zone B", "Online", 1500, false, 3.0);
    stations.add(ps1);
    stations.add(ps2);

    // Save updated list
    PowerStation.savePowerStationsToFile(stations, "power_stations.json");

        // --- Create Consumers and SmartGrid ---
       // Load previously saved consumers
List<Consumer> consumers = Consumer.loadConsumersFromFile("consumers.json");
if (consumers == null || consumers.isEmpty()) {
    consumers = new ArrayList<>();
    System.out.println("No existing consumer data found. Starting fresh.");
}

// Add new consumers
Consumer c1 = new Consumer("C001", "Household", "Sector 9",3.3);
Consumer c2 = new Consumer("C002", "Industry", "Sector 5",4.4);
consumers.add(c1);
consumers.add(c2);

// Save updated list
Consumer.saveConsumersToFile(consumers, "consumers.json");


        // --- Create CityZone and add everything ---
        CityZone zoneA = new CityZone("North Zone");
        zoneA.addHub(hub1);
        zoneA.addEmergencyService(fireService);
        zoneA.addPowerStation(ps1);

        // --- Use CityRepository to manage mixed resources ---
        CityRepository<CityResource> cityRepo = new CityRepository<>();
        cityRepo.add(bus1);
        cityRepo.add(train1);
        cityRepo.add(ps1);
        cityRepo.add(fireService);
       // System.out.println(hub2.getTransportUnits());

       // Try to load previously saved grid
SmartGrid grid = SmartGrid.loadFromFile("smartgrid.json");

// If loading fails, start a new grid
if (grid == null) {
    grid = new SmartGrid();
    System.out.println("No previous grid found. Created a new SmartGrid.");
} else {
    System.out.println("Previous SmartGrid loaded successfully.");
}


// Add them to grid (optional: check if already exists in loaded grid)
  grid.addPowerStation(ps1);
  grid.addConsumer(c1);
  grid.addConsumer(c2);
  grid.connectConsumerToStation(c1, ps1);
  grid.connectConsumerToStation(c2, ps1);
  grid.recordConsumption(c1, 150);
  grid.recordConsumption(c2, 600);

// Print city zone report
   System.out.println("=== CITY ZONE REPORT ===");
   System.out.println(zoneA.getZoneReport());

// Save current state to file
   grid.saveToFile("smartgrid.json");

//  Show loaded grid summary
   System.out.println("=== GRID REPORT FROM FILE ===");
   System.out.println("Total City Energy Consumed: " + grid.getTotalConsumption() + " units");
   grid.printAllConsumerReports();
   grid.alertIfOutage();




   //to load ----city zone---- from file
   // Save city zone to file
zoneA.saveToFile("cityzone.json");


// Load city zone from file
CityZone loadedZone = CityZone.loadFromFile("cityzone.json");
if (loadedZone != null) {
    System.out.println("=== LOADED ZONE REPORT ===");
    System.out.println(loadedZone.getZoneReport());
}



        System.out.println("=== CITY REPOSITORY CONTENT ===");
        for (CityResource res : cityRepo.getAll()) {
            System.out.println(res);
        }   
        System.out.println("=== CITY METRICS ===");
        System.out.println("City-wide Energy Consumed (Tracked): " + SmartGrid.getTotalEnergyConsumed());
        System.out.println("Average Emergency Response Time: " + EmergencyService.getAverageResponseTime() + " seconds");
        System.out.println("Total Services counts are: "+ EmergencyService.getTotalServiceCount());

        
for (CityResource resource : cityRepo.getAll()) {
    System.out.println(resource.toString());
}

        
    }
}
