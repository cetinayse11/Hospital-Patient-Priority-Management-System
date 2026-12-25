package com.hospital;
import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.LinearProbingHashST;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.MaxPQ;
import java.util.ArrayList;
public class Hospital {
    private MinPQ<Patient>priorityQueue;
    private LinearProbingHashST<String, Patient> patientRecords;
    private Queue<Patient> fifoQueue;
    private int priorityCurrentTime = 30;
    private int fifoCurrentTime = 30;
    private Queue<Patient> treatedPriorityPatients;
    private Queue<Patient> treatedFIFOPatients;

    public Hospital(){
        priorityQueue = new MinPQ<>(new PatientComparator());
        patientRecords = new LinearProbingHashST<>();
        fifoQueue = new Queue<>();
        treatedPriorityPatients = new Queue<>();
        treatedFIFOPatients = new Queue<>();
    }
    public void addPatient(Patient patient) {

        if (patient.getUrgencyLevel() < 1 ||
                patient.getUrgencyLevel() > 5) {
            System.out.println("Invalid urgency level!");
            return;
        }
        if (patientRecords.contains(patient.getId())) {
            System.out.println("Patient ID already exists!");
            return;
        }

        Patient priorityCopy = patient.copyPatient();
        Patient fifoCopy = patient.copyPatient();

        priorityQueue.insert(priorityCopy);
        fifoQueue.enqueue(fifoCopy);

        patientRecords.put(patient.getId(), patient);
    }
    public Patient findPatient(String id){
        return patientRecords.get(id);
    }

    public void displayWaitingList() {

        MinPQ<Patient> tempQueue = new MinPQ<>(new PatientComparator());

        for (Patient patient : priorityQueue) {
            tempQueue.insert(patient);
        }

        while (!tempQueue.isEmpty()) {
            Patient patient = tempQueue.delMin();

            patient.displayInfo();
            System.out.println("----------------");
        }
    }
    public Patient treatNextPatient() {

        if (priorityQueue.isEmpty()) {
            return null;
        }

        Patient patient = priorityQueue.delMin();

        patient.setStatus("Treated");
        patient.setPriorityStatus("Treated");
        Patient originalPatient = patientRecords.get(patient.getId());
        originalPatient.setPriorityStatus("Treated");
        treatedPriorityPatients.enqueue(patient);
        priorityCurrentTime = Math.max(priorityCurrentTime, patient.getArrivalTime());

        patient.setTreatmentTime(priorityCurrentTime);
        priorityCurrentTime += 5;

        return patient;
    }

