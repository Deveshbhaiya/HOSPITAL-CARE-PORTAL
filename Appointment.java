public class Appointment {

    private static int nextId = 5001;

    private final int id;
    private final Patient patient;
    private final Doctor doctor;
    private final String date;
    private final String time;

    private AppointmentStatus status;

    public Appointment(Patient patient, Doctor doctor,
                      String date, String time) {
        this.id = nextId++;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
        this.status = AppointmentStatus.BOOKED;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void cancel() {
        status = AppointmentStatus.CANCELLED;
    }

    public void display() {
        System.out.printf(
            "Appointment #%d | Patient: %s (ID %d) | Dr. %s | %s %s | %s%n",
            id,
            patient.getName(),
            patient.getId(),
            doctor.getName(),
            date,
            time,
            status
        );
    }
}
