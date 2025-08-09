package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.ArrayList;

// Import your existing model classes (adjust package if needed)
import model.TransportUnit;
import model.PowerStation;
import model.EmergencyService;
import model.Consumer;
import model.SmartGrid;
/**
 * User Dashboard GUI - Read-only Public View
 * Integrates with existing city_resource.java classes for public access
 */
public class UserDashboardGUI extends JFrame {
    // Main components
    private JTabbedPane tabbedPane;
    private JPanel mapPanel;
    private JMenuBar menuBar;
    
    // Data collections (read-only access) using your existing model classes
    private List<TransportUnit> transportUnits;
    private List<PowerStation> powerStations;
    private List<EmergencyService> emergencyServices;
    private List<Consumer> consumers;
    private SmartGrid smartGrid;
    
    // Table models for display (read-only)
    private DefaultTableModel transportTableModel;
    private DefaultTableModel powerStationTableModel;
    private DefaultTableModel emergencyTableModel;
    private DefaultTableModel consumerTableModel;
    
    // Map visualization components
    private final int MAP_WIDTH = 800;
    private final int MAP_HEIGHT = 600;
    
    public UserDashboardGUI() {
        setTitle("Public Dashboard - Smart City Information");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
        
        loadData();
        initComponents();
    }
    
    private void loadData() {
        // Load all data from files (read-only)
        transportUnits = TransportUnit.loadTransportUnitsFromFile("transport_units.json");
        if (transportUnits == null) transportUnits = new ArrayList<>();
        
        powerStations = PowerStation.loadPowerStationsFromFile("power_stations.json");
        if (powerStations == null) powerStations = new ArrayList<>();
        
        emergencyServices = EmergencyService.loadEmergencyServicesFromFile("emergency_services.json");
        if (emergencyServices == null) emergencyServices = new ArrayList<>();
        
        consumers = Consumer.loadConsumersFromFile("consumers.json");
        if (consumers == null) consumers = new ArrayList<>();
        
        smartGrid = SmartGrid.loadFromFile("smartgrid.json");
        if (smartGrid == null) smartGrid = new SmartGrid();
    }
    
    private void initComponents() {
        tabbedPane = new JTabbedPane();
        
        // Add tabs (read-only)
        tabbedPane.addTab("Transport Status", createTransportPanel());
        tabbedPane.addTab("Power Grid", createPowerPanel());
        tabbedPane.addTab("Emergency Services", createEmergencyPanel());
        tabbedPane.addTab("City Statistics", createStatsPanel());
        
        // Menu bar
        menuBar = new JMenuBar();
        JMenu viewMenu = new JMenu("View");
        JMenuItem refreshItem = new JMenuItem("Refresh All");
        JMenuItem backItem = new JMenuItem("Back to Main Menu");
        
        refreshItem.addActionListener(e -> refreshAll());
        backItem.addActionListener(e -> backToMain());
        
        viewMenu.add(refreshItem);
        viewMenu.add(backItem);
        menuBar.add(viewMenu);
        
        setJMenuBar(menuBar);
        add(tabbedPane);
    }
    
    private JPanel createTransportPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Read-only table
        String[] columns = {"ID", "Location", "Status", "Type"};
        transportTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(transportTableModel);
        
        // Load data
        for (TransportUnit unit : transportUnits) {
            transportTableModel.addRow(new Object[]{
                extractID(unit.toString()),
                unit.getLocation(),
                unit.getStatus(),
                extractType(unit.toString())
            });
        }
        
        // Status panel
        JPanel statusPanel = new JPanel(new GridLayout(1, 4, 10, 5));
        statusPanel.setBorder(BorderFactory.createTitledBorder("Transport Overview"));
        
