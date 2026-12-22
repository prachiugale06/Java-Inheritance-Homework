package com.tka.dec21_inhetitance_HW;

public class Car extends Vehicle {
	
	private String CarName;
	private String fuelType;
	private String color;
	private double price;
	private int seatingCapacity;
	
	public Car() {
		CarName="";
		fuelType="";
		color="";
		price=0;
		seatingCapacity=0;
	}

	public Car(String carName, String fuelType, String color, double price, int seatingCapacity) {
		super();
		CarName = carName;
		this.fuelType = fuelType;
		this.color = color;
		this.price = price;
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

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getSeatingCapacity() {
		return seatingCapacity;
	}

	public void setSeatingCapacity(int seatingCapacity) {
		this.seatingCapacity = seatingCapacity;
	}
	
	public void acceptData() {
		System.out.println("Enter Vehicle Name:");
		CarName=sc.nextLine();
		
		System.out.println("Fuel Type:");
		fuelType=sc.nextLine();
		
		System.out.println("Enter Color:");
		color=sc.nextLine();
		
		System.out.println("Enter Price:");
		price=sc.nextDouble();
		
		System.out.println("Enter Seating Capacity:");
		seatingCapacity=sc.nextInt();
		
	}
	public void showData() {
		System.out.println("Vehicle Name:"+CarName);
		
		System.out.println("Fuel Type:"+fuelType);
		
		System.out.println("Color:"+color);
		
		System.out.println("Price:"+price);
		
		System.out.println("Seating Capacity:"+seatingCapacity);
	}
}
