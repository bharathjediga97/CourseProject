package com.springrest.springrest.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springrest.springrest.entities.Courses;
import com.springrest.springrest.services.CourseService;

@RestController 
public class MyController {
	@Autowired
	private CourseService courseSerivice;
	
	@GetMapping("/home")
	public String home() {
		return "Welcome to courses application";
	}
	
	//get courses
	
	@GetMapping("/courses")
	public List<Courses>getCourses()
	{
		return this.courseSerivice.getCourses();
		
	}
	@GetMapping("/courses/{courseId}")
	public Courses getCourse(@PathVariable Long courseId) {
		return this.courseSerivice.getCourses(courseId);
	}
	@PostMapping("/courses")
	public Courses addCourse(@RequestBody Courses course) {
		return this.courseSerivice.addCourses(course);
		
	}
	@PutMapping("/courses/{courseId}")
	public Courses updateCourse(@PathVariable Long courseId, @RequestBody Courses course) {
		course.setId(courseId);
		return this.courseSerivice.updateCourses(course);
	}
//	@DeleteMapping("/course/{courseId}")
//	public ResponseEntity<HttpStatus> deleteCourse(@PathVariable String courseId) {
//		this.courseSerivice.deleteCourses(Long.parseLong(courseId));
//		return new ResponseEntity<>(HttpStatus.OK);
//	}

}