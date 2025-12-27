package com.vehiclemanagementsystem;

public class Bus extends Vehicle {
	private static int busNumberOfSeats;
	private String busSeatType;
	private String busRegistrationNumber;
	private int totalNumberOfBusSeats;

	public Bus(int busNumberOfSeats, String busSeatType, String busColor, String busBrandName) {
		super(busColor, busBrandName);
		this.busNumberOfSeats = busNumberOfSeats;
		this.busSeatType = busSeatType;
		this.vehicleColor = busColor;
		this.totalNumberOfBusSeats = busNumberOfSeats;

	}

	// method To view the number of seats are available in a Bus
	public int numberOfBusSeats() {
		return busNumberOfSeats;
	}

	// method to book a seat
	public void bookABusSeat() {
		if (busNumberOfSeats > 0) {
			System.out.println("Bus seat booked successfully");
			busNumberOfSeats--;
			System.out.println("The available number of seats" + busNumberOfSeats);
		} 
		else 
		{
			System.out.println("No seats are available");
		}

	}

	// Method to cancel a bus seat

	public void cancelABusSeat() {
		if (busNumberOfSeats < totalNumberOfBusSeats) {
			System.out.println("Seat Cancelled Successfully");
			busNumberOfSeats++;
			System.out.println("Total Number of Seats Available :" + busNumberOfSeats);
		} else {
			System.out.println("All seats are free");
		}

	}

	@Override
	public String toString() {
		return "Bus Informatation: \n{ " + "Number of Seats In Bus:" + this.totalNumberOfBusSeats + "\n Bus Seat Type:"
				+ this.busSeatType + "\n Available Seats In a Bus:" + this.busNumberOfSeats + "\n Bus color:"
				+ this.vehicleColor + "\n Bus Registration Number:" + this.busRegistrationNumber;
	}
}
