package frames;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private String userRole;
    private String username;

    public DashboardFrame(String username, String role) {
        this.username = username;
        this.userRole = role;

        setTitle("Hospital Management System - Dashboard");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color primaryColor = new Color(26, 54, 93);
        Color sidebarColor = new Color(15, 23, 42);
        Color accentColor = new Color(20, 184, 166);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(sidebarColor);
        sidebar.setPreferredSize(new Dimension(245, 550));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel lblUserAvatar = new JLabel("👤 " + username.toUpperCase());
        lblUserAvatar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblUserAvatar.setForeground(accentColor);
        lblUserAvatar.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(lblUserAvatar);

        JLabel lblRoleToken = new JLabel("Role: " + userRole);
        lblRoleToken.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblRoleToken.setForeground(new Color(148, 163, 184));
        lblRoleToken.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(lblRoleToken);

        sidebar.add(Box.createRigidArea(new Dimension(0, 40)));

        JButton btnPatients = createNavButton("📋  Manage Patients", new Color(254, 240, 138));
        JButton btnDoctors = createNavButton("🧬  Manage Doctors", new Color(254, 240, 138));
        JButton btnAppointments = createNavButton("📅  Appointments", new Color(254, 240, 138));
        JButton btnReports = createNavButton("📊  System Reports", new Color(254, 240, 138));
        JButton btnLogout = createNavButton("🚪  Sign Out", new Color(254, 202, 202));

        sidebar.add(btnPatients);
        sidebar.add(Box.createRigidArea(new Dimension(0, 12)));
        sidebar.add(btnDoctors);
        sidebar.add(Box.createRigidArea(new Dimension(0, 12)));
        sidebar.add(btnAppointments);
        sidebar.add(Box.createRigidArea(new Dimension(0, 12)));
        sidebar.add(btnReports);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(btnLogout);

        mainPanel.add(sidebar, BorderLayout.WEST);

        JPanel canvasPanel = new JPanel(new BorderLayout());
        canvasPanel.setBackground(new Color(245, 247, 250));
        canvasPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JPanel banner = new JPanel(new BorderLayout());
        banner.setBackground(Color.WHITE);
        banner.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)));

        JLabel lblWelcome = new JLabel("Welcome to CareSync Management Portal");
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblWelcome.setForeground(primaryColor);
        banner.add(lblWelcome, BorderLayout.NORTH);

        canvasPanel.add(banner, BorderLayout.NORTH);
        mainPanel.add(canvasPanel, BorderLayout.CENTER);
        add(mainPanel);

        // অ্যাকশন লিংকিং ফিক্স করা হয়েছে
        btnPatients.addActionListener(e -> {
            new PatientFrame(this).setVisible(true);
            this.setVisible(false);
        });

        btnDoctors.addActionListener(e -> {
            if (userRole.equalsIgnoreCase("Admin")) {
                new DoctorFrame(this).setVisible(true);
                this.setVisible(false);
            } else { showAccessDenied(); }
        });

        btnAppointments.addActionListener(e -> {
            new AppointmentFrame(this).setVisible(true);
            this.setVisible(false);
        });

        btnReports.addActionListener(e -> {
            if (userRole.equalsIgnoreCase("Admin")) {
                new ReportsFrame(this).setVisible(true);
                this.setVisible(false);
            } else { showAccessDenied(); }
        });

        btnLogout.addActionListener(e -> {
            this.dispose();
            new LoginFrame().setVisible(true);
        });
    }

    private JButton createNavButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(215, 42));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.BLACK); // টেক্সট স্পষ্ট কালো করা হয়েছে
        btn.setContentAreaFilled(true);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createLineBorder(bg.darker(), 1));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }

    private void showAccessDenied() {
        JOptionPane.showMessageDialog(this, "Access Violation: Insufficient Permissions.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}