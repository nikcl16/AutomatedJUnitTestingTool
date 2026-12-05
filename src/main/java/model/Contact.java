/*********************************************************************************************
 * Project:		Automated JUnit Testing
 * File Name:	Contact.java
 * Author:		Nikki Buffington
 * Date:		December 2nd, 2026
 * Course:		CS 499 Computer Science Capstone
 * 
 * Description:
 * This application manages contact records and demonstrates unit testing using JUnit 5
 * and the Pitest plugin.  Test cases validate contact creation, updates, and data
 * validation requirements.
 * 
 * Skills:
 * Java, JUnit, Pitest, Test Automation, Test Design
 *********************************************************************************************/

package model;

public class Contact {
	private static final int MAX_ID_LENGTH = 10;
	private static final int MAX_FIRST_NAME_LENGTH = 10;
	private static final int MAX_LAST_NAME_LENGTH = 10;
	private static final int PHONE_LENGTH = 10;
	private static final int MAX_ADDRESS_LENGTH = 30;

	private final String id;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	/*
	 * Creates a Contact object after validating the id, firstName, lastName, phone, and address parameters.
	 *
	 * @throws IllegalArgumentException if an argument is null, too long, or too short
	 */
	public Contact(String id, String firstName, String lastName, String phone, String address) {
		if (id == null || id.length() > MAX_ID_LENGTH) {
			throw new IllegalArgumentException("Invalid ID.");
		}
		if (firstName == null || firstName.length() > MAX_FIRST_NAME_LENGTH) {
			throw new IllegalArgumentException("Invalid first name.");
		}
		if (lastName == null || lastName.length() > MAX_LAST_NAME_LENGTH) {
			throw new IllegalArgumentException("Invalid last name.");
		}
		if (phone == null || phone.length() != PHONE_LENGTH) {
			throw new IllegalArgumentException("Invalid phone number.");
		}
		if (address == null || address.length() > MAX_ADDRESS_LENGTH) {
			throw new IllegalArgumentException("Invalid address.");
		}
		
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.address = address;
	}
	
	/*
	 * Returns the contact ID.
	 * 
	 * @return contact ID
	 */
	public String getId() {
		return id;
	}
	
	/*
	 * Returns the contact first name.
	 * 
	 * @return contact first name
	 */
	public String getFirstName() {
		return firstName;
	}
	
	/*
	 * Sets a new first name if it is valid.
	 * 
	 * @param firstName new first name
	 */
	public void setFirstName(String firstName) {
		if (firstName == null || firstName.length() > MAX_FIRST_NAME_LENGTH) {
			throw new IllegalArgumentException("Invalid first name.");
		}
		this.firstName = firstName;
	}
	
	/*
	 * Returns the contact last name.
	 * 
	 * @return contact last name
	 */
	public String getLastName() {
		return lastName;
	}
	
	/*
	 * Sets a new last name if it is valid.
	 * 
	 * @param lastName new last name
	 */
	public void setLastName(String lastName) {
		if (lastName == null || lastName.length() > MAX_LAST_NAME_LENGTH) {
			throw new IllegalArgumentException("Invalid last name.");
		}
		this.lastName = lastName;
	}
	
	/*
	 * Returns the contact phone number.
	 * 
	 * @return contact phone number
	 */
	public String getPhone() {
		return phone;
	}
	
	/*
	 * Sets a new phone number if it is valid.
	 * 
	 * @param phone new phone number
	 */
	public void setPhone(String phone) {
		if (phone == null || phone.length() != PHONE_LENGTH) {
			throw new IllegalArgumentException("Invalid phone number.");
		}
		this.phone = phone;
	}
	
	/*
	 * Returns the contact address
	 * 
	 * @return contact address
	 */
	public String getAddress() {
		return address;
	}
	
	/*
	 * Sets a new address if it is valid.
	 * 
	 * @param address new address
	 */
	public void setAddress(String address) {
		if (address == null || address.length() > MAX_ADDRESS_LENGTH) {
			throw new IllegalArgumentException("Invalid address.");
		}
		this.address = address;
	}
}