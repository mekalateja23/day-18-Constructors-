package com.codegnan.oopexamples;

public class GreenWoodStudent1 {

	public static void main(String[] args) {
		import java.util.Scanner;

		class GreenwoodStudent {
		    String name;
		    int rollNumber;
		    int gradeLevel;

		    GreenwoodStudent(String name, int rollNumber, int gradeLevel) throws Exception {
		        if (name == null || name.trim().isEmpty()) {
		            throw new Exception("Error: Name cannot be empty");
		        }
		        if (rollNumber <= 0) {
		            throw new Exception("Error: Roll number must be positive");
		        }
		        if (gradeLevel < 1 || gradeLevel > 12) {
		            throw new Exception("Error: Grade level must be between 1 and 12");
		        }

		        this.name = name;
		        this.rollNumber = rollNumber;
		        this.gradeLevel = gradeLevel;
		    }

		    void showProfile() {
		        System.out.println("Name: " + name + ", Roll Number: " + rollNumber + ", Grade: " + gradeLevel);
		    }

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.println("Enter Student Name:");
		        String name = sc.nextLine();

		        System.out.println("Enter Roll Number:");
		        int rollNumber = sc.nextInt();

		        System.out.println("Enter Grade Level (1-12):");
		        int grade = sc.nextInt();

		        try {
		            GreenwoodStudent s = new GreenwoodStudent(name, rollNumber, grade);
		            s.showProfile();
		        } catch (Exception e) {
		            System.out.println(e.getMessage());
		        }
		    }
		}


	}

}
