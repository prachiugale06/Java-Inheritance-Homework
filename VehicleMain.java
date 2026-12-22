package com.tka.dec21_inhetitance_HW;

public class VehicleMain {

	public static void main(String[] args) {
		
		Car c=new Car();
		c.acceptData();
		c.showData();
		System.out.println();
		
		Bike b=new Bike();
		b.acceptData();
		b.showData();
		System.out.println();
		
		Truck t=new Truck();
		t.acceptData();
		t.showData();
		System.out.println();
		
		AutoRikshaw a=new AutoRikshaw();
		a.acceptData();
		a.showData();
		System.out.println();
		
		ElectricalCar ec=new ElectricalCar();
		ec.acceptData();
		ec.showData();
		System.out.println();
		
		ElectricalBike eb=new ElectricalBike();
		eb.acceptData();
		eb.showData();
		System.out.println();
		
		ElectricalAutoRikshaw ea=new ElectricalAutoRikshaw();
		ea.acceptData();
		ea.showData();
		System.out.println();
	}

}
