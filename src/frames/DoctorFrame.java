package frames;

import entity.Doctor;
import repository.DoctorDAOImpl;
import interfaces.DoctorDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DoctorFrame extends JFrame {
    private DoctorDAO doctorDAO = new DoctorDAOImpl();
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtName, txtSpec, txtPhone, txtEmail, txtId;
    private JFrame parentDashboard;

    public DoctorFrame(JFrame parent) {
        this.parentDashboard = parent;
        setTitle("Manage Doctors");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel entryPanel = new JPanel(new GridBagLayout());
        entryPanel.setPreferredSize(new Dimension(340, 600));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.insets = new Insets(8, 8, 8, 8);

        gbc.gridx = 0; gbc.gridy = 0; entryPanel.add(new JLabel("Doctor ID:"), gbc);
        gbc.gridx = 1; txtId = new JTextField(); txtId.setEditable(false); entryPanel.add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; entryPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1; txtName = new JTextField(); entryPanel.add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 2; entryPanel.add(new JLabel("Specialization:"), gbc);
        gbc.gridx = 1; txtSpec = new JTextField(); entryPanel.add(txtSpec, gbc);

        gbc.gridx = 0; gbc.gridy = 3; entryPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1; txtPhone = new JTextField(); entryPanel.add(txtPhone, gbc);

        gbc.gridx = 0; gbc.gridy = 4; entryPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; txtEmail = new JTextField(); entryPanel.add(txtEmail, gbc);

        JPanel actionsGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        JButton btnAdd = createFormButton("ADD NEW", new Color(187, 247, 208));
        JButton btnUpdate = createFormButton("UPDATE", new Color(191, 219, 254));
        JButton btnDelete = createFormButton("DELETE", new Color(254, 202, 202));
        JButton btnBack = createFormButton("↩ BACK", new Color(241, 245, 249));

        actionsGrid.add(btnAdd); actionsGrid.add(btnUpdate);
        actionsGrid.add(btnDelete); actionsGrid.add(btnBack);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; entryPanel.add(actionsGrid, gbc);
        mainPanel.add(entryPanel, BorderLayout.WEST);

        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Specialization", "Phone", "Email"}, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        add(mainPanel);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if(row >= 0) {
                txtId.setText(tableModel.getValueAt(row,0).toString());
                txtName.setText(tableModel.getValueAt(row,1).toString());
                txtSpec.setText(tableModel.getValueAt(row,2).toString());
                txtPhone.setText(tableModel.getValueAt(row,3).toString());
                txtEmail.setText(tableModel.getValueAt(row,4).toString());
            }
        });

        btnAdd.addActionListener(e -> {
            if(doctorDAO.addDoctor(new Doctor(0, txtName.getText(), txtSpec.getText(), txtPhone.getText(), txtEmail.getText()))) {
                JOptionPane.showMessageDialog(this, "Doctor Added."); refreshTable();
            }
        });

        btnUpdate.addActionListener(e -> {
            if(doctorDAO.updateDoctor(new Doctor(Integer.parseInt(txtId.getText()), txtName.getText(), txtSpec.getText(), txtPhone.getText(), txtEmail.getText()))) {
                JOptionPane.showMessageDialog(this, "Doctor Updated."); refreshTable();
            }
        });

        btnDelete.addActionListener(e -> {
            if(doctorDAO.deleteDoctor(Integer.parseInt(txtId.getText()))) {
                JOptionPane.showMessageDialog(this, "Doctor Deleted."); refreshTable();
            }
        });

        btnBack.addActionListener(e -> { this.dispose(); parentDashboard.setVisible(true); });
        refreshTable();
    }

    private JButton createFormButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(bg); btn.setForeground(Color.BLACK);
        btn.setContentAreaFilled(true); btn.setFocusPainted(false); btn.setOpaque(true);
        btn.setBorder(BorderFactory.createLineBorder(bg.darker(), 1));
        return btn;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Doctor d : doctorDAO.getAllDoctors()) {
            tableModel.addRow(new Object[]{d.getDoctorId(), d.getName(), d.getSpecialization(), d.getPhone(), d.getEmail()});
        }
    }
}