    public Patient treatNextFIFO() {

        if (fifoQueue.isEmpty()) {
            return null;
        }

        Patient patient = fifoQueue.dequeue();

        patient.setStatus("Treated");
        patient.setFifoStatus("Treated");
        Patient originalPatient = patientRecords.get(patient.getId());
        originalPatient.setFifoStatus("Treated");
        treatedFIFOPatients.enqueue(patient);
        fifoCurrentTime = Math.max(fifoCurrentTime, patient.getArrivalTime());
        patient.setTreatmentTime(fifoCurrentTime);
        fifoCurrentTime += 5;

        return patient;
    }
    public void testPatientIndependence() {

        Patient priorityPatient = priorityQueue.min();
        Patient fifoPatient = fifoQueue.peek();

        System.out.println("PRIORITY COPY:");
        priorityPatient.setStatus("Treated");
        priorityPatient.displayInfo();

        System.out.println("FIFO COPY:");
        fifoPatient.displayInfo();

        priorityPatient.setStatus("Waiting");
    }
    public double calculateAveragePriorityWaitingTime() {

        int totalWaitingTime = 0;
        int patientCount = 0;

        for (Patient patient : treatedPriorityPatients) {
            totalWaitingTime += patient.calculateWaitingTime();
            patientCount++;
        }

        if (patientCount == 0) {
            return 0;
        }

        return (double) totalWaitingTime / patientCount;
    }
    public int calculateMaximumPriorityWaitingTime() {

        MaxPQ<Integer> waitingTimes = new MaxPQ<>();

        for (Patient patient : treatedPriorityPatients) {
            waitingTimes.insert(patient.calculateWaitingTime());
        }

        if (waitingTimes.isEmpty()) {
            return 0;
        }

        return waitingTimes.max();
    }
    public int calculateMaximumFIFOWaitingTime() {

        int maximumWaitingTime = 0;

        for (Patient patient : treatedFIFOPatients) {
            int waitingTime = patient.calculateWaitingTime();

            if (waitingTime > maximumWaitingTime) {
                maximumWaitingTime = waitingTime;
            }
        }

        return maximumWaitingTime;
    }
    public double calculateAverageFIFOWaitingTime() {

        int totalWaitingTime = 0;
        int patientCount = 0;

        for (Patient patient : treatedFIFOPatients) {
            totalWaitingTime += patient.calculateWaitingTime();
            patientCount++;
        }

        if (patientCount == 0) {
            return 0;
        }

        return (double) totalWaitingTime / patientCount;
    }
    public void displayAverageWaitingTimes() {

        System.out.println("PRIORITY QUEUE AVERAGE WAITING TIME: "
                + calculateAveragePriorityWaitingTime());

        System.out.println("FIFO QUEUE AVERAGE WAITING TIME: "
                + calculateAverageFIFOWaitingTime());
    }
    public void displayMaximumWaitingTimes() {

        System.out.println("PRIORITY QUEUE MAXIMUM WAITING TIME: "
                + calculateMaximumPriorityWaitingTime());

        System.out.println("FIFO QUEUE MAXIMUM WAITING TIME: "
                + calculateMaximumFIFOWaitingTime());
    }
    public double calculateAveragePriorityWaitingTimeByUrgency(int urgencyLevel) {

        int totalWaitingTime = 0;
        int patientCount = 0;

        for (Patient patient : treatedPriorityPatients) {

            if (patient.getUrgencyLevel() == urgencyLevel) {
                totalWaitingTime += patient.calculateWaitingTime();
                patientCount++;
            }
        }

        if (patientCount == 0) {
            return 0;
        }

        return (double) totalWaitingTime / patientCount;
    }
    public double calculateAverageFIFOWaitingTimeByUrgency(int urgencyLevel) {

        int totalWaitingTime = 0;
        int patientCount = 0;

        for (Patient patient : treatedFIFOPatients) {

            if (patient.getUrgencyLevel() == urgencyLevel) {
                totalWaitingTime += patient.calculateWaitingTime();
                patientCount++;
            }
        }

        if (patientCount == 0) {
            return 0;
        }

        return (double) totalWaitingTime / patientCount;
    }
    public int calculateMaximumPriorityWaitingTimeByUrgency(int urgencyLevel) {

        MaxPQ<Integer> waitingTimes = new MaxPQ<>();

        for (Patient patient : treatedPriorityPatients) {

            if (patient.getUrgencyLevel() == urgencyLevel) {
                waitingTimes.insert(patient.calculateWaitingTime());
            }
        }

        if (waitingTimes.isEmpty()) {
            return 0;
        }

        return waitingTimes.max();
    }
    public int calculateMaximumFIFOWaitingTimeByUrgency(int urgencyLevel) {

        int maximumWaitingTime = 0;

        for (Patient patient : treatedFIFOPatients) {

            if (patient.getUrgencyLevel() == urgencyLevel) {

                int waitingTime = patient.calculateWaitingTime();

                if (waitingTime > maximumWaitingTime) {
                    maximumWaitingTime = waitingTime;
                }
            }
        }

        return maximumWaitingTime;
    }
    public void displayAverageWaitingTimesByUrgency() {

        for (int level = 1; level <= 5; level++) {

            System.out.println("URGENCY LEVEL " + level);

            System.out.println("Priority Queue Average: "
                    + calculateAveragePriorityWaitingTimeByUrgency(level));

            System.out.println("FIFO Queue Average: "
                    + calculateAverageFIFOWaitingTimeByUrgency(level));

            System.out.println("--------------------");
        }
    }
    public void displayMaximumWaitingTimesByUrgency() {

        for (int level = 1; level <= 5; level++) {

            System.out.println("URGENCY LEVEL " + level);

            System.out.println("Priority Queue Maximum: "
                    + calculateMaximumPriorityWaitingTimeByUrgency(level));

            System.out.println("FIFO Queue Maximum: "
                    + calculateMaximumFIFOWaitingTimeByUrgency(level));

            System.out.println("--------------------");
        }
    }
    public int getRegisteredPatientCount() {
        return patientRecords.size();
    }
    public void treatAllPriorityPatients() {

        while (!priorityQueue.isEmpty()) {
            treatNextPatient();
        }
    }
    public void treatAllFIFOPatients() {

        while (!fifoQueue.isEmpty()) {
            treatNextFIFO();
        }
    }
    public void displaySortedPriorityPatients() {

        ArrayList<Patient> patients = new ArrayList<>();

        for (Patient patient : treatedPriorityPatients) {
            patients.add(patient);
        }

        PatientSorter.insertionSort(patients);

        System.out.println("PATIENTS SORTED BY WAITING TIME:");

        for (Patient patient : patients) {
            System.out.println(
                    patient.getName() + " - Waiting Time: "
                            + patient.calculateWaitingTime()
            );
        }
    }


}