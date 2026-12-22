package com.tka.dec21_inhetitance_HW;

import java.util.Scanner;

public class Car extends Vehicle {
	
	private Scanner sc=new Scanner(System.in);
	
	private String CarName;
	private String fuelType;
	private int seatingCapacity;
	
	public Car(String vehicleName, String model, String color, double price) {
		super(vehicleName, model, color, price);
		// TODO Auto-generated constructor stub
	}

	public Car() {
		CarName="";
		fuelType="";
		seatingCapacity=0;
	}

	public Car(String carName, String fuelType, String color, double price, int seatingCapacity) {
		super();
		CarName = carName;
		this.fuelType = fuelType;
		this.seatingCapacity = seatingCapacity;
	}

	public String getCarName() {
		return CarName;
	}

	public void setCarName(String carName) {
		CarName = carName;
	}

	public String getFuelType() {
		return fuelType;
	}

	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}

	public int getSeatingCapacity() {
		return seatingCapacity;
	}

	public void setSeatingCapacity(int seatingCapacity) {
		this.seatingCapacity = seatingCapacity;
	}
	
	public void acceptData() {
		System.out.print("Enter Vehicle Name:");
		CarName=sc.nextLine();
		
		System.out.print("Fuel Type:");
		fuelType=sc.nextLine();
		
		System.out.print("Enter Seating Capacity:");
		seatingCapacity=sc.nextInt();
		
	}
	public void showData() {
		System.out.println("Vehicle Name:"+CarName);
		
		System.out.println("Fuel Type:"+fuelType);
		
		System.out.println("Seating Capacity:"+seatingCapacity);
	}
}
