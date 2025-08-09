package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import model.TransportUnit;
import model.PowerStation;
import model.EmergencyService;
import model.Consumer;
import model.SmartGrid;

/**
 * Simple Admin Dashboard - Full access to manage city resources
 */
public class AdminDashboardGUI extends JFrame {
    private JTabbedPane tabbedPane;
    private List<TransportUnit> transportUnits;
    private List<PowerStation> powerStations;
    private List<EmergencyService> emergencyServices;
    private List<Consumer> consumers;
    
    public AdminDashboardGUI() {
        setTitle("Admin Dashboard - Smart City Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        loadData();
        initComponents();
    }
    
    private void loadData() {
        // Load all data from files
        transportUnits = TransportUnit.loadTransportUnitsFromFile("transport_units.json");
        if (transportUnits == null) transportUnits = new ArrayList<>();
        
        powerStations = PowerStation.loadPowerStationsFromFile("power_stations.json");
        if (powerStations == null) powerStations = new ArrayList<>();
        
        emergencyServices = EmergencyService.loadEmergencyServicesFromFile("emergency_services.json");
        if (emergencyServices == null) emergencyServices = new ArrayList<>();
        
        consumers = Consumer.loadConsumersFromFile("consumers.json");
        if (consumers == null) consumers = new ArrayList<>();
    }
    
    private void initComponents() {
        tabbedPane = new JTabbedPane();
        
        // Add tabs
        tabbedPane.addTab("Transport", createTransportPanel());
        tabbedPane.addTab("Power Stations", createPowerPanel());
        tabbedPane.addTab("Emergency", createEmergencyPanel());
        tabbedPane.addTab("Consumers", createConsumerPanel());
        tabbedPane.addTab("Reports", createReportsPanel());
        
        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem backItem = new JMenuItem("Back to Main Menu");
        JMenuItem exitItem = new JMenuItem("Exit");
        
        backItem.addActionListener(e -> backToMain());
        exitItem.addActionListener(e -> System.exit(0));
        
        fileMenu.add(backItem);
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        
        setJMenuBar(menuBar);
        add(tabbedPane);
    }
    
    private JPanel createTransportPanel() {
    JPanel panel = new JPanel(new BorderLayout());
    
    // Table
    String[] columns = {"ID", "Location", "Status", "Type", "Fuel", "Passengers"};
    DefaultTableModel model = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;  // Make table non-editable
        }
    };
    JTable table = new JTable(model);
    
    // Load data
    refreshTransport(model);
    
    // Buttons
    JPanel buttonPanel = new JPanel(new FlowLayout());
    JButton addButton = new JButton("Add Transport");
    JButton deleteButton = new JButton("Delete Selected");
    JButton refreshButton = new JButton("Refresh");
    JButton saveButton = new JButton("Save");
    
    addButton.addActionListener(e -> addTransport(model));
    deleteButton.addActionListener(e -> deleteSelectedTransport(table, model));
    refreshButton.addActionListener(e -> refreshTransport(model));
    saveButton.addActionListener(e -> saveTransport());
    
    buttonPanel.add(addButton);
    buttonPanel.add(deleteButton);
    buttonPanel.add(refreshButton);
    buttonPanel.add(saveButton);
    
    panel.add(new JScrollPane(table), BorderLayout.CENTER);
    panel.add(buttonPanel, BorderLayout.SOUTH);
    
