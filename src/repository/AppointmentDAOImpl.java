package repository;

import entity.Appointment;
import interfaces.AppointmentDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAOImpl implements AppointmentDAO {

    @Override
    public boolean scheduleAppointment(Appointment app) {
        String query = "INSERT INTO appointment (patientId, doctorId, date, time, status, notes) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, app.getPatientId());
            ps.setInt(2, app.getDoctorId());
            ps.setString(3, app.getDate());
            ps.setString(4, app.getTime());
            ps.setString(5, app.getStatus());
            ps.setString(6, app.getNotes());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { 
            e.printStackTrace(); 
            return false; 
        }
    }

    @Override
    public List<Appointment> getAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        String query = "SELECT * FROM appointment";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                list.add(new Appointment(
                    rs.getInt("appId"), 
                    rs.getInt("patientId"), 
                    rs.getInt("doctorId"),
                    rs.getString("date"), 
                    rs.getString("time"), 
                    rs.getString("status"), 
                    rs.getString("notes")
                ));
            }
        } catch (SQLException e) { 
            e.printStackTrace(); 
        }
        return list;
    }
}