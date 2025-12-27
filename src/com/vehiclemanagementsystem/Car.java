package com.vehiclemanagementsystem;

public class Car extends Vehicle 
{
	private String carType;
	private String carRegistrationNumber;
	public Car(String carType,String carBrandName,String carColor)
	{
		super(carColor, carBrandName);
		this.carType=carType;
		this.vehicleBrandName=carBrandName;
		this.vehicleColor=carColor;
		this.vehicleRegistrationNumber=carRegistrationNumber;
	}
	
	@Override
	public String toString()
	{
	   return "\n{ Car registration Number=   "+this.vehicleRegistrationNumber+
			   "\n Car color="+this.vehicleColor+
			   "\n Car Brand Name="+this.vehicleBrandName+
			   "\n Car Type ="+this.carType+
			   "\n }";
	}
	
	
	
}
