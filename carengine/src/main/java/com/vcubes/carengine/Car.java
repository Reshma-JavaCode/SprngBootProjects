package com.vcubes.carengine;

import org.springframework.beans.factory.annotation.Autowired;

public class Car {

	
	Engine engine;

	public Car(Engine engine) {
		this.engine = engine;
		System.out.println("Car constructor");
	}

	void drive() {
		engine.run();
		System.out.println("Car driving");
	}
}
