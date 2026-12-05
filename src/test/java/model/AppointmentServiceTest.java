package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import model.Appointment;
import model.AppointmentService;

import java.util.Calendar;

class AppointmentServiceTest {
	
	@Test
	void testAddAppt() {
		Calendar validCalendar = Calendar.getInstance();
		validCalendar.set(2027, 1, 1);	// Use future date
		Appointment a = new Appointment("12345", validCalendar, "Orthodontist appointment");
		AppointmentService service = new AppointmentService();
		
		assertTrue(service.addAppt(a));
		assertFalse(service.addAppt(a));	// Already added
	}
	
	@Test
	void testDeleteAppt() {
		Calendar validCalendar = Calendar.getInstance();
		validCalendar.set(2027, 1, 1);	// Use future date
		Appointment a = new Appointment("12345", validCalendar, "Orthodontist appointment");
		AppointmentService service = new AppointmentService();
		
		service.addAppt(a);
		assertTrue(service.deleteAppt(a.getId()));
		assertFalse(service.deleteAppt(a.getId()));	// Already deleted
	}

}
