package database;

import java.util.Date;

public class BookingDao {
	private static int idBaseline;
	private final int booking_id;
	private final String customer_id, registration_id;
	private String customer_name, service_type, appointment_time;
	private long customer_phone;
	private Date appointment_date;
	
	public BookingDao(String service, Date day, String appointment_time, String customerId, String vehicleId, String cusName, long cusPhone) {
		if(cusPhone<0||cusPhone>999999999) {
			throw new IllegalArgumentException("phone number must be 10 digits");
		} else if(day.compareTo(new Date())<0) {
			throw new IllegalArgumentException("appointment date cannot be in the past");
		}
		booking_id = ++idBaseline;
		service_type = service;
		appointment_date = day;
		this.appointment_time = appointment_time;
		customer_id = customerId;
		registration_id = vehicleId;
		customer_name = cusName;
		customer_phone = cusPhone; //phone is long because you can't get 10 digit numbers starting with 3 or above with int
	}
	
	
	public static void SetIdBaseline(int baseline) {
		idBaseline = baseline;
	}

	public int GetBookingId() { return booking_id; }
	public String GetServiceType() { return service_type; }
	public Date GetAppointmentDate() { return appointment_date; }
	public String GetAppointmentTime() { return appointment_time; }
	public String GetCustomerId() { return customer_id; }
	public String GetRegistrationId() { return registration_id; }
	public String GetCustomerName() { return customer_name; }
	public long GetCustomerPhone() { return customer_phone; }
}
