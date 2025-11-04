package com.codegnan.oopexamples;

import java.util.Scanner;

class Student {
    String name;
    int rollNumber;
    int[] marks = new int[3];

    // Default Constructor
    Student() {
        name = "Unknown";
        rollNumber = 0;
        marks = new int[]{0, 0, 0};
    }

    // Parameterized Constructor
    Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Display details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks[0] + ", " + marks[1] + ", " + marks[2]);
    }

    // Total marks
    int calculateTotal() {
        int total = 0;
        for (int mark : marks) total += mark;
        return total;
    }

    // Average
    double calculateAverage() {
        return calculateTotal() / 3.0;
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Default constructor
        Student s1 = new Student();
        System.out.println("=== Default Constructor Object ===");
        s1.displayDetails();
        System.out.println("Total: " + s1.calculateTotal());
        System.out.println("Average: " + s1.calculateAverage());
        System.out.println();

        // Parameterized constructor
        System.out.println("Enter name:");
        String name = sc.nextLine();

        System.out.println("Enter roll number:");
        int rollNumber = sc.nextInt();

        int[] marks = new int[3];
        System.out.println("Enter 3 subject marks:");
        for (int i = 0; i < 3; i++) {
            marks[i] = sc.nextInt();
        }

        Student s2 = new Student(name, rollNumber, marks);
        System.out.println("\n=== Parameterized Constructor Object ===");
        s2.displayDetails();
        System.out.println("Total: " + s2.calculateTotal());
        System.out.println("Average: " + s2.calculateAverage());
    }
}

	
		
