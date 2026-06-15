package frames;

import entity.Appointment;
import repository.AppointmentDAOImpl;
import repository.DatabaseConnection;
import interfaces.AppointmentDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class AppointmentFrame extends JFrame {
    private AppointmentDAO appDAO = new AppointmentDAOImpl();
    private JComboBox<String> cbPatients, cbDoctors;
    private JTextField txtDate, txtTime, txtNotes;
    private JTable table;
    private DefaultTableModel tableModel;
    private JFrame parentDashboard;

    public AppointmentFrame(JFrame parent) {
        this.parentDashboard = parent;
        setTitle("Schedule Appointment");
        setSize(950, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel entryPanel = new JPanel(new GridBagLayout());
        entryPanel.setPreferredSize(new Dimension(350, 550));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.insets = new Insets(8,8,8,8);

        cbPatients = new JComboBox<>();
        cbDoctors = new JComboBox<>();
        loadComboBoxData();

        gbc.gridx=0; gbc.gridy=0; entryPanel.add(new JLabel("Select Patient:"), gbc);
        gbc.gridx=1; entryPanel.add(cbPatients, gbc);

        gbc.gridx=0; gbc.gridy=1; entryPanel.add(new JLabel("Select Doctor:"), gbc);
        gbc.gridx=1; entryPanel.add(cbDoctors, gbc);

        gbc.gridx=0; gbc.gridy=2; entryPanel.add(new JLabel("Date (YYYY-MM-DD):"), gbc);
        gbc.gridx=1; txtDate = new JTextField("2026-06-15"); entryPanel.add(txtDate, gbc);

        gbc.gridx=0; gbc.gridy=3; entryPanel.add(new JLabel("Time (HH:MM:SS):"), gbc);
        gbc.gridx=1; txtTime = new JTextField("10:00:00"); entryPanel.add(txtTime, gbc);

        gbc.gridx=0; gbc.gridy=4; entryPanel.add(new JLabel("Notes:"), gbc);
        gbc.gridx=1; txtNotes = new JTextField(); entryPanel.add(txtNotes, gbc);

        JButton btnBook = new JButton("Book Appointment");
        btnBook.setBackground(new Color(187, 247, 208)); btnBook.setForeground(Color.BLACK);
        JButton btnBack = new JButton("↩ Back to Dashboard");
        btnBack.setBackground(new Color(241, 245, 249)); btnBack.setForeground(Color.BLACK);

        gbc.gridx=0; gbc.gridy=5; gbc.gridwidth=2; entryPanel.add(btnBook, gbc);
        gbc.gridy=6; entryPanel.add(btnBack, gbc);
        mainPanel.add(entryPanel, BorderLayout.WEST);

        tableModel = new DefaultTableModel(new String[]{"App ID", "Patient ID", "Doctor ID", "Date", "Time", "Status", "Notes"}, 0);
        table = new JTable(tableModel);
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        add(mainPanel);

        btnBook.addActionListener(e -> {
            try {
                int pId = Integer.parseInt(cbPatients.getSelectedItem().toString().split("-")[0].trim());
                int dId = Integer.parseInt(cbDoctors.getSelectedItem().toString().split("-")[0].trim());
                Appointment app = new Appointment(0, pId, dId, txtDate.getText(), txtTime.getText(), "Scheduled", txtNotes.getText());
                if(appDAO.scheduleAppointment(app)) {
                    JOptionPane.showMessageDialog(this, "Appointment Booked!"); refreshTable();
                }
            } catch(Exception ex) { JOptionPane.showMessageDialog(this, "Error Booking."); }
        });

        btnBack.addActionListener(e -> { this.dispose(); parentDashboard.setVisible(true); });
        refreshTable();
    }

    private void loadComboBoxData() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT patientId, name FROM patient");
            while(rs.next()) cbPatients.addItem(rs.getInt("patientId") + " - " + rs.getString("name"));
            rs = stmt.executeQuery("SELECT doctorId, name FROM doctor");
            while(rs.next()) cbDoctors.addItem(rs.getInt("doctorId") + " - " + rs.getString("name"));
        } catch(SQLException e) { e.printStackTrace(); }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for(Appointment a : appDAO.getAllAppointments()) {
            tableModel.addRow(new Object[]{a.getAppId(), a.getPatientId(), a.getDoctorId(), a.getDate(), a.getTime(), a.getStatus(), a.getNotes()});
        }
    }
}