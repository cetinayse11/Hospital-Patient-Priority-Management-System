package com.hospital;

import java.util.ArrayList;

public class PatientSorter {

    public static void insertionSort(ArrayList<Patient> patients) {

        for (int i = 1; i < patients.size(); i++) {

            Patient current = patients.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    patients.get(j).calculateWaitingTime()
                            > current.calculateWaitingTime()) {

                patients.set(j + 1, patients.get(j));
                j--;
            }

            patients.set(j + 1, current);
        }
    }
}
