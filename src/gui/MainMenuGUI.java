package gui;

import javax.swing.*;
import java.awt.*;
import model.TransportUnit;
import model.PowerStation;
import model.EmergencyService;
import model.Consumer;
import model.SmartGrid;
/**
 * Simple Main Menu - Choose between Admin and User dashboards
 */
public class MainMenuGUI extends JFrame {
    
    public MainMenuGUI() {
        setTitle("Smart City Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        
        // Create main panel
        JPanel mainPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Smart City Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        
        // Buttons
        JButton adminButton = new JButton("Admin Dashboard");
        JButton userButton = new JButton("Public Dashboard");
        JButton exitButton = new JButton("Exit");
        
        // Button actions
        adminButton.addActionListener(e -> openAdminDashboard());
        userButton.addActionListener(e -> openUserDashboard());
        exitButton.addActionListener(e -> System.exit(0));
        
        // Add components
        mainPanel.add(titleLabel);
        mainPanel.add(adminButton);
        mainPanel.add(userButton);
        mainPanel.add(exitButton);
        
        add(mainPanel);
    }
    
    private void openAdminDashboard() {
        this.setVisible(false);
        new AdminDashboardGUI().setVisible(true);
    }
    
    private void openUserDashboard() {
        this.setVisible(false);
        new UserDashboardGUI().setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainMenuGUI().setVisible(true);
        });
    }
}
