package frames;

import entity.Patient;
import repository.PatientDAOImpl;
import interfaces.PatientDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PatientFrame extends JFrame {
    private PatientDAO patientDAO = new PatientDAOImpl();
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtName, txtAge, txtAddress, txtPhone, txtId;
    private JComboBox<String> cbGender;
    private JFrame parentDashboard;

    public PatientFrame(JFrame parent) {
        this.parentDashboard = parent;
        setTitle("Manage Patients");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel entryPanel = new JPanel(new GridBagLayout());
        entryPanel.setPreferredSize(new Dimension(340, 600));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.insets = new Insets(8, 8, 8, 8);

        gbc.gridx = 0; gbc.gridy = 0; entryPanel.add(new JLabel("Patient ID:"), gbc);
        gbc.gridx = 1; txtId = new JTextField(); txtId.setEditable(false); entryPanel.add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; entryPanel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1; txtName = new JTextField(); entryPanel.add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 2; entryPanel.add(new JLabel("Age:"), gbc);
        gbc.gridx = 1; txtAge = new JTextField(); entryPanel.add(txtAge, gbc);

        gbc.gridx = 0; gbc.gridy = 3; entryPanel.add(new JLabel("Gender:"), gbc);
        gbc.gridx = 1; cbGender = new JComboBox<>(new String[]{"Male", "Female", "Other"}); entryPanel.add(cbGender, gbc);

        gbc.gridx = 0; gbc.gridy = 4; entryPanel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1; txtAddress = new JTextField(); entryPanel.add(txtAddress, gbc);

        gbc.gridx = 0; gbc.gridy = 5; entryPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1; txtPhone = new JTextField(); entryPanel.add(txtPhone, gbc);

        JPanel actionsGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        JButton btnAdd = createFormButton("CREATE ADD", new Color(187, 247, 208));
        JButton btnUpdate = createFormButton("UPDATE SYNC", new Color(191, 219, 254));
        JButton btnDelete = createFormButton("DELETE PURGE", new Color(254, 202, 202));
        JButton btnBack = createFormButton("↩ DASHBOARD", new Color(241, 245, 249));

        actionsGrid.add(btnAdd); actionsGrid.add(btnUpdate);
        actionsGrid.add(btnDelete); actionsGrid.add(btnBack);
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2; entryPanel.add(actionsGrid, gbc);
        mainPanel.add(entryPanel, BorderLayout.WEST);

        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Age", "Gender", "Address", "Phone"}, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        add(mainPanel);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtName.setText(tableModel.getValueAt(row, 1).toString());
                txtAge.setText(tableModel.getValueAt(row, 2).toString());
                cbGender.setSelectedItem(tableModel.getValueAt(row, 3).toString());
                txtAddress.setText(tableModel.getValueAt(row, 4).toString());
                txtPhone.setText(tableModel.getValueAt(row, 5).toString());
            }
        });

        btnAdd.addActionListener(e -> {
            try {
                if(patientDAO.addPatient(new Patient(0, txtName.getText(), Integer.parseInt(txtAge.getText()), cbGender.getSelectedItem().toString(), txtAddress.getText(), txtPhone.getText()))) {
                    JOptionPane.showMessageDialog(this, "Patient Added."); refreshTable();
                }
            } catch(Exception ex) { JOptionPane.showMessageDialog(this, "Invalid inputs."); }
        });

        btnUpdate.addActionListener(e -> {
            if(patientDAO.updatePatient(new Patient(Integer.parseInt(txtId.getText()), txtName.getText(), Integer.parseInt(txtAge.getText()), cbGender.getSelectedItem().toString(), txtAddress.getText(), txtPhone.getText()))) {
                JOptionPane.showMessageDialog(this, "Patient Updated."); refreshTable();
            }
        });

        btnDelete.addActionListener(e -> {
            if(patientDAO.deletePatient(Integer.parseInt(txtId.getText()))) {
                JOptionPane.showMessageDialog(this, "Patient Deleted."); refreshTable();
            }
        });

        btnBack.addActionListener(e -> { this.dispose(); parentDashboard.setVisible(true); });
        refreshTable();
    }

    private JButton createFormButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(bg); btn.setForeground(Color.BLACK); // টেক্সট স্পষ্ট কালো
        btn.setContentAreaFilled(true); btn.setFocusPainted(false); btn.setOpaque(true);
        btn.setBorder(BorderFactory.createLineBorder(bg.darker(), 1));
        return btn;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Patient p : patientDAO.getAllPatients()) {
            tableModel.addRow(new Object[]{p.getPatientId(), p.getName(), p.getAge(), p.getGender(), p.getAddress(), p.getPhone()});
        }
    }
}