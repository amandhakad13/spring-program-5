package com.practice.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.practice.model.Employee;

public class Test {
	
	public static void main(String[] args) {
		
		ApplicationContext container = new ClassPathXmlApplicationContext("/com/practice/resources/applicationContext.xml");
		
		Employee obj = container.getBean("empObj", Employee.class);
		
		System.out.println(obj);
	}
}
