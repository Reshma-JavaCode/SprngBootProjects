package com.vcubes.simplehelloworldspringboot01.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@RequestMapping("/hello")
	String hello()
	{
		return "Spring Boot is easy than core java";
	}
}
