package entity;

public class Appointment {
    private int appId;
    private int patientId;
    private int doctorId;
    private String date;
    private String time;
    private String status;
    private String notes;

    public Appointment(int appId, int patientId, int doctorId, String date, String time, String status, String notes) {
        this.appId = appId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
        this.status = status;
        this.notes = notes;
    }

    public int getAppId() { return appId; }
    public int getPatientId() { return patientId; }
    public int getDoctorId() { return doctorId; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getStatus() { return status; }
    public String getNotes() { return notes; }
}