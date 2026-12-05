/*********************************************************************************************
 * Project:		Automated JUnit Testing
 * File Name:	Task.java
 * Author:		Nikki Buffington
 * Date:		December 2nd, 2026
 * Course:		CS 499 Computer Science Capstone
 * 
 * Description:
 * This application manages task records and demonstrates unit testing using JUnit 5
 * and the Pitest plugin.  Test cases validate task creation, updates, and data
 * validation requirements.
 * 
 * Skills:
 * Java, JUnit, Pitest, Test Automation, Test Design
 *********************************************************************************************/

package model;

public class Task {
	private static final int MAX_ID_LENGTH = 10;
	private static final int MAX_NAME_LENGTH = 20;
	private static final int MAX_DESC_LENGTH = 50;	

	private final String id;
	private String name;
	private String desc;
	
	/*
	 * Creates a Task object after validating the id, name, and desc parameters.
	 *
	 * @throws IllegalArgumentException if an argument is null or too long
	 */
	public Task(String id, String name, String desc) {
		if (id == null || id.length() > MAX_ID_LENGTH) {
			throw new IllegalArgumentException("Invalid ID.");
		}
		if (name == null || name.length() > MAX_NAME_LENGTH) {
			throw new IllegalArgumentException("Invalid name.");
		}
		if (desc == null || desc.length() > MAX_DESC_LENGTH) {
			throw new IllegalArgumentException("Invalid description.");
		}
		
		this.id = id;
		this.name = name;
		this.desc = desc;
	}
	
	/*
	 * Returns the task ID.
	 * 
	 * @return task ID
	 */
	public String getId() {
		return id;
	}
	
	/*
	 * Returns the task name.
	 * 
	 * @return task name
	 */
	public String getName() {
		return name;
	}
	
	/*
	 * Sets a new name for the task if it is valid.
	 * 
	 * @param name new name
	 */
	public void setName(String name) {
		if (name == null || name.length() > MAX_NAME_LENGTH) {
			throw new IllegalArgumentException("Invalid name.");
		}
		this.name = name;
	}
	
	/*
	 * Returns the task description.
	 * 
	 * @return task description
	 */
	public String getDesc() {
		return desc;
	}
	
	/*
	 * Sets a new description for the task if it is valid.
	 * 
	 * @param desc new description
	 */
	public void setDesc(String desc) {
		if (desc == null || desc.length() > MAX_DESC_LENGTH) {
			throw new IllegalArgumentException("Invalid description.");
		}
		this.desc = desc;
	}
}