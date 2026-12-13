package com.vcube.springbootapp03;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Desktop implements Computer {

	@Override
	public void show() {
		System.out.println("Show method from Deskptop");
	}

}
