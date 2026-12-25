package com.hospital;
import java.util.Comparator;
public class PatientComparator implements Comparator<Patient>{

    @Override
    public  int compare(Patient p1, Patient p2){
        return Integer.compare(
                p1.getUrgencyLevel(),
                p2.getUrgencyLevel()
        );
    }
}