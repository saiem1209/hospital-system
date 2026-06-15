
package entity;

public class Patient {
    private int patientId;
    private String name;
    private int age;
    private String gender;
    private String address;
    private String phone;

    public Patient(int patientId, String name, int age, String gender, String address, String phone) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.address = address;
        this.phone = phone;
    }

    public int getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
}