    return panel;
}
    private JPanel createPowerPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Table
        String[] columns = {"ID", "Location", "Status", "Output", "Outage", "Rate"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        
        // Load data
        for (PowerStation station : powerStations) {
            model.addRow(new Object[]{
                extractID(station.toString()),
                station.getLocation(),
                station.getStatus(),
                station.getEnergyOutput(),
                station.gethasOutage() ? "Yes" : "No",
                station.getEnergyRatePerUnit()
            });
        }
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Station");
        JButton refreshButton = new JButton("Refresh");
        JButton saveButton = new JButton("Save");
        JButton deleteButton = new JButton("Delete Selected");
    deleteButton.addActionListener(e -> deleteSelectedPowerStation(table, model));
    buttonPanel.add(deleteButton);
        addButton.addActionListener(e -> addPowerStation(model));
        refreshButton.addActionListener(e -> refreshPower(model));
        saveButton.addActionListener(e -> savePower());
        
        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(saveButton);
        
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createEmergencyPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Table
        String[] columns = {"ID", "Type", "Location", "Status", "Response Time", "On Duty"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        
        // Load data
        for (EmergencyService service : emergencyServices) {
            model.addRow(new Object[]{
                extractID(service.toString()),
                service.getServiceType(),
                service.getLocation(),
                service.getStatus(),
                service.getResponseTime(),
                service.isOnDuty() ? "Yes" : "No"
            });
        }
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Service");
        JButton refreshButton = new JButton("Refresh");
        JButton saveButton = new JButton("Save");
        JButton deleteButton = new JButton("Delete Selected");
    deleteButton.addActionListener(e -> deleteSelectedPowerStation(table, model));
    buttonPanel.add(deleteButton);
        addButton.addActionListener(e -> addEmergencyService(model));
        refreshButton.addActionListener(e -> refreshEmergency(model));
        saveButton.addActionListener(e -> saveEmergency());
        
        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(saveButton);
        
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createConsumerPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Table
        String[] columns = {"ID", "Type", "Location", "Energy Consumed"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        
        // Load data
        for (Consumer consumer : consumers) {
            model.addRow(new Object[]{
                consumer.getConsumerID(),
                consumer.getType(),
                consumer.getLocation(),
                consumer.getEnergyConsumed()
            });
        }
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Consumer");
        JButton refreshButton = new JButton("Refresh");
        JButton saveButton = new JButton("Save");
        JButton deleteButton = new JButton("Delete Selected");
    deleteButton.addActionListener(e -> deleteSelectedPowerStation(table, model));
    buttonPanel.add(deleteButton);
        addButton.addActionListener(e -> addConsumer(model));
        refreshButton.addActionListener(e -> refreshConsumer(model));
        saveButton.addActionListener(e -> saveConsumer());
        
        buttonPanel.add(addButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(saveButton);
        
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JTextArea reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton systemReport = new JButton("System Status");
        JButton energyReport = new JButton("Energy Report");
        JButton clearButton = new JButton("Clear");
        
        systemReport.addActionListener(e -> generateSystemReport(reportArea));
        energyReport.addActionListener(e -> generateEnergyReport(reportArea));
        clearButton.addActionListener(e -> reportArea.setText(""));
        
        buttonPanel.add(systemReport);
        buttonPanel.add(energyReport);
        buttonPanel.add(clearButton);
        
        panel.add(new JScrollPane(reportArea), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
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
    
    private String extractPassengers(String toString) {
        if (toString.contains("Passengers: ")) {
            return toString.split("Passengers: ")[1].trim();
        }
        return "0";
    }
    
    // Action methods
    private void addTransport(DefaultTableModel model) {
    String id = JOptionPane.showInputDialog("Enter Transport ID:");
    String location = JOptionPane.showInputDialog("Enter Location:");
    String type = JOptionPane.showInputDialog("Enter Type (Bus/Train):");
    String status = JOptionPane.showInputDialog("Enter Status (e.g., On Time, Delayed):");
    String fuelStr = JOptionPane.showInputDialog("Enter Fuel (e.g., 20.5):");
    String passengersStr = JOptionPane.showInputDialog("Enter Passenger Count:");

    if (id != null && location != null && type != null && status != null && fuelStr != null && passengersStr != null) {
        try {
            double fuel = Double.parseDouble(fuelStr);
            int passengers = Integer.parseInt(passengersStr);

            TransportUnit unit = new TransportUnit(id, location, status, type, fuel, passengers);
            transportUnits.add(unit);
            model.addRow(new Object[]{id, location, status, type, fuel, passengers});
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number entered for fuel or passengers.");
        }
    }
}
    
  private void addPowerStation(DefaultTableModel model) {
    String id = JOptionPane.showInputDialog("Enter Station ID:");
    String location = JOptionPane.showInputDialog("Enter Location:");
    String status = JOptionPane.showInputDialog("Enter Status (Online/Offline):");
    String outputStr = JOptionPane.showInputDialog("Enter Energy Output (MW):");
    String outageStr = JOptionPane.showInputDialog("Outage? (true/false):");
    String rateStr = JOptionPane.showInputDialog("Enter Rate (e.g., 2.5):");

    if (id != null && location != null && status != null && outputStr != null && outageStr != null && rateStr != null) {
        try {
            double output = Double.parseDouble(outputStr);
            boolean outage = Boolean.parseBoolean(outageStr);
            double rate = Double.parseDouble(rateStr);

            PowerStation station = new PowerStation(id, location, status, output, outage, rate);
            powerStations.add(station);
            model.addRow(new Object[]{id, location, status, output, outage ? "Yes" : "No", rate});
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format");
        }
    }
}
    
    private void addEmergencyService(DefaultTableModel model) {
    String id = JOptionPane.showInputDialog("Enter Service ID:");
    String location = JOptionPane.showInputDialog("Enter Location:");
    String status = JOptionPane.showInputDialog("Enter Status (e.g., Active, Offline):");
    String type = JOptionPane.showInputDialog("Enter Service Type (Police/Fire/etc.):");
    String responseTimeStr = JOptionPane.showInputDialog("Enter Response Time (in seconds):");
    int responseTime = 0;
    boolean onDuty = false;

    if (id != null && location != null && status != null && type != null && responseTimeStr != null) {
        try {
            responseTime = Integer.parseInt(responseTimeStr);
            int onDutyOption = JOptionPane.showConfirmDialog(null, "Is the service currently On Duty?", "On Duty?", JOptionPane.YES_NO_OPTION);
            onDuty = (onDutyOption == JOptionPane.YES_OPTION);

            EmergencyService service = new EmergencyService(id, location, status, type, responseTime, onDuty);
            emergencyServices.add(service);
            model.addRow(new Object[]{id, location, status, type, responseTime, onDuty ? "Yes" : "No"});
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input for response time.");
        }
    }
}
    
    private void addConsumer(DefaultTableModel model) {
    String id = JOptionPane.showInputDialog("Enter Consumer ID:");
    String type = JOptionPane.showInputDialog("Enter Type (Household/Industry):");
    String location = JOptionPane.showInputDialog("Enter Location:");
    String energyStr = JOptionPane.showInputDialog("Enter Energy Consumed (e.g., 150.5):");

    if (id != null && type != null && location != null && energyStr != null) {
        try {
            double energy = Double.parseDouble(energyStr);
            Consumer consumer = new Consumer(id, type, location, energy);
            consumers.add(consumer);
            model.addRow(new Object[]{id, type, location, energy});
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number for energy consumed.");
        }
    }
}
    
    private void refreshTransport(DefaultTableModel model) {
        loadData();
        model.setRowCount(0);
        for (TransportUnit unit : transportUnits) {
            model.addRow(new Object[]{
                extractID(unit.toString()), unit.getLocation(), unit.getStatus(),
                extractType(unit.toString()), unit.getFuelConsumed(), extractPassengers(unit.toString())
            });
        }
    }
    
    private void refreshPower(DefaultTableModel model) {
        loadData();
        model.setRowCount(0);
        for (PowerStation station : powerStations) {
            model.addRow(new Object[]{
                extractID(station.toString()), station.getLocation(), station.getStatus(),
                station.getEnergyOutput(), station.gethasOutage() ? "Yes" : "No", station.getEnergyRatePerUnit()
            });
        }
    }
    
    private void refreshEmergency(DefaultTableModel model) {
        loadData();
        model.setRowCount(0);
        for (EmergencyService service : emergencyServices) {
            model.addRow(new Object[]{
                extractID(service.toString()), service.getServiceType(), service.getLocation(),
                service.getStatus(), service.getResponseTime(), service.isOnDuty() ? "Yes" : "No"
            });
        }
    }
    
    private void refreshConsumer(DefaultTableModel model) {
        loadData();
        model.setRowCount(0);
        for (Consumer consumer : consumers) {
            model.addRow(new Object[]{
                consumer.getConsumerID(), consumer.getType(), consumer.getLocation(), consumer.getEnergyConsumed()
            });
        }
    }
    
    private void saveTransport() {
        TransportUnit.saveTransportUnitsToFile(transportUnits, "transport_units.json");
        JOptionPane.showMessageDialog(this, "Transport units saved!");
    }
    
    private void savePower() {
        PowerStation.savePowerStationsToFile(powerStations, "power_stations.json");
        JOptionPane.showMessageDialog(this, "Power stations saved!");
    }
    
    private void saveEmergency() {
        EmergencyService.saveEmergencyServicesToFile(emergencyServices, "emergency_services.json");
        JOptionPane.showMessageDialog(this, "Emergency services saved!");
    }
    
    private void saveConsumer() {
        Consumer.saveConsumersToFile(consumers, "consumers.json");
        JOptionPane.showMessageDialog(this, "Consumers saved!");
    }
    
    private void generateSystemReport(JTextArea area) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== SYSTEM STATUS REPORT ===\n\n");
        sb.append("Transport Units: ").append(transportUnits.size()).append("\n");
        sb.append("Power Stations: ").append(powerStations.size()).append("\n");
        sb.append("Emergency Services: ").append(emergencyServices.size()).append("\n");
        sb.append("Consumers: ").append(consumers.size()).append("\n\n");
        sb.append("Average Emergency Response: ").append(String.format("%.1f", EmergencyService.getAverageResponseTime())).append(" seconds\n");
        area.setText(sb.toString());
    }
    
    private void generateEnergyReport(JTextArea area) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ENERGY REPORT ===\n\n");
        double totalOutput = powerStations.stream().mapToDouble(PowerStation::getEnergyOutput).sum();
        double totalConsumption = consumers.stream().mapToDouble(Consumer::getEnergyConsumed).sum();
        sb.append("Total Power Output: ").append(String.format("%.2f", totalOutput)).append(" MW\n");
        sb.append("Total Energy Consumed: ").append(String.format("%.2f", totalConsumption)).append(" units\n");
        area.setText(sb.toString());
    }
    
    private void backToMain() {
        this.setVisible(false);
        new MainMenuGUI().setVisible(true);
    }
    private void deleteSelectedTransport(JTable table, DefaultTableModel model) {
    int selectedRow = table.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a transport unit to delete");
        return;
    }
    
    String id = (String) model.getValueAt(selectedRow, 0);
    transportUnits.removeIf(unit -> extractID(unit.toString()).equals(id));
    model.removeRow(selectedRow);
    JOptionPane.showMessageDialog(this, "Transport unit deleted");
}

private void deleteSelectedPowerStation(JTable table, DefaultTableModel model) {
    int selectedRow = table.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a power station to delete");
        return;
    }
    
    String id = (String) model.getValueAt(selectedRow, 0);
    powerStations.removeIf(station -> extractID(station.toString()).equals(id));
    model.removeRow(selectedRow);
    JOptionPane.showMessageDialog(this, "Power station deleted");
}

private void deleteSelectedEmergencyService(JTable table, DefaultTableModel model) {
    int selectedRow = table.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select an emergency service to delete");
        return;
    }
    
    String id = (String) model.getValueAt(selectedRow, 0);
    emergencyServices.removeIf(service -> extractID(service.toString()).equals(id));
    model.removeRow(selectedRow);
    JOptionPane.showMessageDialog(this, "Emergency service deleted");
}

private void deleteSelectedConsumer(JTable table, DefaultTableModel model) {
    int selectedRow = table.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a consumer to delete");
        return;
    }
    
    String id = (String) model.getValueAt(selectedRow, 0);
    consumers.removeIf(consumer -> consumer.getConsumerID().equals(id));
    model.removeRow(selectedRow);
    JOptionPane.showMessageDialog(this, "Consumer deleted");
}
}
