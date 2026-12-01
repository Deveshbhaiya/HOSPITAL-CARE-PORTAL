import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HospitalCarePortal implements PortalOperations {

    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Patient> patients = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();

    private final Scanner sc;

    public HospitalCarePortal(Scanner sc) {
        this.sc = sc;

        doctors.add(new Doctor(1, "Aarav Sharma",
                "Cardiology", "Mon-Fri, 10 AM-2 PM"));

        doctors.add(new Doctor(2, "Meera Kapoor",
                "Dermatology", "Mon-Sat, 11 AM-4 PM"));

        doctors.add(new Doctor(3, "Kabir Singh",
                "Orthopedics", "Tue-Sat, 9 AM-1 PM"));

        doctors.add(new Doctor(4, "Ananya Verma",
                "General Medicine", "Mon-Sat, 2 PM-6 PM"));

        doctors.add(new Doctor(5, "Rohan Gupta",
                "Pediatrics", "Mon-Fri, 9 AM-12 PM"));
    }

    @Override
    public void displayDoctors() {
        System.out.println("\n--- DOCTORS ---");

        for (Doctor d : doctors) {
            d.display();
        }
    }

    private Patient findPatient(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private Doctor findDoctor(int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    private Appointment findAppointment(int id) {
        for (Appointment a : appointments) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    public Patient registerPatient() {
        System.out.print("Full name: ");
        String name = sc.nextLine().trim();

        System.out.print("Age: ");
        String age = sc.nextLine().trim();

        System.out.print("Gender: ");
        String gender = sc.nextLine().trim();

        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();

        Patient p = new Patient(name, age, gender, phone);
        patients.add(p);

        System.out.println("\nRegistration successful!");
        System.out.println("Your Patient ID: " + p.getId());

        return p;
    }

    @Override
    public void bookAppointment(Patient patient) {
        displayDoctors();

        System.out.print("\nEnter doctor ID: ");
        int doctorId = readInt();

        Doctor doctor = findDoctor(doctorId);

        if (doctor == null) {
            System.out.println("Invalid doctor ID.");
            return;
        }

        System.out.print("Appointment date (DD-MM-YYYY): ");
        String date = sc.nextLine().trim();

        System.out.print("Preferred time: ");
        String time = sc.nextLine().trim();

        Appointment appointment =
                new Appointment(patient, doctor, date, time);

        appointments.add(appointment);

        System.out.println("\nAppointment booked successfully!");
        System.out.println("Appointment ID: " + appointment.getId());
    }

    @Override
    public void cancelAppointment(Patient patient) {
        System.out.print("Appointment ID to cancel: ");
        int id = readInt();

        Appointment appointment = findAppointment(id);

        if (appointment == null ||
            appointment.getPatient().getId() != patient.getId() ||
            appointment.getStatus() != AppointmentStatus.BOOKED) {

            System.out.println("No active appointment found.");
            return;
        }

        appointment.cancel();

        System.out.println("Appointment cancelled successfully.");
    }

    public void viewAppointments(Patient patient) {
        boolean found = false;

        for (Appointment a : appointments) {
            if (a.getPatient().getId() == patient.getId()) {
                a.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No appointments found.");
        }
    }

    public void listPatients() {
        if (patients.isEmpty()) {
            System.out.println("No registered patients.");
            return;
        }

        for (Patient p : patients) {
            p.display();
        }
    }

    public void listAllAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments.");
            return;
        }

        for (Appointment a : appointments) {
            a.display();
        }
    }

    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private Patient getPatient() {
        System.out.print("Enter patient ID: ");
        int id = readInt();

        Patient patient = findPatient(id);

        if (patient == null) {
            System.out.println("Patient ID not found. Please register first.");
        }

        return patient;
    }

    private void patientFlow(boolean booking) {
        Patient patient = getPatient();

        if (patient != null) {
            if (booking) {
                bookAppointment(patient);
            } else {
                cancelAppointment(patient);
            }
        }
    }

    private void patientFlow(int ignored) {
        Patient patient = getPatient();

        if (patient != null) {
            viewAppointments(patient);
        }
    }

    private void adminPatients() {
        System.out.print("Admin password: ");

        if (sc.nextLine().equals("admin123")) {
            listPatients();
        } else {
            System.out.println("Incorrect password.");
        }
    }

    private void adminAppointments() {
        System.out.print("Admin password: ");

        if (sc.nextLine().equals("admin123")) {
            listAllAppointments();
        } else {
            System.out.println("Incorrect password.");
        }
    }

    public void run() {

        while (true) {

            System.out.println("\n===== HOSPITAL CARE PORTAL =====");
            System.out.println("1. Register patient");
            System.out.println("2. View doctors");
            System.out.println("3. Book appointment");
            System.out.println("4. Cancel appointment");
            System.out.println("5. View my appointments");
            System.out.println("6. Admin: list patients");
            System.out.println("7. Admin: view all appointments");
            System.out.println("0. Exit");

            System.out.print("Choose: ");
            int choice = readInt();

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    displayDoctors();
                    break;

                case 3:
                    patientFlow(true);
                    break;

                case 4:
                    patientFlow(false);
                    break;

                case 5:
                    patientFlow(2);
                    break;

                case 6:
                    adminPatients();
                    break;

                case 7:
                    adminAppointments();
                    break;

                case 0:
                    System.out.println("Thank you for using Hospital Care Portal.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
