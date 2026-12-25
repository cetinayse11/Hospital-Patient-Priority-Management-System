# Hospital Patient Priority Management System

## 1. Project Description

This project is a Java-based Hospital Patient Priority Management System developed for the Data Structures course.

The application manages hospital patients using two different approaches: Priority Queue and First-In, First-Out (FIFO) Queue. It compares their performance by calculating average and maximum patient waiting times.

## 2. Features

- Register new patients.
- Assign urgency levels from 1 to 5.
- Search patients using unique IDs.
- Display the waiting list.
- Treat patients according to priority.
- Treat patients using FIFO order.
- Generate end-of-shift reports.
- Calculate average and maximum waiting times.
- Compare waiting times for each urgency level.
- Sort treated patients using Insertion Sort.

## 3. Data Structures and Algorithms

The project uses:

- **MinPQ:** Organizes patients by urgency and arrival time.
- **MaxPQ:** Finds maximum waiting times.
- **Queue:** Implements FIFO patient management.
- **LinearProbingHashST:** Stores and searches patient records by ID.
- **Comparator:** Defines patient priority ordering.
- **Insertion Sort:** Independently implemented algorithm for sorting patients by waiting time.

The project uses the Princeton Algorithms (algs4) library.

## 4. Project Classes

| Class | Responsibility |
|---|---|
| Patient | Stores patient information |
| Hospital | Manages queues, registration, treatment and reports |
| PatientComparator | Compares patient urgency and arrival time |
| PatientSorter | Implements Insertion Sort |
| Main | Runs the application and displays the menu |

## 5. Technologies

- Java
- IntelliJ IDEA
- Princeton algs4 Library
- GitHub
- diagrams.net (UML Class Diagram)

## 6. How to Run

1. Open the project in IntelliJ IDEA.
2. Add the Princeton algs4 library to the project dependencies.
3. Run the `Main.java` file.
4. Follow the menu instructions in the console.

## 7. Testing

The application uses 100 simulated patient records and supports additional patient registration. It compares Priority Queue and FIFO treatment results using waiting-time reports.

## 8. Author

Individual Data Structures Term Project.
