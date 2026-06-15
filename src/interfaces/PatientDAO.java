
package interfaces;

import entity.Patient;
import java.util.List;

public interface PatientDAO {
    boolean addPatient(Patient patient);
    boolean updatePatient(Patient patient);
    boolean deletePatient(int patientId);
    List<Patient> getAllPatients();
}