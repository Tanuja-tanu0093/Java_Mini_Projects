package com.vehiclemanagementsystem;
import java.util.Scanner;

public class VehicleMainClass {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Vehicle vehicle = null;
		System.out.println("Which vehicle you are comfortable with");
		System.out.println("Enter\n 1:Bus   \n 2:Car  \n 3:Bike\n");
		int choice = scanner.nextInt();
		switch (choice) {
		case 1:
			System.out.println("Enter Bus Color");
			String busColor = scanner.next();
			System.out.println("Enter Bus Number of seats");
			int busNumberOfSeats = scanner.nextInt();
			System.out.println("Enter Bus Type");
			String busType = scanner.next();
			System.out.println("Enter Bus Brand");
			String busBrandName = scanner.next();
			Bus bus = new Bus(busNumberOfSeats, busType, busColor, busBrandName);
			do {

				System.out.println(
						"Choose an appropriate action that you want to perform\n 1:viewing number of seats available\n 2:book a seat  \n 3:Cancel a seat \n 4:View the Bus Deatials ");
				int busChoice = scanner.nextInt();
				if (busChoice == 1) 
				{
					System.out.println("Total available number of Bus Seats:" + bus.numberOfBusSeats());
				} else if (busChoice == 2) {
					bus.bookABusSeat();
				} else if(busChoice==3) {
					bus.cancelABusSeat();
				}
				else {
				System.out.println(bus.toString());
				}

				System.out.println("Do you want to perform opertaions once again  press\n 1:yes  \n 0: No");
				int choiceEnter = scanner.nextInt();

				if (choiceEnter == 0) {
					break;
				}
			} 
			while(true);
			System.out.println("Thank you happy journey");
		}

	}

}
