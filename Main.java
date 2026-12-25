
package com.hospital;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Hospital hospital = new Hospital();

        // Create the first four patients
        Patient p1 = new Patient("P001", "Ali", 3, 10);
        Patient p2 = new Patient("P002", "Ayse", 1, 12);
        Patient p3 = new Patient("P003", "Mehmet", 2, 8);
        Patient p4 = new Patient("P004", "Zeynep", 3, 5);

        hospital.addPatient(p1);
        hospital.addPatient(p2);
        hospital.addPatient(p3);
        hospital.addPatient(p4);

        // Generate patients from P005 to P100
        for (int i = 5; i <= 100; i++) {

            int urgency = (i % 5) + 1;

            Patient patient = new Patient(
                    "P" + String.format("%03d", i),
                    "Patient" + i,
                    urgency,
                    i * 2
            );

            hospital.addPatient(patient);
        }

        System.out.println("Total registered patients: "
                + hospital.getRegisteredPatientCount());

        // Main menu
        while (true) {

            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Register New Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Display Waiting List");
            System.out.println("4. Treat Next Priority Patient");
            System.out.println("5. Treat Next FIFO Patient");
            System.out.println("6. Display Reports");
            System.out.println("7. Exit");

            System.out.print("Choose an option: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.println("\n--- REGISTER NEW PATIENT ---");

                    System.out.print("Enter Patient ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Urgency Level (1-5): ");
                    int urgency;

                    try {
                        urgency = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid urgency level.");
                        break;
                    }

                    System.out.print("Enter Arrival Time: ");
                    int arrivalTime;

                    try {
                        arrivalTime = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid arrival time.");
                        break;
                    }

                    if (id.isBlank() || name.isBlank() || arrivalTime < 0) {
                        System.out.println("Invalid patient information.");
                        break;
                    }

                    Patient newPatient = new Patient(
                            id, name, urgency, arrivalTime
                    );

                    hospital.addPatient(newPatient);
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    String searchId = scanner.nextLine();

                    Patient foundPatient = hospital.findPatient(searchId);

                    if (foundPatient != null) {
                        System.out.println("\nPatient Found:");
                        foundPatient.displayInfo();
                    } else {
                        System.out.println("Patient not found.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- PRIORITY WAITING LIST ---");
                    hospital.displayWaitingList();
                    break;

                case 4:
                    System.out.println("\n--- PRIORITY QUEUE ---");

                    Patient treatedPriority = hospital.treatNextPatient();

                    if (treatedPriority != null) {
                        System.out.println("Treated Patient:");
                        treatedPriority.displayInfo();
                    } else {
                        System.out.println("No patients in Priority Queue.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- FIFO QUEUE ---");

                    Patient treatedFIFO = hospital.treatNextFIFO();

                    if (treatedFIFO != null) {
                        System.out.println("Treated Patient:");
                        treatedFIFO.displayInfo();
                    } else {
                        System.out.println("No patients in FIFO Queue.");
                    }
                    break;

                case 6:
                    System.out.println("\n--- END OF SHIFT REPORT ---");

                    hospital.treatAllPriorityPatients();
                    hospital.treatAllFIFOPatients();

                    hospital.displaySortedPriorityPatients();
                    hospital.displayAverageWaitingTimes();
                    hospital.displayMaximumWaitingTimes();
                    hospital.displayAverageWaitingTimesByUrgency();
                    hospital.displayMaximumWaitingTimesByUrgency();

                    break;

                case 7:
                    System.out.println("Exiting Hospital Management System...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
