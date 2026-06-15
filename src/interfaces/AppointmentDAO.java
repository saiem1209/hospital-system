package interfaces;

import entity.Appointment;
import java.util.List;

public interface AppointmentDAO {
    boolean scheduleAppointment(Appointment app);
    List<Appointment> getAllAppointments();
}