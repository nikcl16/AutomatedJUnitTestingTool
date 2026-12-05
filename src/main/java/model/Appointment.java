/*********************************************************************************************
 * Project:		Automated JUnit Testing
 * File Name:	Appointment.java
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

import java.util.Calendar;

public class Appointment {
	private static final int MAX_ID_LENGTH = 10;
	private static final int MAX_DESC_LENGTH = 50;

	private final String id;
	private final Calendar calendar;
	private final String desc;
	
	/*
	 * Creates an Appointment object after validating the id, date, and desc parameters.
	 *
	 * @throws IllegalArgumentException if an argument is null, too long, or a past date
	 */
	public Appointment (String id, Calendar calendar, String desc) {
		if (id == null || id.length() > MAX_ID_LENGTH) {
			throw new IllegalArgumentException("Invalid ID.");
		}
		if (calendar == null || calendar.before(Calendar.getInstance())) {
			throw new IllegalArgumentException("Invalid date.");
		}
		if (desc == null || desc.length() > MAX_DESC_LENGTH) {
			throw new IllegalArgumentException("Invalid description.");
		}
		
		this.id = id;
		this.calendar = (Calendar) calendar.clone(); // Cast as Calendar because clone() returns Object
		this.desc = desc;
	}
	
	/*
	 * Returns the appointment ID.
	 * 
	 * @return appointment ID
	 */
	public String getId() {
		return id;
	}
	
	/*
	 * Returns the appointment date.
	 * 
	 * @return appointment date
	 */
	public Calendar getDate() {
		return (Calendar) calendar.clone();
	}
	
	/*
	 * Returns the appointment description.
	 * 
	 * @return appointment description
	 */
	public String getDesc() {
		return desc;
	}
}