
package main;

public class Doctor {
    private String doctorId;
    private String name;
    private String specialization;
    private String phone;

    public Doctor(String doctorId, String name,
                  String specialization, String phone) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.phone = phone;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getPhone() {
        return phone;
    }
}
