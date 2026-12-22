package com.tka.dec21_inhetitance_HW;
import java.util.Scanner;
public class ElectricalCar extends Car{
	
	private Scanner sc=new Scanner(System.in);
	
	private int chargingTime;
	private String color;
	private double price;
	
	public ElectricalCar() {
		chargingTime=0;
		color="";
		price=0;
	}

	public ElectricalCar(int chargingTime, String color, double price) {
		super();
		this.chargingTime = chargingTime;
		this.color = color;
		this.price = price;
	}

	public int getChargingTime() {
		return chargingTime;
	}

	public void setChargingTime(int chargingTime) {
		this.chargingTime = chargingTime;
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
		System.out.print("Enter Charging Time:");
		chargingTime=sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter Color:");
		color=sc.nextLine();
		
		System.out.print("Enter Price:");
		price=sc.nextDouble();
		sc.nextLine();
	}
	public void showData() {
		System.out.println("Charging Time:"+chargingTime);
		
		System.out.println("Color:"+color);
		
		System.out.println("Price:"+price);
	}

}
