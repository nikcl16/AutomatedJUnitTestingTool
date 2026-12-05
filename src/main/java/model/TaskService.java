/*********************************************************************************************
 * Project:		Automated JUnit Testing
 * File Name:	TaskService.java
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

import java.util.HashMap;
import java.util.Map;

public class TaskService {
	
	private Map<String, Task> tasks = new HashMap<>();
	
	/*
	 * Adds a task if it is not already added.
	 * 
	 * @param task task to be added
	 * @return	   true if task was added, false if task has already been added
	 */
	public boolean addTask(Task task) {
		if (tasks.containsKey(task.getId())) {
			return false;
		}
		tasks.put(task.getId(), task);
		return true;
	}
	
	/*
	 * Deletes a task.
	 * 
	 * @param id ID of task to be deleted
	 * @return	 true if task was deleted, false if task did not exist
	 */
	public boolean deleteTask(String id) {
		return tasks.remove(id) != null;
	}
	
	/*
	 * Updates a task name if it exists.
	 * 
	 * @param id   ID of task to be updated
	 * @param name new name
	 * @return 	   true if name was updated, false if task does not exist
	 */
	public boolean updateName(String id, String name) {
		Task t = tasks.get(id);
		if (t == null) return false;	// If task does not exist
		t.setName(name);
		return true;
	}
	
	/*
	 * Updates a task description if it exists.
	 * 
	 * @param id   ID of task to be updated
	 * @param name new description
	 * @return 	   true if description was updated, false if task does not exist
	 */
	public boolean updateDesc(String id, String desc) {
		Task t = tasks.get(id);
		if (t == null) return false;	// If task does not exist
		t.setDesc(desc);
		return true;
	}
}