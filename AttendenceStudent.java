package com.codegnan.oopexamples;

import java.util.Scanner;

class Attendance {
    int id;
    String name;
    String status;

    Attendance(int id, String name, String status) throws Exception {
        if (id <= 0) {
            throw new Exception("Error: ID must be positive");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new Exception("Error: Name cannot be empty");
        }
        if (!(status.equalsIgnoreCase("Present") || status.equalsIgnoreCase("Absent"))) {
            throw new Exception("Error: Status must be \"Present\" or \"Absent\"");
        }

        this.id = id;
        this.name = name;
        this.status = status;
    }

    void displayAttendance() {
        System.out.println("ID: " + id + ", Name: " + name + ", Status: " + status);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        System.out.println("Enter Status (Present/Absent):");
        String status = sc.nextLine();

        try {
            Attendance a = new Attendance(id, name, status);
            a.displayAttendance();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}


