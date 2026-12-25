package com.hospital;

public class Patient {

    private String id;
    private String name;
    private int urgencyLevel;
    private int arrivalTime;
    private int treatmentTime;
    private String status;
    private String priorityStatus = "Waiting";
    private String fifoStatus = "Waiting";

    public Patient(String id, String name,int urgencyLevel, int arrivalTime){
        this.id=id;
        this.name=name;
        this.urgencyLevel=urgencyLevel;
        this.arrivalTime=arrivalTime;
        this.status="Waiting";
    }
     public String getId(){
        return id;
     }
     public String getName(){
        return name;
     }
     public int getUrgencyLevel(){
        return urgencyLevel;
     }
     public int getArrivalTime(){
        return arrivalTime;
     }

    public int getTreatmentTime() {
        return treatmentTime;
    }

    public String getStatus(){
        return status;
     }
    public String getPriorityStatus() {
        return priorityStatus;
    }

    public void setPriorityStatus(String priorityStatus) {
        this.priorityStatus = priorityStatus;
    }

    public String getFifoStatus() {
        return fifoStatus;
    }

    public void setFifoStatus(String fifoStatus) {
        this.fifoStatus = fifoStatus;
    }
     public void setUrgencyLevel(int urgencyLevel){
        this.urgencyLevel=urgencyLevel;
     }
     public void setStatus( String status){
        this.status=status;
     }

    public void setTreatmentTime(int treatmentTime) {
        this.treatmentTime = treatmentTime;
    }

    public void displayInfo(){
        System.out.println("ID:" + id);
        System.out.println("Name:" + name);
        System.out.println("Urgency Level:" + urgencyLevel);
        System.out.println("Arrival Time:" + arrivalTime);
        System.out.println("Status:" + status);
        System.out.println("Priority Queue Status: " + priorityStatus);
        System.out.println("FIFO Queue Status: " + fifoStatus);
     }

    public int calculateWaitingTime() {
        return treatmentTime - arrivalTime;
    }

    public Patient copyPatient(){
        return new Patient(
                this.id,
                this.name,
                this.urgencyLevel,
                this.arrivalTime
        );
    }

}