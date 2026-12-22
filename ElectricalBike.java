package com.tka.dec21_inhetitance_HW;

public class ElectricalBike extends Bike {
	
	private int range;
	private double price;
	private int topSpeed;
	
	public ElectricalBike() {
		range=0;
		price=0;
		topSpeed=0;
	}

	public ElectricalBike(int range, double price, int topSpeed) {
		super();
		this.range = range;
		this.price = price;
		this.topSpeed = topSpeed;
	}

	public int getRange() {
		return range;
	}

	public void setRange(int range) {
		this.range = range;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getTopSpeed() {
		return topSpeed;
	}

	public void setTopSpeed(int topSpeed) {
		this.topSpeed = topSpeed;
	}
	public void acceptData() {
		System.out.println("Enter Range:");
		range=sc.nextInt();
	
		System.out.println("Enter Price:");
		price=sc.nextDouble();
		
		System.out.println("Enter Top Speed:");
		topSpeed=sc.nextInt();
	}
	public void showData() {
		System.out.println("Range:"+range);
		
		System.out.println("Price:"+price);
		
		System.out.println("Top Speed:"+topSpeed);
	}

}
