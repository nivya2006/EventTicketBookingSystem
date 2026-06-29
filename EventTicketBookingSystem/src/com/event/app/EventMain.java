package com.event.app;
import com.event.service.BookingService;
import java.util.Scanner;

public class EventMain {
	private static BookingService bookingService;
	public static void main(String[] args) {
		bookingService = new BookingService();
		Scanner sc = new Scanner(System.in);
		System.out.println("--- Event Booking Console ---");
		// TEST 1: Attempt to book on a sold-out event
		try {
			boolean r = bookingService.bookTicket("EV2001", "Karan Johar", 2);
			System.out.println(r ? "BOOKED" : "FAILED");
		} catch (Exception e) {
			System.out.println(e);
		}
		// TEST 2: Successful booking
		try {
			boolean r = bookingService.bookTicket("EV1001", "Meera Nair", 2);
			System.out.println(r ? "BOOKED" : "FAILED");
		} catch (Exception e) {
			System.out.println(e);
		}
		// TEST 3: Cancel booking
	   try {
			boolean r = bookingService.cancelBooking(70001);
			System.out.println(r ? "CANCELLED" : "FAILED");
		} catch (Exception e) {
			System.out.println(e);
		}
	   
		sc.close();
	}
}
