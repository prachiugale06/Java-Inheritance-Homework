package com.tka.dec21_inhetitance_HW;
import java.util.Scanner;
public class Truck extends Vehicle{
	
	private Scanner sc=new Scanner(System.in);
	
	private String companyName;
	private String fuelType;
	private String color;
	
	public Truck() {
		companyName="";
		fuelType="";
		color="";
	}

	public Truck(String companyName, String fuelType, String color) {
		super();
		this.companyName = companyName;
		this.fuelType = fuelType;
		this.color = color;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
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
	public void acceptData() {
		System.out.print("Enter Company Name:");
		companyName=sc.nextLine();
		
		System.out.print("Enter Fuel Type:");
		fuelType=sc.nextLine();
		
		System.out.print("Enter Color:");
		color=sc.nextLine();
	}
	public void showData() {
		System.out.println("Company Name:"+companyName);
		
		System.out.println("Fuel Type:"+fuelType);
		
		System.out.println("Color:"+color);
	}
}
