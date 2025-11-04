package com.codegnan.oopexamples;

import java.util.Scanner;

	class ZoomCar {
	    String brand;
	    String model;
	    double pricePerDay;

	    ZoomCar(String brand, String model, double pricePerDay) throws Exception {
	        if (brand == null || brand.trim().isEmpty()) {
	            throw new Exception("Error: Brand cannot be empty");
	        }
	        if (model == null || model.trim().isEmpty()) {
	            throw new Exception("Error: Model cannot be empty");
	        }
	        if (pricePerDay <= 0) {
	            throw new Exception("Error: Rental price must be positive");
	        }

	        this.brand = brand;
	        this.model = model;
	        this.pricePerDay = pricePerDay;
	    }

	    void displayCarInfo() {
	        System.out.printf("Brand: %s, Model: %s, Price per Day: %.2f%n", brand, model, pricePerDay);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter Car Brand:");
	        String brand = sc.nextLine();

	        System.out.println("Enter Car Model:");
	        String model = sc.nextLine();

	        System.out.println("Enter Rental Price per Day:");
	        double price = sc.nextDouble();

	        try {
	            ZoomCar car = new ZoomCar(brand, model, price);
	            car.displayCarInfo();
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}


