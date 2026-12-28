import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    private static final Patient[] patients = {
        new Patient("Aruzhan Sadykova", 24, "Migraine", 5000),
        new Patient("Daniyar Akhmetov", 41, "Hypertension", 12000),
        new Patient()
    };

    private static final Doctor[] doctors = {
        new Doctor("Aigerim Nurlanova", 38, "Neurology", 650000),
        new Doctor("Timur Kassymov", 50, "Cardiology", 720000),
        new Doctor()
    };

    private static final Department[] departments = {
        new Department("Neurology", new Doctor[]{doctors[0]}),
        new Department("Internal Medicine", new Doctor[]{doctors[1], doctors[2]})
    };

    private static final Appointment[] appointments = {
        new Appointment(patients[0], doctors[0], "2027-01-11", "09:00", "101"),
        new Appointment(patients[1], doctors[1], "2027-01-11", "10:30", "205"),
        new Appointment(patients[2], doctors[2], "2027-01-12", "14:00", "110")
    };

    // Objects built with the no-argument constructor get their values through setters
    static {
        patients[2].setName("Madina Omarova");
        patients[2].setAge(33);
        patients[2].setDiagnosis("Asthma");
        patients[2].addCharge(3000);
        doctors[2].setName("Yerlan Seitov");
        doctors[2].setAge(45);
        doctors[2].setSpecialization("Pulmonology");
        doctors[2].setSalary(600000);
    }

    public static void main(String[] args) {
        System.out.println("All people (polymorphism):");
        Person[] people = {patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]};
        for (Person person : people) person.displayInfo();

        while (true) {
            System.out.println("\n1 Patients  2 Doctors  3 Departments  4 Appointments");
            System.out.println("5 Find person  6 Add charge  7 Pay bill  8 Update specialization  0 Exit");
            String choice = read("Choice: ");
            if (choice == null || choice.equals("0")) break;
            switch (choice) {
                case "1" -> { for (Patient p : patients) p.displayInfo(); }
                case "2" -> { for (Doctor d : doctors) d.displayInfo(); }
                case "3" -> { for (Department d : departments) d.displayInfo(); }
                case "4" -> { for (Appointment a : appointments) a.displayInfo(); }
                case "5" -> findPerson();
                case "6" -> changeBalance(true);
                case "7" -> changeBalance(false);
                case "8" -> updateSpecialization();
                default -> System.out.println("Error: invalid menu option.");
            }
        }
        System.out.println("Goodbye!");
    }

    // Returns null when input has ended
    private static String read(String prompt) {
        System.out.print(prompt);
        return input.hasNextLine() ? input.nextLine().trim() : null;
    }

    private static int readId() {
        String text = read("ID: ");
        if (text == null) return -1;
        Scanner check = new Scanner(text);
        return check.hasNextInt() ? check.nextInt() : -1;
    }

    private static Patient findPatient(int id) {
        for (Patient p : patients) if (p.getId() == id) return p;
        return null;
    }

    private static Doctor findDoctor(int id) {
        for (Doctor d : doctors) if (d.getId() == id) return d;
        return null;
    }

    private static void findPerson() {
        int id = readId();
        Person person = findPatient(id);
        if (person == null) person = findDoctor(id);
        if (person == null) System.out.println("Error: person not found.");
        else person.displayInfo();
    }

    private static void changeBalance(boolean charge) {
        Patient patient = findPatient(readId());
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        String text = read("Amount: ");
        Scanner check = new Scanner(text == null ? "" : text).useLocale(Locale.US);
        if (!check.hasNextDouble()) {
            System.out.println("Error: amount must be a number.");
            return;
        }
        double amount = check.nextDouble();
        boolean ok = charge ? patient.addCharge(amount) : patient.payBill(amount);
        System.out.println((ok ? "Success. Balance: " : "Error: rejected. Balance: ")
                + patient.getOutstandingBalance());
    }

    private static void updateSpecialization() {
        Doctor doctor = findDoctor(readId());
        if (doctor == null) {
            System.out.println("Error: doctor not found.");
            return;
        }
        boolean ok = doctor.setSpecialization(read("New specialization: "));
        System.out.println(ok ? "Success: specialization updated."
                : "Error: specialization cannot be blank.");
    }
}
