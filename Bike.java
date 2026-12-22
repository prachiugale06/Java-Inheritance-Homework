package com.tka.dec21_inhetitance_HW;

public class Bike extends Vehicle {
	
	private String BikeName;
	private String color;
	private double price;
	
	public Bike() {
		BikeName="";
		color="";
		price=0;
	}

	public Bike(String bikeName, String color, double price) {
		super();
		BikeName = bikeName;
		this.color = color;
		this.price = price;
	}

	public String getBikeName() {
		return BikeName;
	}

	public void setBikeName(String bikeName) {
		BikeName = bikeName;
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
	
	public void acceptData() {
		System.out.println("Enter Bike Name:");
		BikeName=sc.nextLine();
	
		System.out.println("Enter Color:");
		color=sc.nextLine();
		
		System.out.println("Enter Price:");
		price=sc.nextDouble();
	}
	public void showData() {
		System.out.println("Bike Name:"+BikeName);
		
		System.out.println("Color:"+color);
		
		System.out.println("Price:"+price);
	}
}
