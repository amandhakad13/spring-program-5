package com.practice.factory;

import com.practice.model.Employee;

public class EmployeeFactory {
	
	public Employee empObj() {
		
		return new Employee(10);
	}
}
