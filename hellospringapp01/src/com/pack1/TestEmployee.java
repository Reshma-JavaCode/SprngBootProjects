package com.pack1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//XML based configuration
public class TestEmployee {

	public static void main(String[] args) {

		
		ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
		
		Employee e=(Employee)context.getBean("emp");
		System.out.println(e.getEid()+" "+e.getEname()+" "+e.getAge());
		
		
		Employee e2=(Employee)context.getBean("emp2");
		System.out.println(e2.getEid()+" "+e2.getEname()+" "+e2.getAge());
		
		/*Employee e=new Employee();
		
		e.setEid(101);
		e.setAge(28);
		e.setEname("Reshma");
		
		System.out.println(e.getEid()+" "+e.getEname()+" "+e.getAge());*/
	}

}
