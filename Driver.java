import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

import javax.print.attribute.standard.Severity;

class Driver {
  static Scanner scanner = new Scanner(System.in);
  static ArrayList<Patient> patients = new ArrayList<>();

  public static void main(String[] args) {
    Clinic clinic = new Clinic("Clinic1", "Ramallah", "2421234");

    Patient patient1 = new Patient("Mustafa", new Date(104, 5, 29), "Ramallah", true);
    Patient patient2 = new Patient("Baraa", new Date(106, 0, 1), "Ramallah", true);

    patients.add(patient1);
    patients.add(patient2);

    boolean isRunning = true;
    int choice = -1;

    while (isRunning) {
      displayMenu();
      choice = scanner.nextInt();
      scanner.nextLine();

      switch (choice) {
        case 1:
          bloodTestVisit();
          break;
        case 2:
          alcoholTestVisit();
          break;
        case 3:
          incidentVisit();
          break;
        case 4:
          immunizationVisit();
          break;
        case 5:
          printPatientReport();
          break;
        case 6:
          isRunning = false;
          System.out.println("Goodbye!");
          break;
        default:
          System.out.println("Invalid option. Please try again.");
          break;
      }
    }
    scanner.close();
  }

  public static void displayMenu() {
    System.out.println("======= Medical Clinic System =======");
    System.out.println("1. New Blood Test Visit");
    System.out.println("2. New Alcohol Test Visit");
    System.out.println("3. New Incident Visit");
    System.out.println("4. New Immunization Visit");
    System.out.println("5. Print Patient Visit Reports");
    System.out.println("6. Exit");
    System.out.println("=====================================");
    System.out.print("Please select option: ");
  }

  public static void bloodTestVisit() {
    Patient p = askForPatient();

    System.out.print("Enter Visit Date (YYYY-MM-DD): ");
    String date = scanner.nextLine();

    System.out.print("Enter Symptoms: ");
    String symptoms = scanner.nextLine();

    System.out.print("Enter Diagnosis: ");
    String diagnosis = scanner.nextLine();

    System.out.print("Enter RBC: ");
    String rbc = scanner.nextLine();

    System.out.print("Enter WBC: ");
    String wbc = scanner.nextLine();

    System.out.print("Enter Platelets: ");
    String plt = scanner.nextLine();

    BloodTest bloodTest = new BloodTest(date, symptoms, diagnosis, rbc, wbc, plt);
    p.addVisit(bloodTest);

    System.out.println("Blood Test added successfully.");
  }

  public static void alcoholTestVisit() {
    Patient p = askForPatient();

    System.out.print("Enter Visit Date (YYYY-MM-DD): ");
    String date = scanner.nextLine();
    System.out.print("Enter Symptoms: ");
    String symptoms = scanner.nextLine();
    System.out.print("Enter Diagnosis: ");
    String diagnosis = scanner.nextLine();

    System.out.print("Enter Blood Alcohol Concentration: ");
    String bac = scanner.nextLine();
    System.out.print("Enter Result (true/false): ");
    Boolean result = scanner.nextBoolean();

    AlcoholTest alcoholTest = new AlcoholTest(date, symptoms, diagnosis, bac, result);
    p.addVisit(alcoholTest);

    System.out.println("Alcohol Test visit added successfully.");
}
public static void incidentVisit() {
    Patient p = askForPatient();

    System.out.print("Enter Visit Date (YYYY-MM-DD): ");
    String date = scanner.nextLine();
    System.out.print("Enter Symptoms: ");
    String symptoms = scanner.nextLine();
    System.out.print("Enter Diagnosis: ");
    String diagnosis = scanner.nextLine();

    System.out.print("Enter Severity (LOW/MEDIUM/HIGH): ");
    String severity = scanner.nextLine();

    System.out.print("Enter Body Part: ");
    String bodyPart = scanner.nextLine();

    Incident incident = new Incident(date, symptoms, diagnosis, severity, bodyPart);
    p.addVisit(incident);

    System.out.println("Incident visit added successfully.");
}

public static void immunizationVisit() {
    Patient p = askForPatient();

    System.out.print("Enter Visit Date (YYYY-MM-DD): ");
    String date = scanner.nextLine();
    System.out.print("Enter Symptoms: ");
    String symptoms = scanner.nextLine();
    System.out.print("Enter Diagnosis: ");
    String diagnosis = scanner.nextLine();

    System.out.print("Enter Vaccine Name: ");
    String vaccine = scanner.nextLine();
    System.out.print("Enter Dose: ");
    String dose = scanner.nextLine();

    Immunization immunization = new Immunization(date, symptoms, diagnosis, vaccine, dose);
    p.addVisit(immunization);

    System.out.println("Immunization visit added successfully.");
}


  public static void printPatientReport() {
    System.out.print("Enter patient name to search: ");
    String name = scanner.nextLine();

    Patient patient = null;

    for (Patient p : patients) {
      if (p.getName().equalsIgnoreCase(name)) {
        patient = p;
        break;
      }
    }

    if (patient == null) {
      System.out.println("Patient not found!");
      return;
    }

    System.out.println("\n=========== Patient Report ===========");
    System.out.println("Name: " + patient.getName());
    System.out.println("Date of Birth: " + patient.getDateOfBirth());
    System.out.println("City: " + patient.getCity());
    System.out.println("Has Insurance: " + patient.hasInsurance());

    ArrayList<Visit> visits = patient.getVisits();

    if (visits == null || visits.isEmpty()) {
      System.out.println("No visits recorded for this patient.");
    } else {
      System.out.println("========================================");
      for (int i = 0; i < visits.size(); i++) {
        Visit visit = visits.get(i);
        System.out.println("\n--- Visit #" + (i + 1) + " ---");
        System.out.println(visit.generateReport());
        System.out.println("----------------------------------------");
      }
    }

    System.out.println("========================================\n");
  }

  public static Patient askForPatient() {
    System.out.print("Please enter patient name: ");
    String name = scanner.nextLine();

    for (Patient p : patients) {
      if (p.getName().equalsIgnoreCase(name)) {
        System.out.println("Patient found: " + p.getName());
        return p;
      }
    }

    System.out.println(
        "Patient not found. Please enter new patient information.");
    System.out.print("Enter date of birth (YYYY-MM-DD): ");
    String dobInput = scanner.nextLine();
    String[] parts = dobInput.split("-");
    int year = Integer.parseInt(parts[0]);
    int month = Integer.parseInt(parts[1]) - 1;
    int day = Integer.parseInt(parts[2]);

    Date dob = new Date(year - 1900, month, day);

    System.out.print("Enter location: ");
    String location = scanner.nextLine();

    System.out.print("Has insurance? (true/false): ");
    boolean hasInsurance = Boolean.parseBoolean(scanner.nextLine());

    Patient newPatient = new Patient(name, dob, location, hasInsurance);
    patients.add(newPatient);
    System.out.println("New patient created: " + newPatient.getName());

    return newPatient;
  }
}
