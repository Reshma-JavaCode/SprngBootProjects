package com.vcube.springbootapp03;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Springbootapp03Application {

	public static void main(String[] args) {
		System.out.println("Spring Boot Apllication started!!!");
		ApplicationContext context=SpringApplication.run(Springbootapp03Application.class, args);
		Student s=context.getBean(Student.class);
		s.display();
	}

}
