package com.tka.dec21_inhetitance_HW;
import java.util.Scanner;

public class Bike extends Vehicle {
	
	private Scanner sc=new Scanner(System.in);
	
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
		System.out.print("Enter Bike Name:");
		BikeName=sc.nextLine();
	
		System.out.print("Enter Color:");
		color=sc.nextLine();
		
		System.out.print("Enter Price:");
		price=sc.nextDouble();
	}
	public void showData() {
		System.out.println("Bike Name:"+BikeName);
		
		System.out.println("Color:"+color);
		
		System.out.println("Price:"+price);
	}
}
