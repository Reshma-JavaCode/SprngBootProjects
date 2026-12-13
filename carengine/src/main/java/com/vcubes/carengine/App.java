package com.vcubes.carengine;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//Java based configuration
public class App 
{
    public static void main( String[] args )
    {
    	System.out.println("main method started");
        System.out.println( "Hello World!" );

    	ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
    	Car c=context.getBean(Car.class);
    	
    	c.drive();
    	
    	System.out.println("main method ended");
    }
}
