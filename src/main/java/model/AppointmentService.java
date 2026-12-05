/*********************************************************************************************
 * Project:		Automated JUnit Testing
 * File Name:	AppointmentService.java
 * Author:		Nikki Buffington
 * Date:		December 2nd, 2026
 * Course:		CS 499 Computer Science Capstone
 * 
 * Description:
 * This application manages appointment records and demonstrates unit testing using JUnit 5
 * and the Pitest plugin.  Test cases validate appointment creation, updates, and data
 * validation requirements.
 * 
 * Skills:
 * Java, JUnit, Pitest, Test Automation, Test Design
 *********************************************************************************************/

package model;

import java.util.HashMap;
import java.util.Map;

public class AppointmentService {
	
	private Map<String, Appointment> appts = new HashMap<>();
	
	/*
	 * Adds an appointment if it is not already added.
	 * 
	 * @param appt appointment to be added
	 * @return	   true if appointment was added, false if appointment has already been added
	 */
	public boolean addAppt(Appointment appt) {
		if (appts.containsKey(appt.getId())) {
			return false;
		}
		appts.put(appt.getId(), appt);
		return true;
	}
	
	/*
	 * Deletes an appointment.
	 * 
	 * @param id ID of appointment to be deleted
	 * @return	 true if appointment was deleted, false if appointment did not exist
	 */
	public boolean deleteAppt(String id) {
		return appts.remove(id) != null;
	}
}