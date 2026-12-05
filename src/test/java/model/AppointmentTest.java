package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import model.Appointment;

import java.util.Calendar;

class AppointmentTest {

	@Test
	void testAppointment() {
		Calendar validCalendar = Calendar.getInstance();
		validCalendar.set(2027, 1, 1);	// Use future date
		Appointment a = new Appointment("12345", validCalendar, "Orthodontist appointment");
		
		assertEquals("12345", a.getId());
		assertEquals(validCalendar, a.getDate());
		assertEquals("Orthodontist appointment", a.getDesc());
	}
	
	@Test
	void testInvalidAppointment() {
		Calendar validCalendar = Calendar.getInstance();
		validCalendar.set(2027, 1, 1);	// Use future date
		
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment(null, validCalendar, "Orthodontist appointment");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("12345", null, "Orthodontist appointment");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("12345", validCalendar, null);
		});
	}

}
