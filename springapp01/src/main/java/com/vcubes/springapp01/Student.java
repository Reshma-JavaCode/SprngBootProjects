package com.vcubes.springapp01;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

	@Autowired
	Process process;
		
	void studentInfo()
	{
		System.out.println("Student class started");
		process.processInfo();
		System.out.println("Student class info");
	}
}
