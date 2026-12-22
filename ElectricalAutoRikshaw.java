package com.tka.dec21_inhetitance_HW;

public class ElectricalAutoRikshaw extends AutoRikshaw{
	private String companyName;
	private double price;
	private String color;
	
	public ElectricalAutoRikshaw() {
		companyName="";
		price=0;
		color="";
	}

	public ElectricalAutoRikshaw(String companyName, double price, String color) {
		super();
		this.companyName = companyName;
		this.price = price;
		this.color = color;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
	public void acceptData() {
		System.out.println("Enter Company Name:");
		companyName=sc.nextLine();
		
		System.out.println("Enter Price:");
		price=sc.nextDouble();
	
		System.out.println("Enter Color:");
		color=sc.nextLine();
	}
	public void showData() {
		System.out.println("Company Name:"+companyName);
		
		System.out.println("Price:"+price);
		
		System.out.println("Color:"+color);
	}

}
