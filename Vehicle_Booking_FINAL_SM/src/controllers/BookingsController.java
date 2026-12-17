package controllers;

import java.util.Date;
import java.util.HashMap;
import java.util.Stack;

import database.BookingDao;

public class BookingsController {
	private static Stack<BookingDao> bookings = new Stack<>();
	private static HashMap<String, String> vehicles = new HashMap();
	
	public static Stack<BookingDao> GetBookings() {
		return bookings;
	}

	public static void CreateBooking(String service, Date day, String appointment_time, String customerId, String cusName, long cusPhone, String vehicleId, String vehicleMake) {
		if(!vehicles.containsKey(vehicleId)) { vehicles.put(vehicleId, vehicleMake); }
		//else if()
		
		new BookingDao(service, day, appointment_time, customerId, vehicleId, cusName, cusPhone);
		
	}
	
}