        long onTime = transportUnits.stream().filter(t -> "On Time".equals(t.getStatus())).count();
        statusPanel.add(new JLabel("Total Units: " + transportUnits.size()));
        statusPanel.add(new JLabel("On Time: " + onTime));
        statusPanel.add(new JLabel("Delayed: " + (transportUnits.size() - onTime)));
        statusPanel.add(new JLabel("Status: " + (onTime > transportUnits.size()/2 ? "Good" : "Attention Needed")));
        
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(statusPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createPowerPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Read-only table
        String[] columns = {"ID", "Location", "Status", "Output (MW)", "Outage"};
        powerStationTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(powerStationTableModel);
        
        // Load data
        for (PowerStation station : powerStations) {
            powerStationTableModel.addRow(new Object[]{
                extractID(station.toString()),
                station.getLocation(),
                station.getStatus(),
                String.format("%.1f", station.getEnergyOutput()),
                station.gethasOutage() ? "Yes" : "No"
            });
        }
        
        // Status panel
        JPanel statusPanel = new JPanel(new GridLayout(1, 3, 10, 5));
        statusPanel.setBorder(BorderFactory.createTitledBorder("Power Grid Overview"));
        
        long online = powerStations.stream().filter(ps -> !ps.gethasOutage()).count();
        double totalOutput = powerStations.stream().mapToDouble(PowerStation::getEnergyOutput).sum();
        
        statusPanel.add(new JLabel("Total Stations: " + powerStations.size()));
        statusPanel.add(new JLabel("Online: " + online));
        statusPanel.add(new JLabel("Total Output: " + String.format("%.1f MW", totalOutput)));
        
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(statusPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createEmergencyPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Read-only table
        String[] columns = {"Service Type", "Location", "Status", "Response Time", "Available"};
        emergencyTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(emergencyTableModel);
        
        // Load data
        for (EmergencyService service : emergencyServices) {
            emergencyTableModel.addRow(new Object[]{
                service.getServiceType(),
                service.getLocation(),
                service.getStatus(),
                service.getResponseTime() + " sec",
                service.isOnDuty() ? "Yes" : "No"
            });
        }
        
        // Status panel
        JPanel statusPanel = new JPanel(new GridLayout(1, 3, 10, 5));
        statusPanel.setBorder(BorderFactory.createTitledBorder("Emergency Services Overview"));
        
        long available = emergencyServices.stream().filter(EmergencyService::isOnDuty).count();
        
        statusPanel.add(new JLabel("Total Services: " + emergencyServices.size()));
        statusPanel.add(new JLabel("Available: " + available));
        statusPanel.add(new JLabel("Avg Response: " + String.format("%.1f sec", EmergencyService.getAverageResponseTime())));
        
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(statusPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JTextArea statsArea = new JTextArea();
        statsArea.setEditable(false);
        statsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        generateStats(statsArea);
        
        JButton refreshButton = new JButton("Refresh Statistics");
        refreshButton.addActionListener(e -> generateStats(statsArea));
        
        panel.add(new JScrollPane(statsArea), BorderLayout.CENTER);
        panel.add(refreshButton, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void generateStats(JTextArea area) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== CITY STATISTICS ===\n\n");
        sb.append("Resource Counts:\n");
        sb.append("- Transport Units: ").append(transportUnits.size()).append("\n");
        sb.append("- Power Stations: ").append(powerStations.size()).append("\n");
        sb.append("- Emergency Services: ").append(emergencyServices.size()).append("\n");
        sb.append("- Energy Consumers: ").append(consumers.size()).append("\n\n");
        
        sb.append("System Performance:\n");
        long onTimeTransport = transportUnits.stream().filter(t -> "On Time".equals(t.getStatus())).count();
        sb.append("- Transport On-Time Rate: ").append(String.format("%.1f%%", (double)onTimeTransport / Math.max(1, transportUnits.size()) * 100)).append("\n");
        sb.append("- Average Emergency Response: ").append(String.format("%.1f seconds", EmergencyService.getAverageResponseTime())).append("\n");
        
        double totalOutput = powerStations.stream().mapToDouble(PowerStation::getEnergyOutput).sum();
        double totalConsumption = consumers.stream().mapToDouble(Consumer::getEnergyConsumed).sum();
        sb.append("- Total Power Output: ").append(String.format("%.1f MW", totalOutput)).append("\n");
        sb.append("- Total Energy Consumed: ").append(String.format("%.1f units", totalConsumption)).append("\n\n");
        
        sb.append("Last Updated: ").append(new java.util.Date()).append("\n");
        
        area.setText(sb.toString());
    }
    
    // Helper methods
    private String extractID(String toString) {
        if (toString.contains("ID: ")) {
            return toString.split("ID: ")[1].split(",")[0].trim();
        }
        return "Unknown";
    }
    
    private String extractType(String toString) {
        if (toString.contains("Type: ")) {
            return toString.split("Type: ")[1].split(",")[0].trim();
        }
        return "Unknown";
    }
    
    private void refreshAll() {
        loadData();
        // Refresh all tabs
        tabbedPane.removeAll();
        tabbedPane.addTab("Transport Status", createTransportPanel());
        tabbedPane.addTab("Power Grid", createPowerPanel());
        tabbedPane.addTab("Emergency Services", createEmergencyPanel());
        tabbedPane.addTab("City Statistics", createStatsPanel());
        JOptionPane.showMessageDialog(this, "All data refreshed!");
    }
    
    private void backToMain() {
        this.setVisible(false);
        new MainMenuGUI().setVisible(true);
    }
}
