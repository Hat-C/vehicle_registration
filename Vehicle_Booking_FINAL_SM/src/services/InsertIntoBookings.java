package services;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import database.Database;


public class InsertIntoBookings {
	final private String sql = "INSERT INTO transactions "
	        + "(booking_id, customer_id, customer_name, phone_number, vehicle_registration, vehicle_model, service_type, appointment_date, appointment_time)"
	        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
	final int booking_id, customer_phone;
	final String customer_id, customer_name, registration_code, vehicle_MM, service, appoint_date, appoint_time;
	
	InsertIntoBookings(int booking_id, String customer_id, String customer_name, int customer_phone, String registration_code, String vehicle_MM, String service, String appoint_date, String appoint_time) {
		this.booking_id = booking_id;
		this.customer_id = customer_id;
		this.customer_name = customer_name;
		this.customer_phone = customer_phone;
		this.registration_code = registration_code;
		this.vehicle_MM = vehicle_MM;
		this.service = service;
		this.appoint_date = appoint_date;
		this.appoint_time = appoint_time;
	}
	
	public void run() {
		try(PreparedStatement statement = Database.getConnection().prepareStatement(sql)) {
			//TransactionDao newTransaction = Transaction.createTransactionObject(accountId, isDeposit, amount, balanceAfter);
		    statement.setInt(1, booking_id);
		    statement.setString(2, customer_id);
		    statement.setString(3, customer_name);
		    statement.setInt(4, customer_phone);
		    statement.setString(5, registration_code);
		    statement.setString(6, vehicle_MM);
		    statement.setString(7, service);
		    statement.setDate(8, Date.valueOf(appoint_date));
		    statement.setString(9, appoint_time);
		    if (statement.executeUpdate()!= 1) { throw new SQLException(); }
		} catch (SQLException e) {
			System.out.println("FAILED TO ADD TRANSACTION TO DATABASE");
			e.printStackTrace();
		} catch (Exception e) {
			System.out.println("FAILED TO CREATE TRANSACTION");
			e.printStackTrace();
		} System.out.println("END THREAD: DATABASE: INSERT TRANSACTION");
	}
	
}