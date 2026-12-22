package com.tka.dec21_inhetitance_HW;

public class AutoRikshaw extends Vehicle {
	
	private String AutoName;
	private String color;
	private double price;

	public AutoRikshaw() {
		AutoName="";
		color="";
		price=0;
	}

	public AutoRikshaw(String autoName, String color, double price) {
		super();
		AutoName = autoName;
		this.color = color;
		this.price = price;
	}

	public String getAutoName() {
		return AutoName;
	}

	public void setAutoName(String autoName) {
		AutoName = autoName;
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
		System.out.println("Enter Auto Name:");
		AutoName=sc.nextLine();
	
		System.out.println("Enter Color:");
		color=sc.nextLine();
		
		System.out.println("Enter Price:");
		price=sc.nextDouble();
	}
	public void showData() {
		System.out.println("Auto Name:"+AutoName);
		
		System.out.println("Color:"+color);
		
		System.out.println("Price:"+price);
	}
}
