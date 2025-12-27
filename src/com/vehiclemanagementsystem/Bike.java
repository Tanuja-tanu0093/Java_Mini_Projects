package com.vehiclemanagementsystem;

public class Bike extends Vehicle {
	private String bikeBrandName;
	private String bikeRegistrationNumber;
	private double bikeFuelCapacity;

	public Bike(String bikeColor, String bikeBrandName, double bikeFuelCapacity) {
		super(bikeColor, bikeBrandName);
		this.vehicleBrandName = bikeBrandName;
		this.vehicleColor=bikeColor;
//		this.vehicleRegistrationNumber = bikeRegistrationNumber;
		this.bikeFuelCapacity = bikeFuelCapacity * 1000;
	}

	
	
	public String toString()
	{
		return " Bike Information {\n "+
	           "\n Bike Brand Name="+this.bikeBrandName+
	           "{\n  Bike Registration Number="+this.vehicleRegistrationNumber+
	           "{\n Bike Color= "+this.vehicleColor+
	           " {\n Bike Fuel Capacity="+this.bikeFuelCapacity+"/n}";
	}
	private double showStatusOfTheFuelCapacity()
	{
	 	return bikeFuelCapacity;
	}
	
	private void drive() 
	{

		if (bikeFuelCapacity > 100) {
			bikeFuelCapacity = bikeFuelCapacity - 75;
			System.out.println("Drive started");
			System.out.println(" After ride the remaining fuel in the bike:"+bikeFuelCapacity);
		} 
		else
		{
			System.err.println("The fuel capacity is very low................");
		}
	}
	
	
	public static void main(String[] args) {
		Bike bike=new Bike("pink", "tata", 20.0);
		bike.drive();
		 System.out.println(bike.showStatusOfTheFuelCapacity());
		 System.out.println(bike);
		
	}

}