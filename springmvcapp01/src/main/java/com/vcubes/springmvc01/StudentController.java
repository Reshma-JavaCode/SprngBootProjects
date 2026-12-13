package com.vcubes.springmvc01;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class StudentController {

	@RequestMapping("/")
	String home()
	{
		return "index";  // redirect to index.jsp
	}
	
	@RequestMapping("addStudents")
	String addStudents(@ModelAttribute("students") Student student)
	{
		//index.jsp, client clicks clickhere button it gng to perform action addStudents
		//addStudents comes to controller
		//stores user enterd data into "students" i.e @ModelAttribute("students")
		//and redirect to result.jsp
		return "result";
	}
	
}
