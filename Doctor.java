public class Doctor {

    private final int id;
    private final String name;
    private final String specialization;
    private final String availability;

    public Doctor(int id, String name,
                  String specialization, String availability) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.availability = availability;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getAvailability() {
        return availability;
    }

    public void display() {
        System.out.printf(
            "ID: %d | Dr. %s | %s | Available: %s%n",
            id, name, specialization, availability
        );
    }
}
