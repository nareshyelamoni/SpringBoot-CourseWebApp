package com.naresh.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.naresh.model.Course;


@Controller
public class CourseController {
	
	@GetMapping("/courseInfo")
	public String getCourseInfo(Model model) {
		model.addAttribute("cId",10001);
		model.addAttribute("cName","Java");
		model.addAttribute("cPrice",4999.52);
		return "courseInfo";
	}
	@GetMapping("/courseDetails")
	public String getCourseDetails(Model model) {
		Course course=new Course();
		course.setcId(20001);
		course.setcName("SpringBoot");
		course.setcPrice(4999.25);
		model.addAttribute("course",course);
		return "courseDetail";
	}
}
