package com.tka.dec21_inhetitance_HW;
import java.util.Scanner;
public class Vehicle {
	
	private String vehicleName;
	private String model;
	private String color;
	private double price;
	
	Scanner sc=new Scanner(System.in);
	
	public Vehicle() {
		vehicleName="";
		model="";
		color="";
		price=0;
	}

	public Vehicle(String vehicleName, String model, String color, double price, Scanner sc) {
		super();
		this.vehicleName = vehicleName;
		this.model = model;
		this.color = color;
		this.price = price;
		this.sc = sc;
	}

	public String getVehicleName() {
		return vehicleName;
	}

	public void setVehicleName(String vehicleName) {
		this.vehicleName = vehicleName;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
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
		System.out.println("Enter Vehicle Name:");
		vehicleName=sc.nextLine();
		
		System.out.println("Enter Model:");
		model=sc.nextLine();
		
		System.out.println("Enter Color:");
		color=sc.nextLine();
		
		System.out.println("Enter Price:");
		price=sc.nextDouble();
	}
	public void showData() {
		System.out.println("Vehicle Name:"+vehicleName);
		
		System.out.println("Model:"+model);
		
		System.out.println("Color:"+color);
		
		System.out.println("Price:"+price);
	}
}
