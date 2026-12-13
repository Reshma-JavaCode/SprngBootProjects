package com.vcubes.carengine;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration//saying here,have beans do configuraon
public class AppConfig {

	//2beans have
	 @Bean
		Engine createEngine()
		{
			return new Engine();
		}
	
	@Bean
	Car createCar(Engine engine) {
	    return new Car(engine);
	}
	
	//OR
	/*
	 *
	 */
	/*@Bean
	Car createCar()
	{
		return new Car(createEngine());
	}*/
	
}
