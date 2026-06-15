package frames;

import repository.DatabaseConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ReportsFrame extends JFrame {
    public ReportsFrame(JFrame parent) {
        setTitle("System Reports");
        setSize(450, 320);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel lblPatients = new JLabel("Total Registered Patients: Loading...");
        JLabel lblDoctors = new JLabel("Active Doctors: Loading...");
        JLabel lblApps = new JLabel("Total Appointments: Loading...");
        
        lblPatients.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblDoctors.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblApps.setFont(new Font("Segoe UI", Font.BOLD, 14));

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM patient");
            if(rs.next()) lblPatients.setText("📋 Total Registered Patients: " + rs.getInt(1));
            rs = stmt.executeQuery("SELECT COUNT(*) FROM doctor");
            if(rs.next()) lblDoctors.setText("🩺 Active Appointed Doctors: " + rs.getInt(1));
            rs = stmt.executeQuery("SELECT COUNT(*) FROM appointment");
            if(rs.next()) lblApps.setText("📅 Total System Appointments: " + rs.getInt(1));
        } catch (SQLException e) { e.printStackTrace(); }

        JButton btnClose = new JButton("Close Report");
        btnClose.setBackground(new Color(254, 202, 202)); btnClose.setForeground(Color.BLACK);
        btnClose.addActionListener(e -> { this.dispose(); parent.setVisible(true); });

        panel.add(lblPatients); panel.add(lblDoctors); panel.add(lblApps); panel.add(btnClose);
        add(panel);
    }
}